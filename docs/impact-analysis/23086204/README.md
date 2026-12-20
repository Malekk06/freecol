# Impact Analysis: Fix Overestimated "Go To" Turn Count in `PathNode.getTotalTurns()` (FreeCol #117)

> [!IMPORTANT]
> **Pre-Implementation Impact Analysis** — No source code has been modified on this branch.  
> **CR Classification:** Corrective Maintenance (ISO/IEC 14764) &nbsp;|&nbsp; **Estimated Scope:** 2 Modify, 25 Retest Only &nbsp;|&nbsp; **Risk:** Medium

| Student Name | Matric Number | Repository & Branch | Upstream Issue | Baseline Commit |
|---|---|---|---|---|
| **Sakha Faiz Darmadi** | `23086204` | [`Malekk06/freecol`](https://github.com/Malekk06/freecol) (`assignment_Sakha-Faiz-Darmadi` → `sf-auto-merge`) | [FreeCol/freecol#117](https://github.com/FreeCol/freecol/issues/117) | [`77e30b703`](https://github.com/Malekk06/freecol/commit/77e30b7034a971d3ad2d48f84cee7d2561f085f2) |

---

# Part A: Impact Analysis in the Maintenance Process

## A1
**Describe and Classify the CR**

This Change Request fixes an off-by-one turn calculation defect in [`PathNode.getTotalTurns()`](https://github.com/Malekk06/freecol/blob/77e30b7034a971d3ad2d48f84cee7d2561f085f2/src/net/sf/freecol/common/model/PathNode.java#L250-L255), where line 253 adds an extra turn whenever the final node has zero moves left (`if (path.getMovesLeft() == 0) n++;`), as reported in [FreeCol Issue #117](https://github.com/FreeCol/freecol/issues/117). Removing this line changes the observable "go to" turn count whenever a unit expends all remaining moves on the last step of its path.

Under **ISO/IEC 14764**, this CR is classified as **Corrective Maintenance** because it repairs an existing functional defect introduced in commit `bb506bb867` rather than adding new features, adapting to a new platform, or restructuring code without changing behaviour. After the fix, destination dialogs, unit path estimates, trade-route calculations, and AI mission scoring observe accurate turn counts instead of off-by-one overestimates.

---

## A2
**Position Impact Analysis in the Maintenance Process**

Under the **ISO/IEC 14764** maintenance process (corresponding to the **Analysis** phase in **IEEE 1219**), impact analysis is performed during the **Problem and Modification Analysis** activity.

| Process Element | Details for FreeCol #117 |
|---|---|
| **Maintenance Phase** | **Problem and Modification Analysis** (ISO/IEC 14764) / **Analysis** (IEEE 1219) |
| **Inputs Received** | Change request ([FreeCol #117](https://github.com/FreeCol/freecol/issues/117)), repository source and test suite on `sf-auto-merge`, legacy documentation (`doc/FreeCol.tex`, `doc/developer.tex`), and repository history (`git log` / `git blame`). |
| **Decision Supported** | Evaluates whether removing line 253 in `PathNode.getTotalTurns()` is safe and well-scoped before modifying code—identifying affected UI, model, AI, and test components, confirming required test updates (`TradeRouteTest`), and assessing regression risk. |

---

## A3
**Define the Impact Sets**

| Set | Definition (In My Own Words) | Contents for This CR |
|---|---|---|
| **SIS** *(Starting Impact Set)* | Initial components directly identified as requiring modification to implement the CR. | `PathNode.getTotalTurns()` in [`PathNode.java`](https://github.com/Malekk06/freecol/blob/77e30b7034a971d3ad2d48f84cee7d2561f085f2/src/net/sf/freecol/common/model/PathNode.java#L250-L255) (specifically line 253). |
| **CIS** *(Candidate Impact Set)* | Predicted set of all components (SIS plus direct and indirect dependents) estimated to be affected. | **27 components** across `common.model`, `common.model.pathfinding`, `client.gui`, `client.gui.dialog`, `client.control`, `server.ai`, `server.ai.mission`, and `test` (detailed in **B3**). |
| **AIS** *(Actual Impact Set)* | True set of components that actually require modification or re-verification once implemented and tested. | Unknown until implementation and test execution; expected to cover `PathNode.java`, `TradeRouteTest.java`, and runtime turn estimates in active `getTotalTurns()` callers, minus false positives. |
| **FPIS** *(False Positive Impact Set = `CIS − AIS`)* | Predicted CIS candidates that turn out not to be affected at runtime. | Likely includes [`MapViewer.java`](https://github.com/Malekk06/freecol/blob/77e30b7034a971d3ad2d48f84cee7d2561f085f2/src/net/sf/freecol/client/gui/mapviewer/MapViewer.java#L1192-L1223), flagged by class-level `jdeps` for referencing `PathNode`, yet only reading `getTurns()` rather than `getTotalTurns()`. |
| **DIS** *(Discovered Impact Set = `AIS − CIS`)* | Actual impacted components missed by the initial prediction. | Could include test classes omitted from production-only `jdeps` scans or secondary adjustment logic like [`SelectDestinationDialog.java#L505`](https://github.com/Malekk06/freecol/blob/77e30b7034a971d3ad2d48f84cee7d2561f085f2/src/net/sf/freecol/client/gui/dialog/SelectDestinationDialog.java#L503-L506) if follow-up UI tuning is needed. |

---

## A4
**Traceability vs. Dependency Analysis**

| Technique | What It Traces |
|---|---|
| **Traceability Analysis** | Follows explicit horizontal and vertical links across software artefacts (requirements specs, architecture/design docs, source code, and test cases). |
| **Dependency Analysis** | Inspects structural relationships directly within source code, bytecode, configuration, and commit history (calls, data reads/writes, inheritance, and co-change coupling). |

**Primary Choice for This CR:** **Dependency analysis**. FreeCol's legacy documentation consists of a LaTeX user manual ([`doc/FreeCol.tex`](https://github.com/Malekk06/freecol/blob/77e30b7034a971d3ad2d48f84cee7d2561f085f2/doc/FreeCol.tex)), a high-level developer guide ([`doc/developer.tex`](https://github.com/Malekk06/freecol/blob/77e30b7034a971d3ad2d48f84cee7d2561f085f2/doc/developer.tex)), and method-level Javadoc comments—there is **no formal requirements-to-design-to-code traceability matrix** linking pathfinding calculations to UI and AI callers. Static bytecode dependencies (`jdeps` / `javap`), reference tracing (`git grep`), and version history (`git blame` / `git show`) therefore provide direct, verifiable evidence.

---

# Part B: Performing the Impact Analysis

## B1
**Identify the SIS**

| Component | File Path & Lines | Expected Direct Change |
|---|---|---|
| `PathNode.getTotalTurns()` | [`src/net/sf/freecol/common/model/PathNode.java#L250-L255`](https://github.com/Malekk06/freecol/blob/77e30b7034a971d3ad2d48f84cee7d2561f085f2/src/net/sf/freecol/common/model/PathNode.java#L250-L255) | Remove line 253 (`if (path.getMovesLeft() == 0) n++;`) so `getTotalTurns()` returns `getLastNode().getTurns()`. |

```java
// src/net/sf/freecol/common/model/PathNode.java (lines 250-255)
public int getTotalTurns() {
    PathNode path = getLastNode();
    int n = path.getTurns();
    if (path.getMovesLeft() == 0) n++;   // <-- SIS target (line 253)
    return n;
}
```

**How the SIS was found:**
1. **Issue inspection:** [FreeCol #117](https://github.com/FreeCol/freecol/issues/117) directly identifies `PathNode.java#L253` as the root cause.
2. **Source & bytecode verification:** Confirmed line 253 is present on `sf-auto-merge` and verified compiled instructions (`getMovesLeft()`, `ifne 20`, `iinc 2, 1`) via `javap -c -p`.
3. **Origin confirmation:** Used `git blame` to trace line 253 to commit `bb506bb867` (*"PathNode.getTotalTurns should account for movesLeft == 0."*).

---

## B2
**Dependency Analysis with Tools**

### 1. Static Bytecode Analysis — `jdeps` & `javap` (JDK 23)

```powershell
javac -encoding UTF-8 -cp "jars/*" -d build @sources.txt
jdeps -cp "jars/*;build" -verbose:class -filter:none build
javap -c -p -cp "jars/*;build" net.sf.freecol.common.model.PathNode
```

<p align="center">
  <img src="https://raw.githubusercontent.com/Malekk06/freecol/assignment_Sakha-Faiz-Darmadi/docs/impact-analysis/23086204/01-jdeps-javap-static-analysis.png" alt="jdeps and javap static analysis output" width="94%">
</p>
<p align="center"><em>Figure 1. JDK 23 <code>jdeps</code> inbound class edges onto <code>PathNode</code> (57 edges) and <code>javap -c -p</code> bytecode verification of <code>getTotalTurns()</code>.</em></p>

- **What it shows:** `jdeps` identifies **57 class-level inbound dependency edges** referencing `net.sf.freecol.common.model.PathNode` across `client.control`, `client.gui`, `client.gui.dialog`, `client.gui.mapviewer`, `common.model`, `common.model.pathfinding`, and `server.ai.*`. The `javap` disassembly confirms the exact conditional increment (`ifne 20`, `iinc 2, 1`) at bytecode offsets `14–17`.

---

### 2. Call & Data-Flow Reference Tracing — `git grep`

```powershell
git grep -n "getTotalTurns" src/ test/
git grep -n "getTurnsToReach" src/ test/
```

<p align="center">
  <img src="https://raw.githubusercontent.com/Malekk06/freecol/assignment_Sakha-Faiz-Darmadi/docs/impact-analysis/23086204/02-git-grep-references.png" alt="git grep reference and data-flow trace" width="94%">
</p>
<p align="center"><em>Figure 2. Method-level <code>git grep</code> trace of all <code>getTotalTurns()</code> callers (Level 1) and downstream <code>Unit.getTurnsToReach(...)</code> callers (Level 2).</em></p>

- **What it shows:** `PathNode.getTotalTurns()` has **29 direct call sites** across 15 production classes (`Unit`, `SelectDestinationDialog`, `GoalDeciders`, `Cargo`, `NativeAIPlayer`, `REFAIPlayer`, `Mission`, and 8 mission subclasses). Tracing `Unit.getTurnsToReach(...)` exposes **20 Level-2 call sites**, including `InGameController`, `EuropeanAIPlayer`, `MilitaryCoordinator`, `TransportMission`, `TradeRouteTest` (lines 53–60), and `TransportMissionTest` (line 190).

---

### 3. Version History & Co-Change Analysis — `git blame` & `git show`

```powershell
git blame -L 244,256 src/net/sf/freecol/common/model/PathNode.java
git show --stat bb506bb867
git show --stat --oneline 3779f7324
```

<p align="center">
  <img src="https://raw.githubusercontent.com/Malekk06/freecol/assignment_Sakha-Faiz-Darmadi/docs/impact-analysis/23086204/03-git-blame-cochange.png" alt="git blame and co-change version history" width="94%">
</p>
<p align="center"><em>Figure 3. Line-level <code>git blame</code> on <code>PathNode.getTotalTurns()</code>, originating commit <code>bb506bb867</code>, and co-change commit <code>3779f7324</code>.</em></p>

- **What it shows:** `git blame` isolates line 253 to commit `bb506bb867` (24 Nov 2014). Historical co-change commits such as `3779f7324` (30 files) and `118eefe60` (56 files) confirm recurring co-change coupling across `PathNode.java`, `SelectDestinationDialog.java`, `GoalDeciders.java`, `InGameController.java`, `Unit.java`, and `server/ai/mission/*.java`.

---

> [!NOTE]
> **AI Coding Assistant Disclosure (Supplementary Tool)**  
> An AI coding assistant (Antigravity) was used alongside `jdeps`, `javap`, `git grep`, and `git blame` to cross-check Level-2 propagation paths and verify candidate false positives.  
> **Prompt used:** *"Trace all callers of `PathNode.getTotalTurns()` across `src/` and `test/`, verify Level-1 to Level-2 propagation (including `Unit.getTurnsToReach` and `Cargo.getTurns`), and check whether `MapViewer` uses `getTotalTurns()` or `getTurns()`."*  
> Every AI-checked item was independently verified against repository source lines, `jdeps`, and `git grep` output, and is marked `[AI-verified]` in **B3**.

---

## B3
**Build the CIS with Ripple Levels**

> **CIS Summary:** **27 total components** — **1** SIS (`Modify`), **1** impacted test file (`Modify`), and **25** Level-1/Level-2 dependents (`Retest only`, including `MapViewer` verified as FPIS in **B4**).

| Component | Dependency Type | Ripple Level | How Found | Action |
|---|---|---|---|---|
| `PathNode.getTotalTurns()` (`common/model/PathNode.java:250-255`) | — *(SIS)* | **Level 0** *(SIS)* | Issue #117, `javap`, `git blame` | **Modify** |
| `Unit` (`common/model/Unit.java:132,2951,3173,3263,3266,3291,3424`) | call | Level 1 | `jdeps`, `git grep`, `git log` | Retest only |
| `SelectDestinationDialog` (`client/gui/dialog/SelectDestinationDialog.java:503,505`) | call / data | Level 1 | `jdeps`, `git grep`, `git show 3779f7324` | Retest only |
| `GoalDeciders` (`common/model/pathfinding/GoalDeciders.java:128`) | call | Level 1 | `jdeps`, `git grep`, `git show 3779f7324` | Retest only |
| `Cargo` / `CargoPlan` (`server/ai/Cargo.java:186,191-192`) | call / data | Level 1 | `jdeps`, `git grep` | Retest only |
| `NativeAIPlayer` (`server/ai/NativeAIPlayer.java:533,630`) | call | Level 1 | `jdeps`, `git grep` | Retest only |
| `REFAIPlayer` (`server/ai/REFAIPlayer.java:424`) | call | Level 1 | `jdeps`, `git grep` | Retest only |
| `Mission` (`server/ai/mission/Mission.java:787-788`) | call | Level 1 | `jdeps`, `git grep` | Retest only |
| `BuildColonyMission` (`server/ai/mission/BuildColonyMission.java:151`) | call | Level 1 | `jdeps`, `git grep` | Retest only |
| `CashInTreasureTrainMission` (`server/ai/mission/CashInTreasureTrainMission.java:169`) | call | Level 1 | `jdeps`, `git grep` | Retest only |
| `DefendSettlementMission` (`server/ai/mission/DefendSettlementMission.java:125`) | call | Level 1 | `jdeps`, `git grep` | Retest only |
| `MissionaryMission` (`server/ai/mission/MissionaryMission.java:128`) | call | Level 1 | `jdeps`, `git grep` | Retest only |
| `PioneeringMission` (`server/ai/mission/PioneeringMission.java:238,242`) | call | Level 1 | `jdeps`, `git grep` | Retest only |
| `PrivateerMission` (`server/ai/mission/PrivateerMission.java:148`) | call | Level 1 | `jdeps`, `git grep` | Retest only |
| `ScoutingMission` (`server/ai/mission/ScoutingMission.java:149,151,153`) | call | Level 1 | `jdeps`, `git grep` | Retest only |
| `UnitSeekAndDestroyMission` (`server/ai/mission/UnitSeekAndDestroyMission.java:148,174`) | call | Level 1 | `jdeps`, `git grep` | Retest only |
| `MapViewer` (`client/gui/mapviewer/MapViewer.java:1192,1216,1222-1223`) | call *(jdeps class edge)* | Level 1 *(candidate)* | `jdeps`, source check `[AI-verified]` *(FPIS in B4)* | Retest only |
| `TradeRouteTest` (`test/.../common/model/TradeRouteTest.java:53-60`) | call | Level 2 | Issue #117, `git grep getTurnsToReach` | **Modify** *(update assertions)* |
| `InGameController` (`client/control/InGameController.java:2217,2351,4862`) | call / co-change | Level 2 | `git grep getTurnsToReach`, `git show 3779f7324` `[AI-verified]` | Retest only |
| `SwingGUI` / `Widgets` / `EuropePanel` (`SwingGUI.java:2723`, `Widgets.java:1201`, `EuropePanel.java:192`) | call | Level 2 | `git grep SelectDestinationDialog` `[AI-verified]` | Retest only |
| `EuropeanAIPlayer` (`server/ai/EuropeanAIPlayer.java:809,1289,1316,2125`) | data / call | Level 2 | `git grep getTurnsToReach`, `Cargo.getTurns` `[AI-verified]` | Retest only |
| `MilitaryCoordinator` (`server/ai/military/MilitaryCoordinator.java:208,213,238,392`) | call | Level 2 | `git grep getTurnsToReach` | Retest only |
| `TransportMission` (`server/ai/mission/TransportMission.java:420,1115,1191`) | data / call | Level 2 | `git grep getTurnsToReach`, `Cargo.getTurns`, `git show 3779f7324` | Retest only |
| `AIUnit` (`server/ai/AIUnit.java:732`) | call | Level 2 | `git grep getTurnsToReach` | Retest only |
| `Map` (`common/model/Map.java:1299`) | call | Level 2 | `git grep GoalDeciders` `[AI-verified]` | Retest only |
| `TransportMissionTest` (`test/.../server/ai/mission/TransportMissionTest.java:190`) | call | Level 2 | `git grep getTurnsToReach` | Retest only |
| `EscortUnitMission` / `IdleAtSettlementMission` / `IndianBringGiftMission` / `IndianDemandMission` | inheritance | Level 2 | `git grep travelToTarget(` *(inherit `Mission.travelToTarget`)* `[AI-verified]` | Retest only |

### Ripple-Effect Dependency Graph

<p align="center">
  <img src="https://raw.githubusercontent.com/Malekk06/freecol/assignment_Sakha-Faiz-Darmadi/docs/impact-analysis/23086204/04-ripple-effect-graph.png" alt="Ripple-Effect Dependency Graph" width="96%">
</p>
<p align="center"><em>Figure 4. Ripple-effect graph propagating outward from <code>PathNode.getTotalTurns()</code> (SIS) through Level 1 and Level 2 dependents, including the <code>MapViewer</code> false positive.</em></p>

---

## B4
**Check Your Estimate**

### 1. Manual Code Trace (`SIS → Level 1 → Level 2`)

```text
[SIS]     PathNode.getTotalTurns()                  (PathNode.java:250-255)
            └─ if (path.getMovesLeft() == 0) n++;    (line 253)
   │
   ▼  (call)
[Level 1] Unit.getTurnsToReach(start, end, ...)     (Unit.java:3170-3174)
            └─ return (path == null) ? MANY_TURNS : path.getTotalTurns();
   │
   ├──▶ [Level 2: call/data] InGameController.loadUnitAtStop()  (InGameController.java:2351)
   │      └─ turns += unit.getTurnsToReach(start, trs.getLocation());
   │      └─ feeds trs.getImportAmount(type, turns) & getExportAmount(type, turns)
   │
   └──▶ [Level 2: call/test] TradeRouteTest.testTradeRoute()       (TradeRouteTest.java:53-60)
          └─ assertEquals(2, wagon.getTurnsToReach(colony2));
          └─ assertEquals(4, wagon.getTurnsToReach(colony3));
```

- **Code verification:** [`Unit.getTurnsToReach(...)`](https://github.com/Malekk06/freecol/blob/77e30b7034a971d3ad2d48f84cee7d2561f085f2/src/net/sf/freecol/common/model/Unit.java#L3170-L3174) directly calls `path.getTotalTurns()` at line 3173 (forwarded by overloads at lines 3138 and 3152). At Level 2, [`InGameController.java#L2351`](https://github.com/Malekk06/freecol/blob/77e30b7034a971d3ad2d48f84cee7d2561f085f2/src/net/sf/freecol/client/control/InGameController.java#L2345-L2361) accumulates those turn counts to project colony import/export demand along enhanced trade routes, and [`TradeRouteTest.java#L53-L60`](https://github.com/Malekk06/freecol/blob/77e30b7034a971d3ad2d48f84cee7d2561f085f2/test/src/net/sf/freecol/common/model/TradeRouteTest.java#L53-L60) directly asserts the legacy turn counts.

### 2. Likely False Positive (`FPIS`)

> [!NOTE]
> **`MapViewer` ([`MapViewer.java#L1192-L1223`](https://github.com/Malekk06/freecol/blob/77e30b7034a971d3ad2d48f84cee7d2561f085f2/src/net/sf/freecol/client/gui/mapviewer/MapViewer.java#L1192-L1223)):** Flagged by class-level `jdeps` (`MapViewer -> PathNode`) because it renders turn numbers along paths on the map. Direct inspection confirms it reads `p.getTurns()` (the per-node field) and **never** calls `getTotalTurns()`, making it a false positive.

### 3. Potentially Missing Items (`Possible DIS`)

> [!WARNING]
> - **Test bytecode & Ant build configuration (`test/` & `build.xml`):** Running `jdeps` solely on compiled `src/` bytecode omits `test/src/` classes (`TradeRouteTest`, `TransportMissionTest`, `MissionAssignmentTest`) and Ant test configuration (`build.xml`).
> - **Secondary compensation & dynamic/reflection paths:** [`SelectDestinationDialog.java#L505`](https://github.com/Malekk06/freecol/blob/77e30b7034a971d3ad2d48f84cee7d2561f085f2/src/net/sf/freecol/client/gui/dialog/SelectDestinationDialog.java#L503-L506) executes `if (p.getMovesLeft() < unit.getInitialMovesLeft()) turns++;` right after `p.getTotalTurns()`, so `movesLeft == 0` previously caused a double increment; saved-game XML fixtures and `Introspector`-based reflection are also invisible to static call graphs.

---

## B5
**Effort, Risk & Tool Reflection**

### Effort & Risk Estimate

| Metric | Estimate | Rationale |
|---|---|---|
| **Components to Modify** | **2** | `PathNode.java` (remove line 253) and `TradeRouteTest.java` (update turn-count assertions noted in #117). |
| **Components to Retest Only** | **25** *(24 excluding FPIS `MapViewer`)* | 15 Level-1 direct callers, 9 Level-2 UI/controller/AI/test callers, plus 1 verification check on `MapViewer`. |
| **Risk Rating** | **Medium** | The code edit is a single-line removal with minimal syntactic risk, *but* `getTotalTurns()` drives UI travel estimates (`SelectDestinationDialog`), trade-route cargo planning (`InGameController`), and 11 server AI scoring/mission classes where `movesLeft == 0` boundary cases can shift AI behaviour and fail test assertions. |

### Tool Reflection

| Tool / Technique | Strength | Limitation |
|---|---|---|
| **`jdeps` + `javap` (JDK 23)** | Automatically enumerates every compiled class-level inbound edge to `PathNode` and verifies exact JVM bytecode (`ifne`, `iinc`). | Operates at class granularity rather than method granularity (producing false positives such as `MapViewer`) and misses uncompiled `test/` classes unless built separately. |
| **`git grep`** | Pinpoints exact line numbers for every `getTotalTurns()` and `getTurnsToReach()` call across both `src/` and `test/`. | Purely textual matching; does not resolve inheritance (`Mission.travelToTarget()`) or multi-hop data flow without manual inspection. |
| **`git blame` / `git show`** | Traces line 253 directly to commit `bb506bb867` and reveals historical co-change coupling across packages. | Bulk refactoring commits (e.g., `3779f7324`, `118eefe60`, copyright updates) inflate co-change counts without proving runtime causation. |
| **AI Coding Assistant (Antigravity)** | Accelerates cross-file Level-2 tracing and spotting subtle edge cases (`MapViewer` using `getTurns()`, `SelectDestinationDialog#L505`). | Outputs must be verified line-by-line against source code and static-analysis tools to avoid missed or misclassified callers. |
