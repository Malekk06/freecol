# Impact Analysis: Fix Overestimated "Go To" Turn Count in `PathNode.getTotalTurns()` (FreeCol #117)

**Student Name:** Sakha Faiz Darmadi  
**Matric Number:** 23086204  
**Branch:** `assignment_Sakha-Faiz-Darmadi` (comparing against `sf-auto-merge`)  
**Repository:** `https://github.com/Malekk06/freecol`  
**Upstream Issue:** [FreeCol/freecol#117 — go to turns is wrong](https://github.com/FreeCol/freecol/issues/117)

---

## A1

The Change Request fixes an off-by-one turn calculation bug in `PathNode.getTotalTurns()` (`src/net/sf/freecol/common/model/PathNode.java`), where line 253 increments the returned turn count by one whenever the final node has zero moves remaining (`if (path.getMovesLeft() == 0) n++;`), as reported in [FreeCol Issue #117](https://github.com/FreeCol/freecol/issues/117). Removing this extra increment changes the reported "go to" turn count when a unit exhausts its moves on the final step of a path.

This CR is classified as **Corrective Maintenance** under ISO/IEC 14764 because it repairs an existing functional defect introduced in commit `bb506bb867` rather than adding new functionality, adapting to a new environment, or restructuring code without changing behaviour. After the fix, players and AI subsystems observe accurate turn estimates instead of off-by-one overestimates.

---

## A2

Under the **ISO/IEC 14764** maintenance process (corresponding to the *Analysis* phase in IEEE 1219), impact analysis takes place during the **Problem and Modification Analysis** activity.

- **Inputs received:** The modification request ([FreeCol Issue #117](https://github.com/FreeCol/freecol/issues/117)), the current repository source and test suite on `sf-auto-merge`, existing documentation (`doc/FreeCol.tex`, `doc/developer.tex`), and repository change history (`git log` / `git blame`).
- **Decision supported for this CR:** Determines whether removing `if (path.getMovesLeft() == 0) n++;` in `PathNode.getTotalTurns()` is safe and well-scoped by identifying all UI, model, AI, and test dependents, assessing the ripple effect across packages, and estimating regression testing effort and risk before modifying any source code.

---

## A3

- **Starting Impact Set (SIS):** The initial set of software components expected to require direct modification to implement the CR.
  - *For this CR:* `PathNode.getTotalTurns()` in `src/net/sf/freecol/common/model/PathNode.java` (lines 250–255, specifically removing line 253).
- **Candidate Impact Set (CIS):** The predicted set of all components (SIS plus direct and indirect dependents) estimated to be affected by the change and requiring modification or retesting.
  - *For this CR:* 27 components across `common.model`, `common.model.pathfinding`, `client.gui`, `client.gui.dialog`, `client.control`, `server.ai`, `server.ai.mission`, and `test` (detailed in Section B3).
- **Actual Impact Set (AIS):** The true set of components that actually require code changes or behavioural re-verification once the modification is implemented and tested.
  - *For this CR:* Unknown until implementation and test execution; expected to include `PathNode.java`, `TradeRouteTest.java`, and runtime turn-count behaviour in active `getTotalTurns()` callers, excluding any static false positives.
- **False Positive Impact Set (FPIS = CIS − AIS):** Components included in the predicted CIS that turn out not to be affected at runtime.
  - *For this CR:* Likely includes `MapViewer.java` (`src/net/sf/freecol/client/gui/mapviewer/MapViewer.java`), which appears in class-level `jdeps` output for `PathNode` but only reads `PathNode.getTurns()` rather than `getTotalTurns()`.
- **Discovered Impact Set (DIS = AIS − CIS):** Components actually affected by the change that were missed during the initial analysis.
  - *For this CR:* Could include test classes omitted from production-only `jdeps` bytecode scans or secondary compensation logic such as `SelectDestinationDialog.java` line 505 (`if (p.getMovesLeft() < unit.getInitialMovesLeft()) turns++;`) if its travel-time display requires follow-up adjustment.

---

## A4

- **Traceability analysis** tracks explicit horizontal and vertical links across software artefacts (requirements specifications, architecture/design documents, source code, and test cases) to find what implements or tests a requirement.
- **Dependency analysis** inspects structural relationships directly within the code and artefacts (method calls, data reads/writes, inheritance, configuration references, and version co-change history) to trace how a change propagates.

For this CR, I rely primarily on **dependency analysis** because FreeCol is a legacy system whose documentation consists of a LaTeX user manual (`doc/FreeCol.tex`), a general developer guide (`doc/developer.tex`), and method-level Javadoc comments—there is no formal requirements-to-design-to-code traceability matrix linking pathfinding rules to UI and AI callers. Static bytecode dependencies (`jdeps` / `javap`), call/data tracing (`git grep`), and commit history (`git blame` / `git show`) therefore provide reliable, code-backed impact evidence.

---

## B1

The **Starting Impact Set (SIS)** consists of one production file and method expected to change directly:

| Component | File Path | Expected Direct Change |
|---|---|---|
| `PathNode.getTotalTurns()` | `src/net/sf/freecol/common/model/PathNode.java` (lines 250–255) | Remove line 253 (`if (path.getMovesLeft() == 0) n++;`) so `getTotalTurns()` returns `getLastNode().getTurns()`. |

**How it was found:**
1. Read [FreeCol Issue #117](https://github.com/FreeCol/freecol/issues/117), which directly points to `PathNode.java#L253`.
2. Inspected `src/net/sf/freecol/common/model/PathNode.java` lines 244–255 and confirmed line 253 is still present in `sf-auto-merge`.
3. Verified the compiled instructions with `javap -c -p` (`invokevirtual getMovesLeft()`, `ifne 20`, `iinc 2, 1`) and traced commit history via `git blame` to commit `bb506bb867` (`PathNode.getTotalTurns should account for movesLeft == 0.`).

---

## B2

Three complementary techniques/tools were used to trace dependencies outward from `PathNode.getTotalTurns()`, with AI assistance documented transparently below.

### 1. Static Bytecode Analysis — `jdeps` and `javap` (JDK 23)

All Java sources under `src/` were compiled cleanly with `javac`, and `jdeps -cp "jars/*;build" -verbose:class -filter:none build` was executed alongside `javap -c -p` on `net.sf.freecol.common.model.PathNode`.

![jdeps and javap static analysis output](https://raw.githubusercontent.com/Malekk06/freecol/assignment_Sakha-Faiz-Darmadi/docs/impact-analysis/23086204/01-jdeps-javap-static-analysis.png)

**What it shows:** `jdeps` identifies **57 class-level inbound dependency edges** referencing `net.sf.freecol.common.model.PathNode` across `client.control`, `client.gui`, `client.gui.dialog`, `client.gui.mapviewer`, `common.model`, `common.model.pathfinding`, and `server.ai.*`. The `javap` disassembly confirms the exact bytecode (`ifne 20` followed by `iinc 2, 1`) implementing line 253 inside `PathNode.getTotalTurns()`.

### 2. Call & Data-Flow Reference Tracing — `git grep`

Because `jdeps` reports dependencies at the class level rather than the method level, `git grep -n "getTotalTurns" src/ test/` and `git grep -n "getTurnsToReach" src/ test/` were run to isolate exact method-level callers and Level-2 propagation through `Unit.getTurnsToReach(...)`.

![git grep reference and data-flow trace](https://raw.githubusercontent.com/Malekk06/freecol/assignment_Sakha-Faiz-Darmadi/docs/impact-analysis/23086204/02-git-grep-references.png)

**What it shows:** `PathNode.getTotalTurns()` has **29 direct call sites** across 15 production classes (`Unit`, `SelectDestinationDialog`, `GoalDeciders`, `Cargo`, `NativeAIPlayer`, `REFAIPlayer`, `Mission`, and 8 mission subclasses). Tracing `Unit.getTurnsToReach(...)` reveals **20 Level-2 call sites**, including `InGameController`, `EuropeanAIPlayer`, `MilitaryCoordinator`, `TransportMission`, `TradeRouteTest` (lines 53–60), and `TransportMissionTest` (line 190).

### 3. Version History & Co-Change Analysis — `git blame` and `git show`

`git blame -L 244,256` on `PathNode.java` and `git show --stat` on historical commits touching `PathNode.java` were run to locate the origin of the bug and identify historically co-changing modules.

![git blame and co-change version history](https://raw.githubusercontent.com/Malekk06/freecol/assignment_Sakha-Faiz-Darmadi/docs/impact-analysis/23086204/03-git-blame-cochange.png)

**What it shows:** `git blame` isolates line 253 to commit `bb506bb867` (24 Nov 2014, `"PathNode.getTotalTurns should account for movesLeft == 0."`). Inspecting co-change commits such as `3779f7324` (30 files) and `118eefe60` (56 files) confirms recurring co-change coupling between `PathNode.java`, `SelectDestinationDialog.java`, `GoalDeciders.java`, `InGameController.java`, `Unit.java`, and `server/ai/mission/*.java`.

### AI Coding Assistant Disclosure

An AI coding assistant (Antigravity) was used alongside the primary tools above to cross-check Level-2 paths and verify candidate false positives.

- **Prompt used:** *"Trace all callers of `PathNode.getTotalTurns()` across `src/` and `test/`, verify Level-1 to Level-2 propagation (including `Unit.getTurnsToReach` and `Cargo.getTurns`), and check whether `MapViewer` uses `getTotalTurns()` or `getTurns()`."*
- Every AI-checked result was verified directly against repository source lines and `jdeps` / `git grep` output. Items verified with AI assistance are marked `[AI-verified]` in the CIS table below.

---

## B3

### Candidate Impact Set (CIS) Table

| # | Component | Dependency Type | Ripple Level | How Found | Action |
|---|---|---|---|---|---|
| 1 | `PathNode.getTotalTurns()` (`common/model/PathNode.java:250-255`) | — (SIS) | 0 | Issue #117, `javap`, `git blame` | **modify** |
| 2 | `Unit` (`common/model/Unit.java:132,2951,3173,3263,3266,3291,3424`) | call | 1 | `jdeps`, `git grep`, `git log` | retest only |
| 3 | `SelectDestinationDialog` (`client/gui/dialog/SelectDestinationDialog.java:503,505`) | call / data | 1 | `jdeps`, `git grep`, `git show 3779f7324` | retest only |
| 4 | `GoalDeciders` (`common/model/pathfinding/GoalDeciders.java:128`) | call | 1 | `jdeps`, `git grep`, `git show 3779f7324` | retest only |
| 5 | `Cargo` / `CargoPlan` (`server/ai/Cargo.java:186,191-192`) | call / data | 1 | `jdeps`, `git grep` | retest only |
| 6 | `NativeAIPlayer` (`server/ai/NativeAIPlayer.java:533,630`) | call | 1 | `jdeps`, `git grep` | retest only |
| 7 | `REFAIPlayer` (`server/ai/REFAIPlayer.java:424`) | call | 1 | `jdeps`, `git grep` | retest only |
| 8 | `Mission` (`server/ai/mission/Mission.java:787-788`) | call | 1 | `jdeps`, `git grep` | retest only |
| 9 | `BuildColonyMission` (`server/ai/mission/BuildColonyMission.java:151`) | call | 1 | `jdeps`, `git grep` | retest only |
| 10 | `CashInTreasureTrainMission` (`server/ai/mission/CashInTreasureTrainMission.java:169`) | call | 1 | `jdeps`, `git grep` | retest only |
| 11 | `DefendSettlementMission` (`server/ai/mission/DefendSettlementMission.java:125`) | call | 1 | `jdeps`, `git grep` | retest only |
| 12 | `MissionaryMission` (`server/ai/mission/MissionaryMission.java:128`) | call | 1 | `jdeps`, `git grep` | retest only |
| 13 | `PioneeringMission` (`server/ai/mission/PioneeringMission.java:238,242`) | call | 1 | `jdeps`, `git grep` | retest only |
| 14 | `PrivateerMission` (`server/ai/mission/PrivateerMission.java:148`) | call | 1 | `jdeps`, `git grep` | retest only |
| 15 | `ScoutingMission` (`server/ai/mission/ScoutingMission.java:149,151,153`) | call | 1 | `jdeps`, `git grep` | retest only |
| 16 | `UnitSeekAndDestroyMission` (`server/ai/mission/UnitSeekAndDestroyMission.java:148,174`) | call | 1 | `jdeps`, `git grep` | retest only |
| 17 | `TradeRouteTest` (`test/.../common/model/TradeRouteTest.java:53-60`) | call | 2 | Issue #117, `git grep getTurnsToReach` | **modify** (update assertions) |
| 18 | `InGameController` (`client/control/InGameController.java:2217,2351,4862`) | call / co-change | 2 | `git grep getTurnsToReach`, `git show 3779f7324` `[AI-verified]` | retest only |
| 19 | `SwingGUI` / `Widgets` / `EuropePanel` (`client/gui/SwingGUI.java:2723`, `Widgets.java:1201`, `EuropePanel.java:192`) | call | 2 | `git grep SelectDestinationDialog` `[AI-verified]` | retest only |
| 20 | `EuropeanAIPlayer` (`server/ai/EuropeanAIPlayer.java:809,1289,1316,2125`) | data / call | 2 | `git grep getTurnsToReach`, `Cargo.getTurns` `[AI-verified]` | retest only |
| 21 | `MilitaryCoordinator` (`server/ai/military/MilitaryCoordinator.java:208,213,238,392`) | call | 2 | `git grep getTurnsToReach` | retest only |
| 22 | `TransportMission` (`server/ai/mission/TransportMission.java:420,1115,1191`) | data / call | 2 | `git grep getTurnsToReach`, `Cargo.getTurns`, `git show 3779f7324` | retest only |
| 23 | `AIUnit` (`server/ai/AIUnit.java:732`) | call | 2 | `git grep getTurnsToReach` | retest only |
| 24 | `Map` (`common/model/Map.java:1299`) | call | 2 | `git grep GoalDeciders` `[AI-verified]` | retest only |
| 25 | `TransportMissionTest` (`test/.../server/ai/mission/TransportMissionTest.java:190`) | call | 2 | `git grep getTurnsToReach` | retest only |
| 26 | `EscortUnitMission` / `IdleAtSettlementMission` / `IndianBringGiftMission` / `IndianDemandMission` (`server/ai/mission/*.java`) | inheritance | 2 | `git grep travelToTarget(` (inherit `Mission.travelToTarget`) `[AI-verified]` | retest only |
| 27 | `MapViewer` (`client/gui/mapviewer/MapViewer.java:1192,1216,1222-1223`) | call *(jdeps class edge)* | 1 *(candidate)* | `jdeps`, source check `[AI-verified]` *(likely FPIS in B4)* | retest only |

### Ripple-Effect Dependency Graph

![Ripple-Effect Dependency Graph](https://raw.githubusercontent.com/Malekk06/freecol/assignment_Sakha-Faiz-Darmadi/docs/impact-analysis/23086204/04-ripple-effect-graph.png)

---

## B4

### Manual Code Trace (SIS → Level 1 → Level 2)

1. **SIS:** `PathNode.getTotalTurns()` (`src/net/sf/freecol/common/model/PathNode.java:250-255`) calls `getLastNode()`, reads `path.getTurns()`, and on line 253 executes `if (path.getMovesLeft() == 0) n++;`.
2. **Level 1 (`call`):** `Unit.getTurnsToReach(Location start, Location end, Unit carrier, CostDecider costDecider)` (`src/net/sf/freecol/common/model/Unit.java:3170-3174`) computes `PathNode path = this.findPath(start, end, carrier, costDecider, null);` and returns `(path == null) ? MANY_TURNS : path.getTotalTurns();` at line 3173. Its overloads `getTurnsToReach(Location end)` (line 3138) and `getTurnsToReach(Location start, Location end)` (line 3152) forward directly to line 3170.
3. **Level 2 (`call` & `data`):**
   - In `InGameController.loadUnitAtStop(Unit unit, LogBuilder lb)` (`src/net/sf/freecol/client/control/InGameController.java:2345-2361`), when `enhancedTradeRoutes` is enabled, line 2351 accumulates `turns += unit.getTurnsToReach(start, trs.getLocation());` and passes `turns` into `trs.getImportAmount(type, turns)` and `trs.getExportAmount(type, turns)` (lines 2352–2353) to decide how much cargo a trade-route unit should load.
   - Similarly, `TradeRouteTest.testTradeRoute()` (`test/src/net/sf/freecol/common/model/TradeRouteTest.java:53-60`) asserts `assertEquals(2, wagon.getTurnsToReach(colony2));` and `assertEquals(4, wagon.getTurnsToReach(colony3));`, which directly reflects the off-by-one `movesLeft == 0` behaviour.

### Likely False Positive (FPIS)

- **`MapViewer` (`src/net/sf/freecol/client/gui/mapviewer/MapViewer.java`):** Flagged by class-level `jdeps` (`MapViewer -> PathNode`) because it renders path turn markers on the game map. Manual inspection of lines 1192, 1216, and 1222–1223 confirms it reads `p.getTurns()` (the node's stored `turns` field) and **never** calls `getTotalTurns()`, making it a false positive for this CR.

### Potentially Missing Item (Possible DIS)

- **Test bytecode and build configuration (`test/` & `build.xml`):** Compiling and scanning only `src/` with `jdeps` omits `test/src/` classes (`TradeRouteTest`, `TransportMissionTest`, `MissionAssignmentTest`) and Ant test targets (`build.xml`), which would be missed without scanning `test/` separately.
- **Secondary compensation & dynamic/save-game effects:** `SelectDestinationDialog.java` line 505 contains `if (p.getMovesLeft() < unit.getInitialMovesLeft()) turns++;` right after `p.getTotalTurns()` (line 503), meaning `movesLeft == 0` previously caused a double increment; additionally, saved-game / AI mission regression scenarios loaded dynamically via reflection (`Introspector`) or XML test data do not appear in static call graphs.

---

## B5

### Effort and Risk Estimate

- **Estimated Size of Change:** **2 components to modify** (`PathNode.java` for the bug fix; `TradeRouteTest.java` to update expected turn assertions) and **25 components to retest only** (15 Level-1 dependents, 9 Level-2 dependents/tests, and 1 verification check on `MapViewer`, or 24 excluding the confirmed FPIS).
- **Risk Rating:** **Medium** — Although the source modification itself is a single-line removal in `PathNode.getTotalTurns()`, `getTotalTurns()` feeds UI destination turn estimates (`SelectDestinationDialog`), enhanced trade-route cargo calculations (`InGameController`), and 11 server AI scoring/mission-selection classes. Changing boundary cases where `movesLeft == 0` can shift AI mission priorities and break turn-count test assertions (`TradeRouteTest`) unless thoroughly regression-tested.

### Tool Reflection

| Tool / Technique | Strength | Limitation |
|---|---|---|
| `jdeps` + `javap` (JDK 23) | Automatically enumerates all compiled class-level inbound edges to `PathNode` and verifies exact bytecode instructions (`ifne`, `iinc`). | Operates at class granularity rather than method granularity (producing false positives such as `MapViewer`) and misses uncompiled `test/` classes unless built separately. |
| `git grep` | Pinpoints exact line numbers for every `getTotalTurns()` and `getTurnsToReach()` call across both `src/` and `test/`. | Purely textual matching; does not resolve polymorphism/inheritance (`Mission.travelToTarget()`) or indirect data flow without manual follow-up. |
| `git blame` / `git show` | Traces line 253 directly to commit `bb506bb867` and reveals historical co-change coupling across packages. | Bulk refactoring commits (e.g., `3779f7324`, `118eefe60`, and copyright updates) inflate co-change counts and do not prove runtime causation. |
| AI Coding Assistant (Antigravity) | Speeds up cross-file Level-2 call tracing and spotting subtle interactions like `MapViewer` (`getTurns()` vs `getTotalTurns()`). | Suggestions can miss or misclassify callers unless verified line-by-line against source code and compiler/static-analysis output. |
