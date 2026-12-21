# CR: Dragging more goods than a carrier can hold should load the amount that fits instead of cancelling (FreeCol#109)

Malek Shamsy Basha, 23094631. Branch `assignment_MALEK` on Malekk06/freecol, analysed at master `3166887ba`.

## A1. Describe and classify the CR

**CR:** When the player drags goods from a colony warehouse onto a wagon or ship that has only part of the space left, the transfer is cancelled and nothing moves. After the change, a plain drag should load the amount that fits, for example 10 of 20 ore when only 10 units of space are left.
Issue: https://github.com/FreeCol/freecol/issues/109 (moved to SourceForge improvement request #241).

**Classification: perfective.** The upstream project files this as an improvement request (SourceForge #241), not a bug. The cancel isn't a fault: it comes from a validity check that was added on purpose (commit `4d5efcb91`, BR#3344). The CR asks for better usability on a working feature: load what fits instead of refusing the whole drag. That is a user-requested enhancement, so it is perfective. It doesn't fix a fault (corrective) or respond to an environment change (adaptive). The pieces already exist: Shift-drag suggests the right amount, and `GoodsLabel.addCargo` already loads only what fits.

## A2. Position impact analysis in the maintenance process

In the IEEE 1219 process, impact analysis sits in the **Analysis** phase, after Problem/modification identification and classification, and before Design.
- **Input:** the validated CR (#109, classified as perfective), the source code, and whatever documentation exists. For FreeCol that's mostly Javadoc and git history.
- **Decision it supports:** whether to accept the CR and where to fix it. Here that means which class to change so that drags into a ship or wagon are clamped, while drags into a warehouse, Europe or a trade route behave as before. It also gives the size and risk of the change, so it can be scheduled.

## A3. Define the impact sets

- **SIS (Starting Impact Set):** the components I expect to change before any analysis. For this CR: the plain-drag branch of `DefaultTransferHandler.importGoods()`.
- **CIS (Candidate Impact Set):** everything the analysis says might be affected: the SIS plus everything reached from it through call, data, inheritance, configuration or co-change links. For this CR: the DropTarget implementations, `CargoPanel`, `Unit`'s capacity checks, the client and server load paths, and the panels that host the transfer handler (see B3).
- **AIS (Actual Impact Set):** what really has to change, known only after the fix is made. I expect only `importGoods()`, plus possibly a unit test.
- **FPIS (False Positive Impact Set):** items in the CIS that turn out not to be affected. For this CR: `QuickActionMenu` and the AI's `TransportMission.tryCargo`, which share `Unit.canAdd` and `getLoadableAmount` but never go through drag and drop.
- **DIS (Discovered Impact Set):** items affected that are not in the CIS. For this CR: the market drag in `DefaultTransferHandler.importMarket` → `MarketLabel.addCargo`, and the drop redirects in `DefaultTransferHandler.importData` that send goods dropped on a carrier's icon or on a cargo label to the `CargoPanel` (see B4).

## A4. Traceability vs dependency analysis

- **Traceability analysis** follows links between artefacts at different levels: requirement, design document, code and test.
- **Dependency analysis** follows links inside the code itself: calls, data use, inheritance.

FreeCol has no up-to-date requirements or design documents for drag and drop, only Javadoc, the issue text and commit messages. So I rely mainly on **dependency analysis** (jdeps and javap on the compiled classes), with git history as a weak traceability source: commit messages like BR#3344 and IR#199 link code changes back to bug reports.

## B1. Identify the SIS

| Component | File | Why it's in the SIS | How I found it |
|---|---|---|---|
| `DefaultTransferHandler.importGoods()`, plain-drag branch, lines 427–436 | `src/net/sf/freecol/client/gui/panel/DefaultTransferHandler.java` | On a plain drag the amount is only capped at `CARGO_SIZE` (100). Then `target.accepts(goods)` rejects it and `importFail` is returned, so nothing moves | Followed the issue's steps from the UI: the drag ends in `importData`, which goes to `importGoods`. Searched for `accepts(goods)` |

Root cause, traced by hand: `CargoPanel.accepts(goods)` → `Unit.canAdd` → `Unit.getNoAddReason`, which returns `CAPACITY_EXCEEDED` when `goods.getAmount() > getLoadableAmount(type)` (`Unit.java:4412`). So the whole drag is refused, even though `GoodsLabel.addCargo` (`GoodsLabel.java:139`) would have loaded only the loadable part.

Planned change: in the plain-drag branch, only when the target is a `CargoPanel`, use a positive `target.suggested(type)` amount before the `accepts` check. `CargoPanel.suggested()` already returns `carrier.getLoadableAmount(type)` (`CargoPanel.java:225`). Restricting this to `CargoPanel` avoids applying a warehouse suggestion to a warehouse drop.

## B2. Dependency analysis with tools

**Tool 1, static: `jdeps -verbose:class`** on the compiled client GUI classes, filtered to the classes that depend on `DefaultTransferHandler`, `DropTarget`, `CargoPanel` and `GoodsLabel` (Figure 1).
It identifies host and adjacent GUI classes to consider for retesting: `ColonyPanel`, `EuropePanel`, `PortPanel` and `TradeRouteInputPanel` all reference the handler, and `DropListener` and `ImageSelection` feed it.
Limitation: it works at class level only. It can't tell that `TradeRouteInputPanel` only ever transfers goods *types*, never goods.

![Figure 1](figure-1-jdeps-reverse-deps.png)

**Tool 2, static: `javap -c -p`** over every compiled class, searching the bytecode for call sites of `Unit.getLoadableAmount`, `Unit.canAdd`, `Unit.getNoAddReason`, `DropTarget/CargoPanel.accepts|suggested` and `CargoLabel.addCargo` (Figure 2).
This is a method-level call-site inventory. It shows that `importGoods` already calls `DropTarget.suggested`, and that the same capacity methods are used by the server (`InGameController.loadGoods`, `embarkUnit`) and the AI (`TransportMission.tryCargo`, `AIGoods.joinTransport`).

![Figure 2](figure-2-javap-call-sites.png)

**Tool 3, history: `git log` co-change** for `DefaultTransferHandler.java` since 2015, keeping only commits that touch at most 10 files so copyright and import sweeps don't swamp the result (Figure 3).
`DragListener` changed together with the handler most often (5 times), then `CargoPanel`, `ColonyPanel`, `QuickActionMenu` and `TradeRouteInputPanel` (3 each). Commit `4d5efcb91` (BR#3344) is the change that added the validity check before the amount dialog.

![Figure 3](figure-3-git-cochange.png)

AI use: Tools: Claude Code and OpenAI Codex. Exact prompt: “Work in /home/doctory/dev/freecol on the current branch assignment_MALEK. I am preparing the WIF3005 Software Maintenance and Evolution impact-analysis assignment for FreeCol issue #109: dragging more goods than fit cancels the move instead of loading the amount that fits. Before changing anything: inspect the current branch and understand the existing changes; read the relevant code around DefaultTransferHandler.importGoods(), DropTarget.accepts() and suggested(), CargoPanel.accepts(), suggested() and add(), GoodsLabel.addCargo(), Unit.canAdd(), getNoAddReason() and getLoadableAmount(); run the repository’s appropriate lint, compile and test commands; run focused tests for the affected code if they exist; if no suitable test exists, identify the exact test that should be added, but do not invent a passing result; check whether the current branch actually reproduces or fixes issue #109. Do not push, open a pull request, submit anything, or delete files. Do not make unrelated changes. Report commands you ran, whether lint passed or failed, whether compilation passed or failed, test results including exact numbers, errors or pre-existing failures, whether issue #109 is reproduced, fixed or still unverified, files changed, and what I still need to review before submission. Be honest about anything you could not run.” What I checked: the current branch and existing changes, the relevant source-code paths, package compilation, test compilation, the focused TradeRouteTest, PMD availability, the full test suite, the build errors, and whether issue #109 is fixed or still reproducible. CIS rows from the AI-assisted analysis: DropTarget.accepts / suggested; CargoPanel.accepts / suggested; ColonyPanel.accepts / suggested; DragListener; GoodsLabel and DropListener; Unit.canAdd / getNoAddReason; Unit.getLoadableAmount; CargoPanel.add → GoodsLabel.addCargo. The full suite produced 439 runs, 0 failures and 145 environment/resource errors; PMD could not run because its legacy dependency was missing.

## B3. CIS with ripple levels

| Component                                                                     | Dependency type              | Level | How found                                          | Action                                                              |
| ----------------------------------------------------------------------------- | ---------------------------- | ----- | -------------------------------------------------- | ------------------------------------------------------------------- |
| `DefaultTransferHandler.importGoods()`                                        | (SIS)                        | 0     | issue + code reading                               | **modify**                                                          |
| `DropTarget.accepts / suggested` (interface)                                  | call                         | 1     | javap [AI]                                         | retest                                                              |
| `CargoPanel.accepts / suggested`                                              | call                         | 1     | javap, jdeps [AI]                                  | retest                                                              |
| `ColonyPanel` warehouse panel `.accepts / suggested`                          | call                         | 1     | javap (DropTarget implementers), code reading [AI] | retest: it accepts any amount, so the new clamp must not apply here |
| `DragListener` (sets PARTIAL / SUPER_FULL / FULL from Shift, Shift+Alt, Ctrl) | data                         | 1     | git co-change, code reading                        | retest                                                              |
| `GoodsLabel`, `DropListener` (start the drag)                                 | call                         | 1     | jdeps [AI]                                         | retest                                                              |
| `Unit.canAdd / getNoAddReason`                                                | call                         | 2     | javap                                              | retest (no change)                                                  |
| `Unit.getLoadableAmount`                                                      | call                         | 2     | javap [AI]                                         | retest (no change)                                                  |
| `CargoPanel.add` → `GoodsLabel.addCargo`                                      | call                         | 2     | javap [AI]                                         | retest                                                              |
| `ColonyPanel`, `EuropePanel`, `PortPanel` (host the handler)                  | configuration                | 2     | jdeps                                              | retest                                                              |
| `client InGameController.loadCargo`                                           | call                         | 3     | javap, code reading                                | retest                                                              |
| `QuickActionMenu` (load items use `canAdd`)                                   | co-change / call             | 3     | git co-change, javap                               | retest (likely false positive)                                      |
| `server.ai.mission.TransportMission.tryCargo`                                 | call                         | 3     | javap                                              | none (likely false positive)                                        |
| `server InGameController.loadGoods`                                           | call (client→server message) | 4     | javap                                              | retest: the server re-checks capacity                               |

![Figure 4: ripple graph](figure-4-ripple-graph.png)

## B4. Check the estimate

**One path traced by hand, SIS to level 2:**
1. `importGoods` (DefaultTransferHandler.java:435) calls `target.accepts(goods)`.
2. With a ship, `target` is a `CargoPanel`, so this is `CargoPanel.accepts` (CargoPanel.java:197) → `carrier.canAdd(goods)`.
3. That goes to `Unit.getNoAddReason` (Unit.java:4412) → `getLoadableAmount(type)` (Unit.java:3657).
4. 20 ore is more than the 10 loadable, so the result is `CAPACITY_EXCEEDED`, `accepts` is false, and the drag is cancelled. This confirms the cause in B1.

**Likely false positive:** `TransportMission.tryCargo`. It calls the same `getLoadableAmount` and `getNoAddReason`, but the CR doesn't change those methods, only how the GUI uses them. The AI never drags.

**DIS, found by reading the code around the SIS after the CIS was built (not in B3):**
- `DefaultTransferHandler.importMarket` → `MarketLabel.addCargo` (MarketLabel.java:164). Dragging goods from the Europe market onto a ship never calls `accepts`, and `addCargo` already buys only `getLoadableAmount`. So the market drag already does what the CR asks, and the fixed warehouse drag must behave the same way. javap listed `MarketLabel.addCargo`, but I left it out of the CIS because it isn't on the warehouse path.
- The drop redirects in `DefaultTransferHandler.importData` (DefaultTransferHandler.java:587–618). Goods dropped on a carrier's icon in port select that carrier and go to the port panel's `CargoPanel`. Goods dropped on a label already in the cargo go to the enclosing panel. Both then call `importGoods`, so the new clamp also applies to these gestures and they need a retest. The CIS followed `importGoods` down to its callees and missed this caller.

**CIS items the tools link only weakly (already in B3, so not DIS):**
- `DragListener` decides the amount mode from keyboard modifiers at runtime, in the event at DragListener.java:136. No static call links it to the amount check in `importGoods`, only the label's `amountType` field. A clamp in the default branch must not change Shift, Shift+Alt or Ctrl behaviour.
- The warehouse `suggested()` returns free warehouse space. If the clamp were written as "always use `suggested()`", drags into the warehouse would silently drop goods. Only reading the code shows this, not the dependency tools.

## B5. Effort, risk and tool reflection

**Size:**
- Modify 1 method (`importGoods`, about 5 lines) and add 1 unit or GUI test.
- Retest the 12 components that B3 marks retest (every CIS row except the SIS and `TransportMission.tryCargo`), plus the 2 DIS items from B4, so 14 retests in all. In practice: drags into a ship and a wagon, into the warehouse, and in Europe from the warehouse and the market; drops on a carrier's icon; Shift, Shift+Alt and Ctrl drags; and the server load.

**Risk: medium.** The code change is small, but `importGoods` handles every goods drag in the game, in colonies, Europe and ports. A wrong condition changes behaviour in places the CR doesn't mention, such as the warehouse. There are no existing tests for drag and drop: only `TradeRouteTest` touches nearby code.

**Tools:**
| Tool | Strength | Limitation |
|---|---|---|
| jdeps | Fast class-level dependency evidence from the selected GUI bytecode | Class level only, too coarse. It lists every class that mentions the handler, whether or not it uses the goods path |
| javap call sites | Method level, exact, includes server and AI callers | Misses runtime links: interface dispatch to a specific DropTarget, Swing events, and client-to-server network messages |
| git co-change | Finds links no static tool sees, e.g. DragListener | Noisy. Bulk commits (copyright, imports) dominate unless filtered, and old co-changes may not apply now |

Checklist:
- [ ] Branch `assignment_MALEK`
- [ ] CR confirmed with the group (#109)
- [ ] Figures in `docs/impact-analysis/23094631/`
- [ ] PR to the fork's `master` with this description
- [ ] @suhadaudd11 added as reviewer or assignee
