# Impact Analysis: Fix Overestimated "Go To" Turn Count in `PathNode.getTotalTurns()` (FreeCol #117)

| Field | Details |
|---|---|
| **Student Name** | Sakha Faiz Darmadi |
| **Matric Number** | `23086204` |
| **Repository** | [Malekk06/freecol](https://github.com/Malekk06/freecol) |
| **Branch Comparison** | `assignment_Sakha-Faiz-Darmadi` → `sf-auto-merge` |
| **Baseline Commit** | [`77e30b703`](https://github.com/Malekk06/freecol/commit/77e30b7034a971d3ad2d48f84cee7d2561f085f2) |
| **Upstream Issue** | [FreeCol/freecol#117 — *go to turns is wrong*](https://github.com/FreeCol/freecol/issues/117) |
| **Maintenance Type** | Corrective Maintenance (ISO/IEC 14764) |
| **Analysis Status** | Pre-implementation impact analysis (no source code modified) |

---

## A1

### Change Request Description & Classification

This Change Request fixes an off-by-one turn calculation defect in [`PathNode.getTotalTurns()`](https://github.com/Malekk06/freecol/blob/77e30b7034a971d3ad2d48f84cee7d2561f085f2/src/net/sf/freecol/common/model/PathNode.java#L250-L255), where line 253 increments the returned turn count by `1` whenever the final path node has zero moves remaining (`if (path.getMovesLeft() == 0) n++;`), as reported in [FreeCol Issue #117](https://github.com/FreeCol/freecol/issues/117). Removing this extra increment changes the observable "go to" turn count whenever a unit expends all remaining moves on the last step of its path.

Under **ISO/IEC 14764**, this CR is classified as **Corrective Maintenance** because it repairs an existing functional bug introduced in commit `bb506bb867` rather than adding a new feature, adapting to a changed environment, or refactoring without changing runtime behaviour. After the fix, destination dialogs, unit path estimates, trade-route logic, and AI mission scoring receive accurate turn counts instead of off-by-one overestimates.

---

## A2

### Position in the Maintenance Process

Under the **ISO/IEC 14764** maintenance process (corresponding to the **Analysis** phase of **IEEE 1219**), impact analysis takes place during the **Problem and Modification Analysis** activity.

| Aspect | Application to FreeCol #117 |
|---|---|
| **Inputs Received** | The change request ([FreeCol #117](https://github.com/FreeCol/freecol/issues/117)), the existing repository source and test suite on `sf-auto-merge`, system documentation (`doc/FreeCol.tex`, `doc/developer.tex`), and commit history (`git log` / `git blame`). |
| **Decision Supported** | Evaluates whether removing `if (path.getMovesLeft() == 0) n++;` in `PathNode.getTotalTurns()` is safe and feasible before editing code by mapping all affected UI, model, AI, and test components, identifying regression test scope (`TradeRouteTest`), and rating modification risk. |

---

## A3

### Impact Set Definitions & Scope

| Impact Set | Definition (In My Own Words) | What It Contains for This CR |
|---|---|---|
| **SIS** *(Starting Impact Set)* | The initial components directly identified as needing modification to implement the CR. | `PathNode.getTotalTurns()` in [`PathNode.java`](https://github.com/Malekk06/freecol/blob/77e30b7034a971d3ad2d48f84cee7d2561f085f2/src/net/sf/freecol/common/model/PathNode.java#L250-L255) (specifically line 253). |
| **CIS** *(Candidate Impact Set)* | The predicted set of all components (SIS plus direct and indirect dependents) estimated to be affected. | **27 components** across `common.model`, `common.model.pathfinding`, `client.gui`, `client.gui.dialog`, `client.control`, `server.ai`, `server.ai.mission`, and `test` (listed in **B3**). |
| **AIS** *(Actual Impact Set)* | The true set of components that actually require edits or behavioural re-verification once implemented and tested. | Unknown pre-implementation; expected to cover `PathNode.java`, `TradeRouteTest.java`, and runtime turn estimates in `getTotalTurns()` callers, minus false positives. |
| **FPIS** *(False Positive Impact Set = CIS − AIS)* | Predicted candidates from the CIS that turn out not to be impacted at runtime. | Likely includes [`MapViewer.java`](https://github.com/Malekk06/freecol/blob/77e30b7034a971d3ad2d48f84cee7d2561f085f2/src/net/sf/freecol/client/gui/mapviewer/MapViewer.java#L1192-L1223), flagged by class-level `jdeps` for referencing `PathNode`, yet only reading `getTurns()` rather than `getTotalTurns()`. |
| **DIS** *(Discovered Impact Set = AIS − CIS)* | Components actually impacted by the change that were missed by the initial prediction. | Could include test classes omitted from production-only `jdeps` scans or secondary adjustment logic like [`SelectDestinationDialog.java#L505`](https://github.com/Malekk06/freecol/blob/77e30b7034a971d3ad2d48f84cee7d2561f085f2/src/net/sf/freecol/client/gui/dialog/SelectDestinationDialog.java#L503-L506) if follow-up UI tuning is needed. |

---

## A4

### Traceability Analysis vs. Dependency Analysis

| Approach | Focus |
|---|---|
| **Traceability Analysis** | Follows explicit horizontal and vertical links across software artefacts (requirements specifications, architecture/design documents, source code, and test cases) to locate what implements or verifies a requirement. |
| **Dependency Analysis** | Inspects structural relationships directly within source code, bytecode, configuration, and commit history (method calls, data reads/writes, inheritance, and co-change coupling) to trace how a modification propagates. |

**Chosen Approach:** I rely primarily on **dependency analysis** for this CR. FreeCol is a legacy system whose documentation consists of a LaTeX user manual ([`doc/FreeCol.tex`](https://github.com/Malekk06/freecol/blob/77e30b7034a971d3ad2d48f84cee7d2561f085f2/doc/FreeCol.tex)), a developer guide ([`doc/developer.tex`](https://github.com/Malekk06/freecol/blob/77e30b7034a971d3ad2d48f84cee7d2561f085f2/doc/developer.tex)), and method-level Javadocs—it has **no formal requirements-to-design-to-code traceability matrix** linking pathfinding calculations to UI and AI consumers. Bytecode inspection (`jdeps` / `javap`), call/data tracing (`git grep`), and version history (`git blame` / `git show`) therefore provide direct, verifiable evidence.

---

## B1

### Starting Impact Set (SIS)

| Component | File Path & Lines | Expected Direct Change |
|---|---|---|
| `PathNode.getTotalTurns()` | [`src/net/sf/freecol/common/model/PathNode.java#L250-L255`](https://github.com/Malekk06/freecol/blob/77e30b7034a971d3ad2d48f84cee7d2561f085f2/src/net/sf/freecol/common/model/PathNode.java#L250-L255) | Remove line 253 (`if (path.getMovesLeft() == 0) n++;`) so `getTotalTurns()` returns `getLastNode().getTurns()`. |

Current implementation verified in `sf-auto-merge`:

```java
// src/net/sf/freecol/common/model/PathNode.java (lines 250-255)
public int getTotalTurns() {
    PathNode path = getLastNode();
    int n = path.getTurns();
    if (path.getMovesLeft() == 0) n++;   // <-- line 253 (SIS target)
    return n;
}
```

**How the SIS was identified:**
1. **Issue inspection:** [FreeCol #117](https://github.com/FreeCol/freecol/issues/117) directly identifies `PathNode.java#L253` as the root cause.
2. **Source & bytecode verification:** Confirmed line 253 is still present in `sf-auto-merge` and verified compiled instructions (`getMovesLeft()`, `ifne 20`, `iinc 2, 1`) using `javap -c -p`.
3. **Origin confirmation:** Used `git blame` to trace line 253 to commit `bb506bb867` (*"PathNode.getTotalTurns should account for movesLeft == 0."*).

---

## B2

### Dependency Analysis with Tools

Three complementary techniques were used to trace outward dependencies from `PathNode.getTotalTurns()`, with AI assistance documented transparently below.

#### 1. Static Bytecode Analysis — `jdeps` and `javap` (JDK 23)

```powershell
javac -encoding UTF-8 -cp "jars/*" -d build @sources.txt
jdeps -cp "jars/*;build" -verbose:class -filter:none build
javap -c -p -cp "jars/*;build" net.sf.freecol.common.model.PathNode
```

![jdeps and javap static analysis output](https://raw.githubusercontent.com/Malekk06/freecol/assignment_Sakha-Faiz-Darmadi/docs/impact-analysis/23086204/01-jdeps-javap-static-analysis.png)

*Figure 1. JDK 23 `jdeps` class-level inbound dependencies onto `PathNode` (57 edges) and `javap -c -p` bytecode disassembly of `PathNode.getTotalTurns()`.*

- **What it shows:** `jdeps` identifies **57 class-level inbound edges** referencing `net.sf.freecol.common.model.PathNode` across `client.control`, `client.gui`, `client.gui.dialog`, `client.gui.mapviewer`, `common.model`, `common.model.pathfinding`, and `server.ai.*`. The `javap` output confirms the exact compiled conditional increment (`ifne 20`, `iinc 2, 1`) at bytecode offsets `14–17`.

---

#### 2. Call & Data-Flow Reference Tracing — `git grep`

```powershell
git grep -n "getTotalTurns" src/ test/
git grep -n "getTurnsToReach" src/ test/
```

![git grep reference and data-flow trace](https://raw.githubusercontent.com/Malekk06/freecol/assignment_Sakha-Faiz-Darmadi/docs/impact-analysis/23086204/02-git-grep-references.png)

*Figure 2. `git grep` trace of all direct `getTotalTurns()` callers (Level 1) and downstream `Unit.getTurnsToReach(...)` callers (Level 2) across `src/` and `test/`.*

- **What it shows:** `PathNode.getTotalTurns()` has **29 direct call sites** across 15 production classes (`Unit`, `SelectDestinationDialog`, `GoalDeciders`, `Cargo`, `NativeAIPlayer`, `REFAIPlayer`, `Mission`, and 8 mission subclasses). Tracing `Unit.getTurnsToReach(...)` reveals **20 Level-2 call sites**, including `InGameController`, `EuropeanAIPlayer`, `MilitaryCoordinator`, `TransportMission`, `TradeRouteTest` (lines 53–60), and `TransportMissionTest` (line 190).

---

#### 3. Version History & Co-Change Analysis — `git blame` and `git show`

```powershell
git blame -L 244,256 src/net/sf/freecol/common/model/PathNode.java
git show --stat bb506bb867
git show --stat --oneline 3779f7324
```

![git blame and co-change version history](https://raw.githubusercontent.com/Malekk06/freecol/assignment_Sakha-Faiz-Darmadi/docs/impact-analysis/23086204/03-git-blame-cochange.png)

*Figure 3. Line-level `git blame` on `PathNode.getTotalTurns()`, originating commit `bb506bb867`, and historical co-change commit `3779f7324`.*

- **What it shows:** `git blame` pinpoints line 253 to commit `bb506bb867` (24 Nov 2014). Co-change commits such as `3779f7324` (30 files) and `118eefe60` (56 files) show recurring historical coupling between `PathNode.java`, `SelectDestinationDialog.java`, `GoalDeciders.java`, `InGameController.java`, `Unit.java`, and `server/ai/mission/*.java`.

---

#### AI Coding Assistant Disclosure

An AI coding assistant (Antigravity) was used alongside `jdeps`, `javap`, `git grep`, and `git blame` to cross-check Level-2 propagation paths and verify potential false positives.

> **Prompt used:** *"Trace all callers of `PathNode.getTotalTurns()` across `src/` and `test/`, verify Level-1 to Level-2 propagation (including `Unit.getTurnsToReach` and `Cargo.getTurns`), and check whether `MapViewer` uses `getTotalTurns()` or `getTurns()`."*

All AI-checked items were independently verified against repository source lines, `jdeps`, and `git grep` output, and are marked `[AI-verified]` in the CIS table below.

---

## B3

### Candidate Impact Set (CIS) Table

> **Summary:** **27 total components** — **1** SIS (`modify`), **1** impacted test file (`modify`), and **25** Level-1/Level-2 dependents (`retest only`, including `MapViewer` verified as FPIS in **B4**).

| Component | Dependency Type | Ripple Level | How Found | Action |
|---|---|---|---|---|
| `PathNode.getTotalTurns()` (`common/model/PathNode.java:250-255`) | — *(SIS)* | 0 | Issue #117, `javap`, `git blame` | **modify** |
| `Unit` (`common/model/Unit.java:132,2951,3173,3263,3266,3291,3424`) | call | 1 | `jdeps`, `git grep`, `git log` | retest only |
| `SelectDestinationDialog` (`client/gui/dialog/SelectDestinationDialog.java:503,505`) | call / data | 1 | `jdeps`, `git grep`, `git show 3779f7324` | retest only |
| `GoalDeciders` (`common/model/pathfinding/GoalDeciders.java:128`) | call | 1 | `jdeps`, `git grep`, `git show 3779f7324` | retest only |
| `Cargo` / `CargoPlan` (`server/ai/Cargo.java:186,191-192`) | call / data | 1 | `jdeps`, `git grep` | retest only |
| `NativeAIPlayer` (`server/ai/NativeAIPlayer.java:533,630`) | call | 1 | `jdeps`, `git grep` | retest only |
| `REFAIPlayer` (`server/ai/REFAIPlayer.java:424`) | call | 1 | `jdeps`, `git grep` | retest only |
| `Mission` (`server/ai/mission/Mission.java:787-788`) | call | 1 | `jdeps`, `git grep` | retest only |
| `BuildColonyMission` (`server/ai/mission/BuildColonyMission.java:151`) | call | 1 | `jdeps`, `git grep` | retest only |
| `CashInTreasureTrainMission` (`server/ai/mission/CashInTreasureTrainMission.java:169`) | call | 1 | `jdeps`, `git grep` | retest only |
| `DefendSettlementMission` (`server/ai/mission/DefendSettlementMission.java:125`) | call | 1 | `jdeps`, `git grep` | retest only |
| `MissionaryMission` (`server/ai/mission/MissionaryMission.java:128`) | call | 1 | `jdeps`, `git grep` | retest only |
| `PioneeringMission` (`server/ai/mission/PioneeringMission.java:238,242`) | call | 1 | `jdeps`, `git grep` | retest only |
| `PrivateerMission` (`server/ai/mission/PrivateerMission.java:148`) | call | 1 | `jdeps`, `git grep` | retest only |
| `ScoutingMission` (`server/ai/mission/ScoutingMission.java:149,151,153`) | call | 1 | `jdeps`, `git grep` | retest only |
| `UnitSeekAndDestroyMission` (`server/ai/mission/UnitSeekAndDestroyMission.java:148,174`) | call | 1 | `jdeps`, `git grep` | retest only |
| `MapViewer` (`client/gui/mapviewer/MapViewer.java:1192,1216,1222-1223`) | call *(jdeps class edge)* | 1 *(candidate)* | `jdeps`, source check `[AI-verified]` *(FPIS in B4)* | retest only |
| `TradeRouteTest` (`test/.../common/model/TradeRouteTest.java:53-60`) | call | 2 | Issue #117, `git grep getTurnsToReach` | **modify** *(update assertions)* |
| `InGameController` (`client/control/InGameController.java:2217,2351,4862`) | call / co-change | 2 | `git grep getTurnsToReach`, `git show 3779f7324` `[AI-verified]` | retest only |
| `SwingGUI` / `Widgets` / `EuropePanel` (`SwingGUI.java:2723`, `Widgets.java:1201`, `EuropePanel.java:192`) | call | 2 | `git grep SelectDestinationDialog` `[AI-verified]` | retest only |
| `EuropeanAIPlayer` (`server/ai/EuropeanAIPlayer.java:809,1289,1316,2125`) | data / call | 2 | `git grep getTurnsToReach`, `Cargo.getTurns` `[AI-verified]` | retest only |
| `MilitaryCoordinator` (`server/ai/military/MilitaryCoordinator.java:208,213,238,392`) | call | 2 | `git grep getTurnsToReach` | retest only |
| `TransportMission` (`server/ai/mission/TransportMission.java:420,1115,1191`) | data / call | 2 | `git grep getTurnsToReach`, `Cargo.getTurns`, `git show 3779f7324` | retest only |
| `AIUnit` (`server/ai/AIUnit.java:732`) | call | 2 | `git grep getTurnsToReach` | retest only |
| `Map` (`common/model/Map.java:1299`) | call | 2 | `git grep GoalDeciders` `[AI-verified]` | retest only |
| `TransportMissionTest` (`test/.../server/ai/mission/TransportMissionTest.java:190`) | call | 2 | `git grep getTurnsToReach` | retest only |
| `EscortUnitMission` / `IdleAtSettlementMission` / `IndianBringGiftMission` / `IndianDemandMission` | inheritance | 2 | `git grep travelToTarget(` *(inherit `Mission.travelToTarget`)* `[AI-verified]` | retest only |

### Ripple-Effect Dependency Graph

![Ripple-Effect Dependency Graph](https://raw.githubusercontent.com/Malekk06/freecol/assignment_Sakha-Faiz-Darmadi/docs/impact-analysis/23086204/04-ripple-effect-graph.png)

*Figure 4. Ripple-effect dependency graph propagating outward from `PathNode.getTotalTurns()` (SIS) to Level-1 direct dependents, Level-2 indirect callers/tests, and the static-tool false positive (`MapViewer`).*

---

## B4

### Check Your Estimate

#### 1. Manual Code Trace (SIS → Level 1 → Level 2)

```text
[SIS]     PathNode.getTotalTurns()                (PathNode.java:250-255)
            └─ if (path.getMovesLeft() == 0) n++;  (line 253)
   │
   ▼  (call)
[Level 1] Unit.getTurnsToReach(start, end, ...)   (Unit.java:3170-3174)
            └─ return (path == null) ? MANY_TURNS : path.getTotalTurns();
   │
   ├──▶ [Level 2: call/data] InGameController.loadUnitAtStop()  (InGameController.java:2351)
   │      └─ turns += unit.getTurnsToReach(start, trs.getLocation());
   │      └─ passed to trs.getImportAmount(type, turns) & getExportAmount(type, turns)
   │
   └──▶ [Level 2: call/test] TradeRouteTest.testTradeRoute()       (TradeRouteTest.java:53-60)
          └─ assertEquals(2, wagon.getTurnsToReach(colony2));
          └─ assertEquals(4, wagon.getTurnsToReach(colony3));
```

- **Verified trace:** `PathNode.getTotalTurns()` feeds `Unit.getTurnsToReach(Location, Location, Unit, CostDecider)` at [`Unit.java#L3173`](https://github.com/Malekk06/freecol/blob/77e30b7034a971d3ad2d48f84cee7d2561f085f2/src/net/sf/freecol/common/model/Unit.java#L3170-L3174) (forwarded from lines 3138 and 3152). At Level 2, [`InGameController.java#L2351`](https://github.com/Malekk06/freecol/blob/77e30b7034a971d3ad2d48f84cee7d2561f085f2/src/net/sf/freecol/client/control/InGameController.java#L2345-L2361) accumulates those turns to forecast import/export surpluses along enhanced trade routes, while [`TradeRouteTest.java#L53-L60`](https://github.com/Malekk06/freecol/blob/77e30b7034a971d3ad2d48f84cee7d2561f085f2/test/src/net/sf/freecol/common/model/TradeRouteTest.java#L53-L60) directly asserts the old turn values.

#### 2. Likely False Positive (FPIS)

- **`MapViewer` ([`MapViewer.java#L1192-L1223`](https://github.com/Malekk06/freecol/blob/77e30b7034a971d3ad2d48f84cee7d2561f085f2/src/net/sf/freecol/client/gui/mapviewer/MapViewer.java#L1192-L1223)):** Flagged by class-level `jdeps` (`MapViewer -> PathNode`) because it renders path turn labels on the map. Direct inspection confirms it calls `p.getTurns()` (the node's stored turn field) and **never** calls `getTotalTurns()`, so it is unaffected by this CR.

#### 3. Potentially Missing Items (Possible DIS)

- **Test suites & build configuration (`test/` & `build.xml`):** Compiling and scanning only `src/` with `jdeps` omits `test/src/` (`TradeRouteTest`, `TransportMissionTest`, `MissionAssignmentTest`) and Ant test targets (`build.xml`), which would be missed without scanning `test/` separately.
- **Secondary compensation & dynamic/reflection paths:** [`SelectDestinationDialog.java#L505`](https://github.com/Malekk06/freecol/blob/77e30b7034a971d3ad2d48f84cee7d2561f085f2/src/net/sf/freecol/client/gui/dialog/SelectDestinationDialog.java#L503-L506) executes `if (p.getMovesLeft() < unit.getInitialMovesLeft()) turns++;` immediately after `p.getTotalTurns()`, meaning `movesLeft == 0` previously caused a double increment; additionally, save-game/XML fixtures or `Introspector`-based reflection do not appear in static call graphs.

---

## B5

### Effort, Risk & Tool Reflection

#### Effort and Risk Estimate

| Metric | Estimate | Rationale |
|---|---|---|
| **Components to Modify** | **2** | `PathNode.java` (remove line 253) and `TradeRouteTest.java` (update expected turn-count assertions noted in #117). |
| **Components to Retest Only** | **25** *(24 excluding FPIS `MapViewer`)* | 15 Level-1 direct callers, 9 Level-2 UI/controller/AI/test callers, plus 1 verification check on `MapViewer`. |
| **Risk Rating** | **Medium** | The code change itself is a one-line removal, so syntactic risk is low; however, `getTotalTurns()` feeds UI travel-time displays, trade-route cargo planning, and 11 server AI scoring/mission classes where `movesLeft == 0` edge cases can shift AI behaviour and break turn assertions. |

#### Tool Reflection

| Tool / Technique | Strength | Limitation |
|---|---|---|
| **`jdeps` + `javap` (JDK 23)** | Automatically lists every compiled class-level inbound edge to `PathNode` and verifies exact JVM bytecode (`ifne`, `iinc`). | Operates at class granularity rather than method granularity (producing false positives such as `MapViewer`) and omits uncompiled `test/` classes unless built separately. |
| **`git grep`** | Pinpoints exact line numbers for all `getTotalTurns()` and `getTurnsToReach()` calls across both `src/` and `test/`. | Purely textual matching; does not resolve inheritance (`Mission.travelToTarget()`) or multi-hop data flow without manual inspection. |
| **`git blame` / `git show`** | Traces line 253 directly to commit `bb506bb867` and reveals historical co-change coupling across packages. | Large refactoring commits (e.g., `3779f7324`, `118eefe60`, copyright updates) inflate co-change counts without proving runtime dependency. |
| **AI Coding Assistant (Antigravity)** | Accelerates cross-file Level-2 tracing and spotting edge-case interactions (`MapViewer` using `getTurns()`, `SelectDestinationDialog` line 505). | Outputs must be verified line-by-line against actual source files and compiler/static-analysis tools to avoid missed or misclassified callers. |
