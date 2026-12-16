# CR: A game should appear only once in the High Scores report, and retiring should report the real high-score result

| Student | Matric No. | Branch | Baseline commit |
|---|---|---|---|
| Khairul Anam | 23063593 | `assignment_Khairul_Anam` → `sf-auto-merge` | `77e30b703` (head of `sf-auto-merge`, Malekk06/freecol) |

Tools used: OpenJDK 21 (`jdeps`, `javap`), Doxygen 1.9.8 + Graphviz, Apache Ant 1.10 + JUnit, `grep`, `git log` / `git blame`. Raw tool output is in [`tool-output/`](./tool-output) and the graph source is [`ripple-graph.dot`](./ripple-graph.dot).

---

## A1. Describe and classify the CR

**CR (written by me, no open issue in the tracker):** When a player wins or retires from a game that already has an entry in the High Scores report (for example, after reloading a save and retiring again), FreeCol adds a second row for the same game if the new score is equal to or lower than the old one. After the change, each game appears **at most once**: its entry is replaced only when the new score is higher. In addition, the "You achieved a new high score!" message shown after retiring must reflect the real result instead of always saying yes.

**Background:** game-level de-duplication was meant to exist already. Commit `17403824f` ("Add UUID to high score file, IR#226, GHPR#72", Mike Pope, 2021) added `gameUUID` to `HighScore` and the comment `// UUID is valid, check for duplicate games` in `HighScore.checkHighScore()`. It also added `HighScoreTest`, which expects `-1` (reject) when the same game is checked twice. That test was never registered in `test/src/net/sf/freecol/common/model/AllTests.java`, so nobody noticed that it fails ([screenshot 10](#b2-dependency-analysis-with-tools)).

**Classification: Corrective** (ISO/IEC 14764). The system does not do what its own design says it should do. The developer comment, the original improvement request (IR#226) and the unit test all say that a game must not be listed twice, but the running code lists it twice. The "new high score" message after retiring is also wrong, because `FreeColClient.retire()` passes the result of `ServerAPI.retire()`, which is only "did the network request succeed", not "did the score qualify". Both are faults in existing behaviour, not new features (perfective) or environment changes (adaptive).

**Observable difference after the change:** retiring twice from the same save with the same score leaves one row in *Report → High Scores* (currently two rows), and the retire dialog says "You did not exceed the current high score." when the score did not qualify (currently it always says "You achieved a new high score!").

## A2. Position impact analysis in the maintenance process

Using the **ISO/IEC 14764** process, impact analysis takes place in the **Problem and Modification Analysis** activity (the **Analysis** phase in IEEE 1219), after the modification request has been received and classified, and before Modification Implementation.

- **Input:** the validated CR above (classified as corrective), the source code of the fork at `77e30b703`, the available documentation (Javadoc, the one-line mention of "view high scores" in `doc/FreeCol.tex` L1006, commit messages such as `17403824f`), the existing test (`HighScoreTest`), and the repository history.
- **Output and decision supported:** the impact sets (SIS/CIS), a size and risk estimate, and a recommendation. For this CR the decision is (1) whether to approve the fix as a small corrective change for the next release, and (2) whether the retire-message fix should be bundled into the same change, since it crosses the client/server boundary and raises the risk compared with a pure `HighScore` fix. My analysis (B5) recommends approving both together, with the extra regression tests listed in B3.

## A3. Define the impact sets

| Set | Definition (in my own words) | What it contains for my CR |
|---|---|---|
| **SIS** – Starting Impact Set | The parts I expect to edit directly, found before tracing any dependencies. | `HighScore.checkHighScore()`, `HighScore.tidyScores()`, server `InGameController.retire()`, `FreeColClient.retire()`, plus `HighScoreTest` and `common/model/AllTests` (see B1). |
| **CIS** – Candidate Impact Set | The SIS plus everything that dependency analysis says *might* be affected by the change, at any ripple level. | The 27 components in the B3 table, for example `HighScore.newHighScore()`, `HighScores.xml`, `GameEndedMessage`, `ReportHighScoresPanel`. |
| **AIS** – Actual Impact Set | The parts that actually had to change (or that actually behaved differently) once the CR is implemented. Only known after implementation. | Expected: the 6 SIS items plus `CHANGELOG.md`; everything else should only need retesting. |
| **FPIS** – False Positive Impact Set | Items in the CIS that turn out not to be affected (CIS minus AIS). | E.g. `FreeColServer.java` (historic co-change only) and `ServerAPI.retire()` (see B4). |
| **DIS** – Discovered Impact Set | Items that are affected but were missed in the CIS, found later during implementation or testing (AIS minus CIS). | Candidates: the reflection-based message lookup in `Message.read()`, the unused `"highScore"` attribute message, and old `HighScores.xml` entries without a UUID (see B4). |

## A4. Traceability versus dependency analysis

**Traceability analysis** follows links between artefacts at different levels: requirement → design → code → test. It answers "which code implements this requirement?" and needs documentation such as requirements specs, design models or a traceability matrix. **Dependency analysis** works inside the code: it follows call, data, inheritance and configuration dependencies between program elements to see how a change ripples from one element to the next.

I mainly rely on **dependency analysis**. FreeCol has no requirements specification, no design models and no traceability matrix. The user manual (`doc/FreeCol.tex`) only says the Game menu lets you "view high scores" (L1006), and `doc/developer.tex` does not cover high scores at all. The only traceability I could use was small: the commit message `17403824f` that names IR#226/GHPR#72, the Javadoc on `checkHighScore()`, the message keys `highscores.yes` / `highscores.no` in `data/strings/FreeColMessages.properties` L2951–2952, and `HighScoreTest`, which acts as an executable specification. I used these to find the SIS (B1). Everything after that was traced by dependency analysis on the code and bytecode.

---

## B1. Identify the SIS

| # | Element to change | File (line) | What changes | How I found it |
|---|---|---|---|---|
| 1 | `HighScore.checkHighScore(HighScore, List<HighScore>)` | `src/net/sf/freecol/common/model/HighScore.java` (L366–392) | When an entry with the same `gameUUID` exists: return its index if the new score is higher, otherwise return `-1`. Today it falls through and returns `nScores` (append). | Ran the orphaned `HighScoreTest`: it fails at L42 with `expected:<-1> but was:<1>`, which points straight at this method. Confirmed by reading L371–377. |
| 2 | `HighScore.tidyScores(List<HighScore>)` | same file (L352–357) | Collapse existing duplicate `gameUUID` rows (keep the best) and actually cap the list at `NUMBER_OF_HIGH_SCORES`. Today `scores = scores.subList(...)` only reassigns the local variable, so nothing is cut. | Keyword search for `NUMBER_OF_HIGH_SCORES`; needed so that players who already have duplicate rows in `HighScores.xml` see them cleaned up. |
| 3 | server `InGameController.retire(ServerPlayer)` | `src/net/sf/freecol/server/control/InGameController.java` (L3449–3457) | Send the real result to the client as a `HighScoresMessage` with key `highscores.yes`/`highscores.no`, instead of the `"highScore"` attribute that no client code reads. | Traced from the UI: *Game → Retire* (`RetireAction` L67) → `FreeColClient.retire()` → `RetireMessage` → this method. |
| 4 | `FreeColClient.retire()` | `src/net/sf/freecol/client/FreeColClient.java` (L998–1005) | Stop passing `askServer().retire()` (network success) into `highScore(...)`; the server reply from #3 opens the High Scores panel. | Same UI trace. `ServerAPI.retire()` Javadoc says "@return True if the server interaction succeeded", which shows the boolean is not the score result. |
| 5 | `HighScoreTest.testAddHighScore()` (+ new cases for lower score and retire) | `test/src/net/sf/freecol/common/model/HighScoreTest.java` | Keep the existing assertions, add "same game, lower score → -1" and "duplicates collapsed by tidyScores". | Found from the failing test; grep showed it is not in any suite. |
| 6 | Test suite registration | `test/src/net/sf/freecol/common/model/AllTests.java` | Add `suite.addTestSuite(HighScoreTest.class)` so `ant testall` runs it. | `grep HighScoreTest test/src` only matched the test itself. |

## B2. Dependency analysis with tools

I used five techniques: three static analysis tools (**jdeps**, **Doxygen + Graphviz**, **javap**), a **data dependency** search, and **version history**.

### Tool 1 – jdeps (static, class level)

`jdeps -filter:none -verbose:class` over the compiled `build/net` tree, then I kept only the edges that point to the SIS classes. `-filter:none` matters: by default jdeps hides dependencies inside the same package, so the first run did not show that `ServerAPI` depends on `HighScoresMessage`.

![jdeps reverse dependencies](./01-jdeps-reverse-dependencies.png)

**What it shows:** seven classes depend on `HighScore`: the server and client `InGameController`s, `HighScoresMessage`, and four GUI classes (`GUI`, `SwingGUI`, `Widgets`, `ReportHighScoresPanel`). `HighScoresMessage` is used by `ServerAPI` and the server controller, and `RetireMessage` by `ServerAPI`/`TrivialMessage`. This gave me the class-level boundary of the CIS.

### Tool 2 – Doxygen + Graphviz (static, method-level call/caller graphs)

Doxygen was run on the 18 source files that jdeps and grep pointed to, with `CALL_GRAPH`, `CALLER_GRAPH` and `REFERENCED_BY_RELATION` on (config: [`tool-output/Doxyfile`](./tool-output/Doxyfile)).

![Doxygen checkHighScore](./02-doxygen-checkHighScore-callgraphs.png)

**`checkHighScore()`** is called by `newHighScore()` and by `HighScoreTest.testAddHighScore()`, and it reads `getGameUUID()` and `getScore()`. So the only production entry point is `newHighScore()`.

![Doxygen tidyScores](./03-doxygen-tidyScores-callers.png)

**`tidyScores()`** is called by `newHighScore()`, `loadHighScores()` and `saveHighScores()`, so changing it affects every read and write of the high-score file.

![Doxygen newHighScore](./04-doxygen-newHighScore-no-callers.png)

**`newHighScore()`** shows the full call graph inside `HighScore`, but **no caller graph**, even though three callers exist (Tool 3). Doxygen did not resolve the static call `HighScore.newHighScore(...)` from the server `InGameController`. I think the two classes named `InGameController` (client and server) confuse its name-based matching.

![Doxygen client highScore](./05-doxygen-client-highScore-callers.png)

The client **`InGameController.highScore(Boolean)`** shows `gameEndedHandler()` as its caller, but misses `FreeColClient.retire()` and `ReportHighScoresAction.actionPerformed()`, which are in other classes.

### Tool 3 – javap (static, bytecode call sites)

Because Doxygen missed cross-class calls, I checked every compiled class with `javap -c -p` and searched for `invoke*` instructions that target the SIS and its direct neighbours.

![javap call sites](./06-javap-call-sites.png)

**What it shows:** exact call sites with bytecode offsets: `HighScore.newHighScore` is called from server `endTurn()` (offset 616) and `retire()` (offset 1); `loadHighScores` from `getHighScores()`; `FreeColClient.retire()` calls `ServerAPI.retire()` and then client `highScore(Boolean)`; `RetireAction` calls `FreeColClient.retire()`; `ReportHighScoresAction` calls `highScore(Boolean)`; `RetireMessage.serverHandler` calls server `retire()`; `HighScoresMessage` links the server `getHighScores()` to the client `highScoresHandler()`. This fills in the edges Doxygen missed.

### Technique 4 – Data dependency (where fields, files and keys are read and written)

![data dependency](./07-data-dependency-grep.png)

**What it shows:**
- `HighScore.gameUUID` is set from `Game.getUUID()` (L164), written to and read from XML (L559, L619–623), and compared in `checkHighScore()` (L370–375). `Game.uuid` is "persistent in savegame files" (`Game.java` L155). This explains the bug: reloading a save keeps the same UUID, so the same game can retire again.
- If a stored entry has no valid UUID, `readAttributes()` sets it to `nullUUID` (L621–623), and `checkHighScore()` skips the duplicate check for it.
- The file `HighScores.xml` (`FreeColDirectories` L74, L800) is read by `loadHighScores()` and written by `saveHighScores()`, both of which call `tidyScores()`.
- The string `"highScore"` is used for three different things: `HighScore.TAG` (XML element), `GameEndedMessage.HIGH_SCORE_TAG` (victory flag), and the attribute sent by server `retire()` (L3455). No client code reads that last one.
- Message keys `highscores.yes` / `highscores.no` (`FreeColMessages.properties` L2951–2952) are selected in client `InGameController.highScore()` L3662.

### Technique 5 – Version history (git log / git blame)

![git co-change](./08-git-cochange.png)

I listed every commit that touched `HighScore.java` (85 in total) and, to remove noise, kept only commits that touched 15 files or fewer (33 commits). Files that changed together most often: `FreeColServer.java` (10), `ReportHighScoresPanel.java` (10, under its old path), `Canvas.java` (7), `FreeColClient.java` (6), `InGameInputHandler.java` (5), client `InGameController.java` (4), `ReportHighScoresAction.java` (4), `ServerAPI.java` (3). The two commits that shaped the code I am changing are shown at the bottom: `17403824f` changed `Game.java`, `HighScore.java` and `HighScoreTest.java` together, and `c6177db77` ("Highscores can now be added and displayed", 2023) changed `HighScore.java` **and `FreeColClient.java`** together. This supports putting `FreeColClient.retire()` in the SIS.

![git blame](./09-git-blame-checkHighScore.png)

`git blame` on `checkHighScore()` shows the duplicate-game loop (L371–377) has not changed since `17403824f` (2021), and the rest of the method was rewritten in `c6177db77` (2023) without anyone noticing that a duplicate game with a lower or equal score now reaches `return nScores`.

### Evidence that the bug exists – running the orphaned test

![HighScoreTest failing](./10-HighScoreTest-failing.png)

`ant test -Dtest=common.model.HighScoreTest` fails at `HighScoreTest.java:42`: `checkHighScore()` returns `1` (append a second row) instead of `-1` for the same game and the same score.

## B3. Build the CIS with ripple levels

Ripple level 0 = SIS. Level 1 = depends directly on a SIS item, level 2 = depends on a level-1 item, and so on.

| # | Component | Dependency type | Ripple level | How found | Action |
|---|---|---|---|---|---|
| 1 | `HighScore.checkHighScore()` – `common/model/HighScore.java` | – (SIS) | 0 | Failing test, reading the issue | **Modify** |
| 2 | `HighScore.tidyScores()` – `common/model/HighScore.java` | – (SIS) | 0 | Keyword search | **Modify** |
| 3 | server `InGameController.retire()` – `server/control/InGameController.java` | – (SIS) | 0 | UI trace | **Modify** |
| 4 | `FreeColClient.retire()` – `client/FreeColClient.java` | – (SIS) | 0 | UI trace, co-change `c6177db77` | **Modify** |
| 5 | `HighScoreTest` – `test/.../common/model/HighScoreTest.java` | call (test → #1) | 0 | Doxygen caller graph | **Modify** |
| 6 | `common/model/AllTests.java` | configuration (test suite) | 0 | grep | **Modify** |
| 7 | `HighScore.newHighScore()` | call (→ #1, #2) | 1 | Doxygen, javap | Retest only |
| 8 | `HighScore.loadHighScores()` | call (→ #2) | 1 | Doxygen | Retest only |
| 9 | `HighScore.saveHighScores()` | call (→ #2) | 1 | Doxygen | Retest only |
| 10 | `HighScores.xml` user file (`FreeColDirectories.getHighScoreFile()`) | data (written via #2) | 1 | data-dependency grep | Retest only |
| 11 | `HighScore.gameUUID` ← `Game.uuid` (savegame) | data (read by #1) | 1 | data-dependency grep | Retest only |
| 12 | `RetireMessage.serverHandler()` | call (→ #3) | 1 | javap | Retest only |
| 13 | `HighScoresMessage` (new reply from #3) | data / call | 1 | jdeps, javap | Retest only |
| 14 | `RetireAction.actionPerformed()` | call (→ #4) | 1 | javap | Retest only |
| 15 | client `InGameController.highScore(Boolean)` | call (#4 stops calling it) | 1 | javap, Doxygen | Retest only |
| 16 | `CHANGELOG.md` | co-change (with `c6177db77`) | 1 | git log | Modify (one line) |
| 17 | server `InGameController.endTurn()` (victory, L2142–2144) | call (→ #7) | 2 | javap | Retest only |
| 18 | server `InGameController.getHighScores()` | call (→ #8) | 2 | javap | Retest only |
| 19 | `GameEndedMessage` (`highScore` flag) → client `gameEndedHandler()` | data (boolean from #7) | 2 | grep, Doxygen | Retest only |
| 20 | client `InGameController.highScoresHandler()` | call (→ #13) | 2 | javap | Retest only |
| 21 | `ReportHighScoresAction.actionPerformed()` | call (→ #15) | 2 | javap | Retest only |
| 22 | `FreeColMessages.properties` keys `highscores.yes/no` | configuration (key chosen by #15/#3) | 2 | grep | Retest only |
| 23 | `ServerAPI.retire()` / `TrivialMessage.retireMessage` | call (#4 → it) | 2 | jdeps, javap | Retest only |
| 24 | `FreeColServer.java` | co-change (10 commits) | 2 | git log | Retest only |
| 25 | `EndTurnMessage.serverHandler()` | call (→ #17) | 3 | grep, `EndTurnMessage.java` L71–74 | Retest only |
| 26 | `GUI` / `SwingGUI` / `Widgets.showHighScoresPanel()` | call (→ #20), jdeps type use | 3 | jdeps, grep | Retest only |
| 27 | `ReportHighScoresPanel` (the High Scores table) | call (→ #26) | 3 | jdeps | Retest only |

**Ripple-effect graph** (call edges in grey, data edges in purple, configuration in green, co-change in orange):

![Ripple effect graph](./11-ripple-effect-graph.png)

## B4. Check your estimate

### Manual trace: SIS → level 2 (`checkHighScore()` → `newHighScore()` → server `endTurn()` → what the player sees)

1. **Level 0** – `HighScore.checkHighScore()` (`HighScore.java` L366). For the same `gameUUID` with an equal or lower score it currently reaches `return nScores;` (L391). After the fix it returns `-1`.
2. **Level 1** – `HighScore.newHighScore(Player)` (L401–413) calls it at L404: `int idx = checkHighScore(hs, scores); if (idx < 0) return false;`. So with the fix, `newHighScore()` now returns **false** and does not save, where before it appended a row and returned **true**.
3. **Level 2** – server `InGameController.endTurn()` (L2142–2144): `boolean highScore = !winner.isAI() && HighScore.newHighScore(winner); cs.add(See.all(), new GameEndedMessage(winner, highScore));`. The changed boolean travels in `GameEndedMessage` (`HIGH_SCORE_TAG`, L51).
4. **Visible effect (level 3)** – on the client, `GameEndedMessage.clientHandler()` (L99) calls `gameEndedHandler(highScore)`, which calls `highScore("true".equalsIgnoreCase(score))` (client `InGameController` L3619), which picks `highscores.no` instead of `highscores.yes` (L3662).

So the change is visible on the **victory** path too, not only on retire. A player who wins a game, reloads the save and wins again with the same score will now see "You did not exceed the current high score." This confirms that `endTurn()` and `GameEndedMessage` belong in the CIS as retest items, and that the victory path needs its own test.

### Likely false positives

- **`FreeColServer.java` (#24)** – it co-changed with `HighScore.java` in 10 commits, but those are old commits from when high-score handling lived in the server class. jdeps shows no dependency from `FreeColServer` to `HighScore` today, and grep for `HighScore` in that file finds nothing. It is in the CIS only because of history.
- **`ServerAPI.retire()` (#23)** – it is on the call path, but my design does not change it, and its behaviour (send `retire`, return network success) stays the same.
- **`GUI` / `SwingGUI` / `Widgets` (#26)** – jdeps lists them as depending on `HighScore`, but they only pass `List<HighScore>` through to the panel. The list they receive will be shorter, but their code does not care.

### Possible DIS (things the CIS could have missed)

- **Reflection in message dispatch.** `Message.read()` (`common/networking/Message.java` L629–654) builds the message class from the XML tag name: `"net.sf.freecol.common.networking." + capitalize(tag) + "Message"`, using `Introspector`. So the link from the client's `retire` message to `RetireMessage.serverHandler()`, and from the new `highScores` reply to `HighScoresMessage.clientHandler()`, is only made at runtime. No static call graph tool shows it. If I name the reply wrongly, nothing fails at compile time.
- **String-keyed attribute message.** Server `retire()` currently sends `cs.addAttribute(See.only(serverPlayer), "highScore", ...)` (L3454–3455), which becomes a generic `AttributeMessage` with tag `"attribute"` (`ChangeSet.java` L421). No tool can tell whether anything on the client reads that key. I believe nothing does, but if some code does, removing it would be a DIS.
- **Existing user data.** `HighScores.xml` files from older FreeCol versions may contain entries without `gameUUID`; these are loaded as `nullUUID` (`HighScore.java` L621–623). The new `tidyScores()` must not merge all of these into one row, because they all share the same `nullUUID`.
- **Lambdas.** `gameEndedHandler()` calls `highScore()` inside `invokeLater(() -> ...)`. In bytecode this sits in a synthetic `lambda$...` method, so my javap search did not list it; I only found it through Doxygen and by reading the code.

## B5. Effort, risk and tool reflection

**Size of the change**
- **Modify:** 4 production methods in 3 files (`HighScore.java` ×2 methods, server `InGameController.java`, `FreeColClient.java`), 2 test files (`HighScoreTest.java`, `AllTests.java`) and 1 line in `CHANGELOG.md`, about 7 items. Roughly 40–60 changed lines of code plus tests.
- **Retest only:** 20 items (CIS #7–#15, #17–#27, excluding #16), across 3 layers (common model, server, client/GUI) and 2 message types.

**Risk: Medium.** The logic change in `checkHighScore()` is small and easy to unit test, so on its own it would be low risk. Three things raise it to medium:
1. It changes the **client/server protocol** for retiring (a new reply message), and that link is resolved by reflection, so mistakes only appear at runtime.
2. `tidyScores()` **rewrites a persistent user file** (`HighScores.xml`); a bug there could delete a player's existing high scores, and old entries with `nullUUID` need special handling.
3. Test coverage on the client side is very low. In my Tutorial 5 measurement (JaCoCo, same fork), client `InGameController` had 1.5% line coverage and `client.gui.*` 1.5%, so the retire and victory dialogs must be tested by hand (retire twice from the same save; win twice from the same save; open *Report → High Scores*; load an old `HighScores.xml` without UUIDs).

**Tool reflection**

| Tool | Strength | Limitation |
|---|---|---|
| **jdeps** | Works on the compiled bytecode of all classes in seconds, so the class-level list of dependents is complete, including ones I would not have guessed (`Widgets`, `SwingGUI`). | Class level only, so it cannot say which method is affected. By default it hides same-package dependencies (needed `-filter:none`). It cannot see reflection or string keys. |
| **Doxygen + Graphviz** | Gives clear, labelled method-level call and caller graphs that are easy to read and include in a report. | Its parsing is name-based. It missed every cross-class static call into `newHighScore()` and the callers of client `highScore()`, probably because two classes are both called `InGameController`. |
| **javap** | Exact: shows every real call site with its bytecode offset, so it found the edges Doxygen missed. | Needs a successful build, output is raw text, lambdas appear as synthetic methods, and it shows only one step at a time (I had to build the levels by hand). |
| **Data-dependency grep** | Finds links that no call graph shows: the `HighScores.xml` file, the `gameUUID` read/write points, message keys and the string `"highScore"`. | It is purely text matching. The same string `"highScore"` has three unrelated meanings, so every hit had to be checked by hand. |
| **git log / git blame** | Shows hidden coupling (`c6177db77` changed `HighScore.java` and `FreeColClient.java` together) and the history of the bug (the test from `17403824f` was never added to a suite). | Noisy: copyright-year commits touch hundreds of files and had to be filtered out; renamed files split the counts; and history reflects old architecture, which produced the `FreeColServer` false positive. |
