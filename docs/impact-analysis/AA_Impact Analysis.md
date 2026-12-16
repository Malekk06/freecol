# Impact Analysis for Critical Issue #4: Weak and Decaying Test Safety Net

## Section 1: Impact Analysis in the Maintenance Process

### Section 1.1: Describe and Classify the Change Request
* **Change Request (CR):** Strengthen FreeCol’s automated test safety net on the `sf-auto-merge` branch (Critical Issue #4) by gating pull requests in GitHub Actions (`.github/workflows/build.yml`), replacing manual `AllTests.suite()` registration in `build.xml` with `<batchtest>` auto-discovery, repairing orphaned/failing tests, integrating JaCoCo coverage, and adding headless unit/regression tests for `InGameController`, `TradeItem`, `Map`, `Utility`, and `FreeColClient`.
* **ISO/IEC 14764 Classification:** **Preventive** (with a secondary corrective aspect for fixing broken orphaned tests).
* **Justification:** Preventive maintenance modifies a software product after delivery to detect and correct latent faults before they become operational failures. Currently, 98.5% of `InGameController` and the client GUI is untested (30.4% overall coverage), CI ignores pull requests, and `AllTests.suite()` silently skips failing tests. Automating test discovery, PR gating, coverage tracking, and regression tests proactively prevents regressions and exposes latent defects (such as wrong-subtype casting in `GoldTradeItem.copyIn` / `GoodsTradeItem.copyIn`) before future refactoring of Issues #2 and #3.

### Section 1.2: Position Impact Analysis in the Maintenance Process
* **Maintenance Phase:** **Problem and Modification Analysis**
* **Inputs Received:**
  * The CR specification (Critical Issue #4 audit table and 8-member task delegation plan).
  * The current repository baseline (`sf-auto-merge` branch), including `.github/workflows/build.yml`, `build.xml`, `test/src/net/sf/freecol/AllTests.java`, and the 71 `*Test.java` files under `test/src/`.
* **Decisions Supported:**
  * **Prioritizing Issue #4 before Issues #2 & #3:** Confirms that refactoring large, tightly coupled classes (`InGameController`, etc.) cannot be safely verified while 98.5% of them are untested, supporting the decision to fix the test safety net first so future refactoring has reliable regression protection.
  * **Temporary `<exclude>` vs. repair scope:** Identifies that switching `build.xml` to `<batchtest>` exposes `HighScoreTest`, `HighSeasTest`, `PathfindingTest`, and `SoundTest`, supporting the decision to temporarily exclude them in Phase 1 so `sf-auto-merge` stays green while Members 3 & 4 repair them in Phase 2.
  * **CI PR gating and release boundaries:** Supports gating every pull request with `ant testall` in `.github/workflows/build.yml` while restricting `nightly-release` and `action-automatic-releases` to `push` on `sf-auto-merge` so unmerged PRs cannot trigger releases.
  * **Targeted coverage and regression testing:** Identifies the highest-leverage untested production targets (`InGameController`, `GoldTradeItem`/`GoodsTradeItem` `copyIn`, `Map`, `FreeColClient`, `SwingGUI`, `Utility`) and supports integrating JaCoCo (`test-coverage`) to measure before/after coverage gains.
  * **4-phase execution order:** Establishes that CI gating (M1) and `<batchtest>` (M2) must merge before test repairs/JaCoCo (M3–M5), which must merge before new coverage PRs (M6–M8) and final end-to-end QA.

### Section 1.3: Define the Impact Sets
* **Starting Impact Set (SIS):** The initial set of components explicitly targeted for direct modification by the CR.
  * *For this CR:* `.github/workflows/build.yml`, `build.xml` (`testall`, `testci`, `test-coverage`), `AllTests.java`, `HighScoreTest.java`, `HighSeasTest.java`, `PathfindingTest.java`, `SoundTest.java`, and new/expanded test files (`InGameControllerTest.java`, `TradeItemTest.java`, `MapTest.java`, `UtilityTest.java`, `FreeColClientStateTest.java`).
* **Candidate Impact Set (CIS):** The SIS plus all components predicted by dependency analysis to be potentially affected (requiring modification or retesting).
  * *For this CR:* The SIS plus `build-manual.yml`, `build.xml` (`prepare-commit`, `nightly-release`, `cobertura`), the 17 `AllTests.java` sub-suites, `FreeColTestCase.java`, `GoldTradeItem.java`, `GoodsTradeItem.java`, `HighScore.java`, `HighSeas.java`, `InGameController.java`, `Map.java`, `FreeColClient.java`, `SwingGUI.java`, and `Utility.java`.
* **Actual Impact Set (AIS):** The set of components actually modified or retested when the CR is implemented and merged.
  * *For this CR:* The exact files committed and verified across Phases 1–4 (CI workflow, Ant build targets, repaired/new test classes, and `GoldTradeItem.java` / `GoodsTradeItem.java` if their `copyIn` defect is fixed).
* **False Positive Impact Set (FPIS):** Components included in the CIS that turn out not to need changes or are unaffected (`CIS \ AIS`).
  * *For this CR:* `.github/workflows/build-manual.yml` (references `ant testall` but is only triggered manually for releases) and `HighScore.java` / `HighSeas.java` if test failures are purely test-setup issues.
* **Discovered Impact Set (DIS):** Components not in the initial CIS that are unexpectedly found to be affected during implementation or testing (`AIS \ CIS`).
  * *For this CR:* Any additional unregistered `*Test.java` or abstract/helper `*Test.java` files under `test/src/` caught by `<batchtest>`, or stale documentation in `test/TEST-HOWTO` referencing manual `AllTests.suite()`.

### Section 1.4: Traceability vs. Dependency Analysis
* **Difference:** **Traceability analysis** maps relationships across different software lifecycle artifacts (e.g., requirements/issue tickets ↔ design documents ↔ source code ↔ test cases) using traceability matrices or documentation. **Dependency analysis** inspects syntactic, semantic, call, data, and configuration relationships directly within the code and build scripts.
* **Primary Approach for This CR:** **Dependency analysis** (`jdeps` and `git grep`).
* **Reason:** FreeCol is a legacy open-source codebase without formal requirements-to-test traceability matrices. Its existing documentation (`doc/developer.tex`, `README.md`, and `test/TEST-HOWTO`) only describes high-level build/test commands (`ant testall`, `AllTests`), and the 17 manual `AllTests.java` suites have drifted out of sync with the 71 `*Test.java` files on disk.

---

## Section 2: Performing the Impact Analysis

### Section 2.1: Identify the SIS

| File / Target | Planned Change (Member) | How Found |
| :--- | :--- | :--- |
| `.github/workflows/build.yml` | Add `pull_request` trigger, guard `nightly-release`, upload `build/report/` & `build/coverage/` artifacts (M1, M5) | Critical Issue #4 table (`build.yml L3–6`) & Task Delegation |
| `build.xml` (`L764–811`) | Replace `<test name="net.sf.freecol.AllTests"/>` with `<batchtest>` in `testall` & `testci`, raise `testci` `maxmemory` from `128M` to `256M`, add temporary `<exclude>`s, add `test-coverage` JaCoCo target (M2, M3, M4, M5) | Critical Issue #4 table (`build.xml L772–776`) & reading `build.xml` |
| `test/src/net/sf/freecol/AllTests.java` | Retire/document manual suite registration once `<batchtest>` is active (M2) | Critical Issue #4 table & `build.xml:770` |
| `test/src/net/sf/freecol/common/model/HighScoreTest.java`, `HighSeasTest.java` | Fix failing assertions/setup and add meaningful assertions (M3) | Critical Issue #4 table & `common/model/AllTests.java` audit |
| `test/src/net/sf/freecol/common/model/PathfindingTest.java`, `test/src/net/sf/freecol/common/sound/SoundTest.java` | Fix stale expectations/headless compatibility or cleanly exclude audio hardware tests (M4) | Critical Issue #4 table & `common/AllTests.java:35` |
| `test/src/net/sf/freecol/client/control/InGameControllerTest.java` *(new)* | Add headless unit tests for `InGameController` (M6) | Task Delegation (Member 6) |
| `test/src/net/sf/freecol/common/model/TradeItemTest.java` *(new)* & `MapTest.java` | Add regression tests for `GoldTradeItem`, `GoodsTradeItem`, and `Map` scaling/tiles (M7) | Task Delegation (Member 7) |
| `test/src/net/sf/freecol/client/gui/UtilityTest.java` *(new)* & `test/src/net/sf/freecol/client/FreeColClientStateTest.java` *(new)* | Add headless tests for client/GUI non-rendering helpers (M8) | Task Delegation (Member 8) |

---

### Section 2.2: Dependency Analysis with Tools

#### Tool 1: Static Bytecode Dependency Analysis (`jdeps`)
Commands run on compiled classes in `build/`:
```powershell
jdeps -verbose:class -cp "build;jars/*;test/lib/junit.jar" build/net/sf/freecol/AllTests.class build/net/sf/freecol/common/model/HighScoreTest.class build/net/sf/freecol/common/model/HighSeasTest.class build/net/sf/freecol/common/model/PathfindingTest.class
jdeps -summary -cp "build;jars/*" build/net/sf/freecol/client/control/InGameController.class build/net/sf/freecol/common/model/GoldTradeItem.class build/net/sf/freecol/common/model/GoodsTradeItem.class build/net/sf/freecol/common/model/HighScore.class build/net/sf/freecol/common/model/HighSeas.class
```
![jdeps-tests](images/jdeps-tests.jpg)

![jdeps-pathfinding](images/jdeps-pathfinding.jpg)

![jdeps-summary](images/jdeps-summary.png)

**Observed Output & What It Shows:**
* `AllTests.class` statically depends only on `junit.framework.Test`/`TestSuite` and the 5 top-level package `AllTests` suites (`client.control`, `client.gui`, `common`, `server`, `server.generator`).
* `HighScoreTest.class`, `HighSeasTest.class`, and `PathfindingTest.class` all inherit from `net.sf.freecol.util.test.FreeColTestCase` and depend on `ServerPlayer` / `ServerUnit` / `GoalDecider` / `FreeColTestUtils`.
* `InGameController.class` depends on `GoldTradeItem`, `HighScore`, `java.desktop`, and `java.logging`—confirming why headless mocking/stubbing is required for GUI/desktop calls in Member 6’s tests.

#### Tool 2: Configuration & Cross-Reference Search (`git grep`)
Commands run:
```powershell
git grep -n "testall\|testci\|AllTests\|nightly-release\|HighScoreTest\|HighSeasTest\|PathfindingTest" build.xml .github/ test/
git grep -n "copyIn" src/net/sf/freecol/common/model/GoldTradeItem.java src/net/sf/freecol/common/model/GoodsTradeItem.java
```
![git-grep-tests](images/git-grep-tests.jpg)

![git-grep-alltests](images/git-grep-alltests.jpg)

![git-grep-copyin](images/git-grep-copyin.png)

**Observed Output & What It Shows:**
* `testall` is referenced by `.github/workflows/build.yml:29`, `.github/workflows/build-manual.yml:33`, `build.xml:1031` (`prepare-commit`), and `test/TEST-HOWTO`.
* `AllTests` is referenced by `build.xml` targets `testall` (L770), `testci` (L805), and `cobertura` (L1071), plus 17 `AllTests.java` files under `test/src/`.
* `HighScoreTest`, `HighSeasTest`, and `PathfindingTest` appear **only** in their own files and nowhere in any `AllTests.java`—proving they are completely orphaned.
* `GoldTradeItem.java:128` and `GoodsTradeItem.java:182` both contain `ColonyTradeItem o = copyInCast(other, ColonyTradeItem.class);`, confirming a real latent bug in production code that Member 7’s regression test will expose.

---

### Section 2.3: Build the CIS with Ripple Levels

| Component | Dependency Type | Ripple Level | How Found | Action |
| :--- | :--- | :---: | :--- | :--- |
| `.github/workflows/build.yml` | Configuration | 0 (SIS) | CR / Task Delegation | Modify |
| `build.xml` (`testall`, `testci`, `test-coverage`) | Configuration | 0 (SIS) | CR / `git grep` | Modify |
| `test/src/net/sf/freecol/AllTests.java` | Call | 0 (SIS) | CR / `jdeps` | Modify |
| `HighScoreTest.java`, `HighSeasTest.java`, `PathfindingTest.java`, `SoundTest.java` | Inheritance / Call | 0 (SIS) | CR / `git grep` | Modify |
| New/Updated Tests (`InGameControllerTest`, `TradeItemTest`, `MapTest`, `UtilityTest`, `FreeColClientStateTest`) | Call | 0 (SIS) | Task Delegation | Modify |
| `build.xml` (`prepare-commit`, `nightly-release`) | Configuration | 1 | `git grep` | Retest only |
| `.github/workflows/build-manual.yml` | Configuration | 1 | `git grep` | Retest only |
| `test/src/net/sf/freecol/**/AllTests.java` (17 sub-suites) | Call | 1 | `jdeps` / `git grep` | Retest only |
| `test/lib/jacocoant.jar` *(new)* | Configuration | 1 | Task Delegation (M5) | Modify |
| `test/src/net/sf/freecol/util/test/FreeColTestCase.java` | Inheritance | 1 | `jdeps` | Retest only |
| `src/net/sf/freecol/common/model/GoldTradeItem.java` & `GoodsTradeItem.java` | Call / Data | 1 | `git grep` (`copyInCast`) | Modify *(if bug fix confirmed)* |
| `src/net/sf/freecol/client/control/InGameController.java` | Call | 1 | `jdeps` / Task Delegation | Retest only *(minimal helper if needed)* |
| `src/net/sf/freecol/common/model/HighScore.java`, `HighSeas.java`, `Map.java` | Call | 1 | `jdeps` / Task Delegation | Retest only |
| `src/net/sf/freecol/client/FreeColClient.java`, `SwingGUI.java`, `Utility.java` | Call | 1 | Task Delegation (M8) | Retest only |
| `test/src/net/sf/freecol/client/control/MoveTest.java` | Call | 2 | `git grep` (`InGameController`) | Retest only |
| `src/net/sf/freecol/common/model/ColonyTradeItem.java` | Inheritance / Data | 2 | `git grep` (`copyInCast` target) | Retest only |
| `test/TEST-HOWTO` | Documentation | 2 | `git grep` | Retest only *(optional doc update)* |

#### Ripple Effect Graph
```mermaid
flowchart LR
  SIS_CI[".github/workflows/build.yml (SIS)"] --> L1_Manual["build-manual.yml (L1)"]
  SIS_CI --> L1_Nightly["build.xml: nightly-release (L1)"]
  SIS_Build["build.xml: testall / testci / test-coverage (SIS)"] --> L1_Prep["build.xml: prepare-commit (L1)"]
  SIS_Build --> L1_Jacoco["test/lib/jacocoant.jar (L1)"]
  SIS_Build --> L1_AllTests["AllTests.java & 17 sub-suites (L1)"]

  SIS_Orphan["HighScoreTest / HighSeasTest / PathfindingTest / SoundTest (SIS)"] --> L1_FTC["FreeColTestCase.java (L1)"]
  SIS_Orphan --> L1_Model["HighScore.java / HighSeas.java (L1)"]

  SIS_NewTests["InGameControllerTest / TradeItemTest / MapTest / UtilityTest (SIS)"] --> L1_IGC["InGameController.java (L1)"]
  SIS_NewTests --> L1_Trade["GoldTradeItem.java / GoodsTradeItem.java (L1)"]
  SIS_NewTests --> L1_Client["FreeColClient / SwingGUI / Utility / Map (L1)"]

  L1_IGC --> L2_Move["MoveTest.java (L2)"]
  L1_Trade --> L2_ColonyTrade["ColonyTradeItem.java (L2)"]
  L1_AllTests --> L2_HowTo["test/TEST-HOWTO (L2)"]
```

---

### Section 2.4: Check Your Estimate

* **Manual Code Trace (SIS → Level 1 → Level 2):**
  1. **SIS:** `build.xml:769-770` invokes `<test name="net.sf.freecol.AllTests" fork="yes"/>` inside the `testall` target.
  2. **Level 1:** `test/src/net/sf/freecol/AllTests.java:39` calls `suite.addTest(net.sf.freecol.common.AllTests.suite());`.
  3. **Level 2:** `test/src/net/sf/freecol/common/AllTests.java:35` has `// suite.addTest(net.sf.freecol.common.sound.AllTests.suite());` commented out—explaining why `SoundTest.java` is skipped by `AllTests` today and why switching `build.xml` to `<batchtest>` will suddenly discover and execute `SoundTest.java`.
* **Likely False Positive (FPIS):**
  * `.github/workflows/build-manual.yml` (`L33` runs `ant -noinput -buildfile build.xml testall`) was flagged by `git grep`, but it is triggered only manually via `workflow_dispatch` for release packaging and is unaffected by adding `pull_request` triggers to `build.yml`.
* **Possible Missing Item (DIS):**
  * Any non-test helper or abstract class under `test/src/` whose name happens to match `**/*Test.java` when `<batchtest>` is enabled, causing JUnit to fail trying to instantiate it unless explicitly `<exclude>`d.
  * `test/TEST-HOWTO` still instructs contributors to run `net.sf.freecol.AllTests` manually.

---

### Section 2.5: Effort, Risk and Tool Reflection

* **Estimated Size of Change:**
  * **To Modify:** ~15 components (`build.yml`, `build.xml`, `AllTests.java`, `test/lib/jacocoant.jar`, 4 repaired test files, 5 new/updated test files, and `GoldTradeItem.java` / `GoodsTradeItem.java` if `copyInCast` is fixed).
  * **To Retest Only:** ~26+ components (17 `AllTests` suites, `build-manual.yml`, `prepare-commit`/`nightly-release`, `FreeColTestCase`, `MoveTest`, `ColonyTradeItem`, and the production classes under test).
* **Risk Rating:** **Low to Medium.**
  * *Reason:* CI gating, `<batchtest>`, JaCoCo reporting, and new unit tests do not alter core runtime game logic (Low risk). However, enabling `<batchtest>` across all 71 `*Test.java` files can uncover hidden headless/audio failures, and 8 team members editing `build.xml` and `build.yml` in parallel creates merge-conflict risk if Phases 1–4 are not followed in order (raising overall risk to Low to Medium).
* **Tool Reflection:**
  * **`jdeps`:** *Strength:* Accurately reveals exact bytecode-level class and JDK module dependencies (e.g., `InGameController` → `java.desktop`, `GoldTradeItem`). *Limitation:* Only analyzes compiled `.class` files, so it misses Ant XML configuration (`build.xml`), GitHub Actions YAML (`build.yml`), and reflection/dynamic classloading.
  * **`git grep`:** *Strength:* Fast, whole-repository text search across Java, XML, YAML, and documentation—ideal for finding build targets and latent bugs like `copyInCast`. *Limitation:* Textual matching produces false positives (e.g., `build-manual.yml` or comments) and cannot distinguish call sites from dead code.
