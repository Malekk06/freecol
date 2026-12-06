# Preserved user prompts for AI disclosure

The Phase 0 prompt is transcribed from the conversation. The remaining prompts are verbatim text recovered from the seven supplied attachments. Phase 0 command results are preserved in the external Phase 0 command log.

## Phase 0

# PHASE 0 — WIF3005 IMPACT ANALYSIS: REPOSITORY PREPARATION

## Role

Act as a senior software maintenance engineer, Java repository analyst and academic assignment execution agent.

## Assignment context

Course: WIF3005 Software Maintenance and Evolution.

Assignment: Individual Impact Analysis (10%).

Repository:\
[https://github.com/Malekk06/freecol](https://github.com/Malekk06/freecol)

Selected Change Request:\
**Configurable Early Famine Warning Threshold for Colonies**

The proposed change replaces the existing fixed three-turn famine warning threshold with a configurable game option between 1 and 10 turns, retaining three turns as the default.

This is an impact analysis assignment, NOT an implementation assignment.

## Strict constraints

- Do not modify production source code.
- Do not implement the proposed change request.
- Do not modify existing tests.
- Do not fabricate evidence, screenshots or tool results.
- Do not merge, push or create a pull request without explicit authorization.
- Preserve all existing local work.
- Record all commands executed and their actual results.
- Do not proceed beyond Phase 0.

## Tasks

### 1. Locate the repository

- Search for an existing local FreeCol repository.
- Verify its Git remote.
- Ensure it corresponds to Malekk06/freecol.
- If unavailable, clone the repository into a suitable local directory.
- Avoid overwriting any existing repository.

### 2. Verify repository status

Inspect and report:

- Repository absolute path.
- Remote URLs.
- Current branch.
- Default remote branch.
- Latest commit hash and message.
- Available local and remote branches.
- Working tree status.
- Existing assignment branches.
- Existing assignment pull requests, if accessible.

The expected default branch is `sf-auto-merge`, but verify this independently.

### 3. Verify development environment

Inspect the availability and versions of:

- Git
- Java JDK
- Javac
- Apache Ant
- Python
- jdeps
- javap
- Graphviz
- IntelliJ IDEA or VS Code
- GitHub CLI

Identify missing tools and potential blockers. Do not perform unnecessary installations.

### 4. Inspect repository structure

Identify:

- Java source directories.
- Test directories.
- Build configuration.
- Compiled class directories.
- Game specification XML files.
- Localization resources.
- Documentation directories.

Read the README and relevant build configuration.

### 5. Preliminary CR verification

Locate the definition and references of:

- FAMINE_TURNS
- getStarvationTurns()
- getProductionWarnings()
- ServerColony.csNewTurn()
- ReportCompactColonyPanel.ColonySummary
- Specification.fixGameOptions()

Verify that the proposed configurable famine warning threshold is not already implemented.

Record exact file paths and line numbers. Treat previous AI findings as hypotheses until independently verified.

### 6. Branch preparation

Determine the correct base branch for the assignment.

The required branch naming convention is:

`assignment_<student_name>`

Do not guess the student's name or matric number. Report any missing identity information before creating the branch.

### 7. Final Phase 0 report

Provide a structured report containing:

- Executive summary
- Repository status
- Environment verification table
- Repository structure
- Preliminary CR findings
- Recommended static analysis tools
- Available Git history analysis techniques
- Commands executed and actual results
- Blockers and limitations
- Phase 0 completion status
- Readiness for Phase 1

Stop after completing Phase 0. Await further instructions.

## Phase 1

# PHASE 1 — CHANGE REQUEST VALIDATION AND SCOPE DEFINITION

## Role

Continue acting as the senior software maintenance engineer, Java repository analyst and academic assignment execution agent for the WIF3005 Individual Impact Analysis assignment.

Use the completed Phase 0 report and command logs as your starting context.

## Project context

Repository: https://github.com/Malekk06/freecol

Local repository: `D:\Tutorial 3 SME\freecol`

Default branch: `sf-auto-merge`

Selected CR: **Configurable Early Famine Warning Threshold for Colonies**

Maintenance classification: Proposed perfective maintenance.

## Primary objective

Establish a precise, technically justified, repository-backed change request with a controlled scope suitable for the 10-mark impact analysis assignment.

This assignment requires analysis before implementation. Do not implement the proposed feature.

## Non-negotiable constraints

- Do not modify production code or existing tests.
- Do not fabricate findings, screenshots, commands or results.
- Do not silently expand the selected CR.
- Independently verify all previous AI-generated findings.
- Distinguish confirmed evidence, assumptions, proposed design decisions and unresolved questions.
- Preserve existing local work.
- Do not push, merge or create a pull request.
- Preserve this prompt for the final AI usage disclosure.
- Stop at the end of Phase 1.

## Task 1 — Resolve repository baseline

Inspect the current local repository status again.

Attempt to synchronize the remote default branch using an appropriate non-destructive Git fetch command.

If network restrictions prevent fetching, request appropriate execution permission or clearly document the blocker.

Do not use destructive reset commands.

Verify:

- Local HEAD.
- Remote HEAD.
- Working tree cleanliness.
- Whether the remote baseline commit is locally available.
- Whether any relevant Java, XML or localization files have changed since Phase 0.

If the student name and matric number are not yet explicitly supplied, leave branch creation pending. Do not guess the student's identity.

Continue read-only analysis even if branch preparation remains blocked.

## Task 2 — Validate the proposed CR

Independently verify the existing famine warning behaviour.

Inspect:

- `Colony.FAMINE_TURNS`
- `Colony.getStarvationTurns()`
- `Colony.getProductionWarnings()`
- `ServerColony.csNewTurn()`
- `ReportCompactColonyPanel.ColonySummary`
- `ReportTradePanel`

For each component, identify:

- Exact repository-relative file path.
- Class name.
- Method or field name.
- Relevant line numbers.
- Relevant code excerpt.
- Existing behaviour.
- Relationship to the selected CR.

Search the complete repository for other famine warning thresholds, related configuration values, message identifiers and indirect references.

Confirm that the proposed configurable option does not already exist.

## Task 3 — Investigate existing game option architecture

Investigate how FreeCol currently implements configurable integer game options.

Inspect relevant components, including:

- `GameOptions.java`
- `Specification.java`
- `IntegerOption.java`
- `OptionGroup.java`
- `GameOptionsDialog.java`
- `OptionGroupUI.java`
- Relevant option UI classes.
- Classic, FreeCol and Testing ruleset specifications.
- Default localization message bundles.

Select at least two existing integer game options as architectural examples.

For each example, trace:

1. Option identifier declaration.
2. XML definition.
3. Default value.
4. Minimum and maximum constraints.
5. UI presentation.
6. Runtime value retrieval.
7. Serialization or persistence, where applicable.
8. Backward compatibility handling.

Determine whether the famine warning threshold should be implemented as a game-wide configuration option using the existing architecture.

Assess whether existing UI components can automatically display the new option without requiring Java UI modifications.

Do not assume that every inspected component requires modification.

## Task 4 — Finalize functional requirements

Evaluate and refine the following proposed requirements:

FR1: Introduce a configurable famine warning threshold in colony game settings.

FR2: Support integer values between 1 and 10 turns.

FR3: Preserve three turns as the default.

FR4: Apply the configured threshold to server-generated famine notifications.

FR5: Apply the configured threshold to colony production warnings.

FR6: Apply the configured threshold to compact colony report warning styling.

FR7: Preserve the existing starvation and food production mechanics.

FR8: Provide appropriate compatibility handling when older saved games do not contain the new option.

FR9: Preserve the existing warning suppression conditions unless the selected CR explicitly requires otherwise.

For each requirement, state:

- Rationale.
- Expected observable behaviour.
- Potential affected components.
- Acceptance criteria.
- Any unresolved assumptions.

Verify whether the option should be configurable only before starting a game or also during an existing game. Follow the existing game option architecture instead of inventing new configuration behaviour.

## Task 5 — Define scope boundaries

Explicitly classify what is inside and outside the CR scope.

In scope:

- Configurable famine warning timing.
- Server notification threshold.
- Colony production warnings.
- Compact colony report styling.
- Necessary game configuration and localization.
- Relevant backward compatibility.

Out of scope:

- Changes to food production formulas.
- Changes to food consumption.
- Changes to starvation or colonist death mechanics.
- Automatic food redistribution.
- AI colony management redesign.
- Multiplayer architecture redesign.
- General UI redesign.
- Unrelated existing defects.

Investigate the previously identified negative starvation-turn sentinel issue.

Determine whether it is:

- An existing independently reproducible defect.
- An unreachable condition under the surrounding logic.
- An unresolved static observation.
- A direct compatibility concern for the selected CR.

Document the finding separately. Do not silently include an unrelated bug fix in the CR.

## Task 6 — Validate maintenance classification

Prepare a repository-specific justification for classifying the selected CR as perfective maintenance under ISO/IEC 14764.

Explain why it is not primarily corrective, adaptive or preventive maintenance.

Draft a concise provisional answer for assignment question A1.

Do not invent quotations or standard clause numbers.

## Task 7 — Establish acceptance scenarios

Develop a proposed acceptance test matrix covering:

- Default threshold of 3.
- Threshold of 1.
- Threshold of 5.
- Threshold of 10.
- Invalid threshold below 1.
- Invalid threshold above 10.
- Remaining food turns exactly equal to the selected threshold.
- Remaining food turns greater than the selected threshold.
- Remaining food turns below the selected threshold.
- Nonnegative net food production.
- Immediate starvation.
- Existing warning suppression after a new colonist is born.
- Loading older saved games.
- Consistent threshold application across applicable warning interfaces.

Clearly label these as proposed acceptance scenarios, not executed tests.

If a scenario exposes ambiguity in existing behaviour, document the ambiguity rather than assuming an implementation.

## Task 8 — Preliminary impact candidates

Produce a preliminary component table containing:

- Component.
- File path.
- Relevant symbol.
- Evidence.
- Potential impact.
- Proposed action: modify, retest only, or investigate further.
- Confidence level.
- Whether AI initially suggested the component.

This is a provisional candidate list, not the final CIS or AIS.

Do not confuse a class dependency with proof that the class must be modified.

## Task 9 — Phase 1 documentation

Create the following analysis documents in the existing external assignment-documents directory, avoiding tracked repository changes:

- `WIF3005-Phase-1-CR-Validation.md`
- `WIF3005-Phase-1-Requirements.md`
- `WIF3005-Phase-1-Component-Candidates.md`
- `WIF3005-Phase-1-Acceptance-Scenarios.md`
- `WIF3005-Phase-1-command-log.txt`

Preserve the actual prompts and command outputs for future academic AI disclosure.

## Final Phase 1 report

Return:

1. Executive summary.
2. Repository baseline verification.
3. Branch preparation status.
4. Final CR title and description.
5. Existing behaviour with source evidence.
6. Proposed behaviour.
7. Maintenance classification and provisional A1 answer.
8. Functional requirements.
9. In-scope and out-of-scope items.
10. Existing game option architecture.
11. Preliminary component candidates.
12. Acceptance scenario matrix.
13. Existing defects and unresolved observations.
14. Technical risks.
15. Generated document paths.
16. Commands executed.
17. Blockers and limitations.
18. Phase 1 completion status.
19. Readiness for Phase 2.

Before finishing, verify that no production code or existing test files have been modified.

STOP AFTER PHASE 1. Do not proceed to formal SIS identification, full dependency analysis, final CIS creation or implementation until instructed.

## Phase 2

# PHASE 2 — DEEP SOURCE CODE ANALYSIS AND STARTING IMPACT SET (SIS)

## 1. Role

Continue acting as a senior Java software maintenance engineer, repository analyst, static analysis specialist and academic assignment execution agent.

You are completing the WIF3005 Software Maintenance and Evolution Individual Impact Analysis assignment.

Use all verified Phase 0 and Phase 1 findings, documentation and command logs as your starting context.

## 2. Project context

Repository: https://github.com/Malekk06/freecol

Local repository: `D:\Tutorial 3 SME\freecol`

Assignment documents directory: `D:\Tutorial 3 SME\assignment-documents`

Default branch: `sf-auto-merge`

Previously verified baseline:

`1c272e80d2f8946e096063f6d88eb945a44f789d`

Selected CR:

**Configurable Early Famine Warning Threshold for Colonies**

Maintenance classification: Perfective maintenance.

## 3. Approved CR scope

Introduce a game-wide configurable famine warning threshold between 1 and 10 turns, with a default of 3.

The setting must follow the existing game option architecture and apply to:

- Server-generated famine notifications.
- Colony production warnings.
- Compact colony report famine alarm styling.

Preserve:

- Existing starvation calculations.
- Food production and consumption.
- Colonist death mechanics.
- Existing warning suppression conditions.
- Existing game option editability rules.
- Compatibility with older saved games.

Do not introduce unrelated changes.

## 4. Primary objective

Perform a comprehensive source-level investigation and establish a defensible, evidence-backed Starting Impact Set (SIS).

The main academic deliverable of this phase is a strong provisional answer to B1.

Identify the components that are expected to require direct modification, not every component that happens to depend on them.

## 5. Non-negotiable constraints

- This is an impact analysis assignment, not an implementation assignment.
- Do not implement the CR.
- Do not modify production code.
- Do not modify existing tests.
- Do not fabricate tool results, evidence, screenshots or source references.
- Preserve all existing local work.
- Record actual commands, exit codes and relevant outputs.
- Preserve this prompt for academic AI disclosure.
- Distinguish repository evidence from AI suggestions.
- Do not classify a component as requiring modification solely because it depends on another component.
- Do not push, merge or create a pull request.
- Stop after Phase 2.

## TASK 1 — Verify the analysis baseline

Inspect the current Git status and available branches.

Verify:

- Current local HEAD.
- Current remote-tracking default branch.
- Availability of the previously approved baseline commit.
- Working tree cleanliness.
- Relevant differences between the local checkout and approved baseline.

Use a consistent baseline for all source references and line numbers.

If the student identity has been explicitly provided, create the appropriately named assignment branch from the approved remote baseline using a non-destructive operation.

Required branch format:

`assignment_<student_name>`

If identity information remains unavailable, continue the analysis using the verified baseline and leave branch creation pending.

Do not guess the student name or matric number.

## TASK 2 — Audit all famine threshold references

Perform a repository-wide search using appropriate deterministic tools such as Ripgrep and Git grep.

Search for:

- FAMINE_TURNS
- getStarvationTurns
- getProductionWarnings
- famineFeared
- colony.starving
- colonistStarved
- colonyStarved
- Relevant famine warning strings.
- Relevant game option declarations.
- Relevant configuration and localization references.

Search tracked Java source, XML, test files, documentation, localization resources and relevant configuration files.

Exclude irrelevant generated files, binary artifacts and duplicate translation noise where appropriate.

Document:

- Exact commands.
- Search results.
- Relevant file paths.
- Line numbers.
- Symbol definitions.
- Direct references.
- Irrelevant matches and reasons for exclusion.

Check whether all three previously identified warning decisions remain the complete set of direct uses of FAMINE_TURNS.

## TASK 3 — Deep analysis of direct behavioural impact

Inspect the following components in depth.

### 3.1 Colony.java

Investigate:

- FAMINE_TURNS
- getStarvationTurns()
- getProductionWarnings()
- Access to the Specification and game options.
- Relevant existing methods that retrieve integer game options.

Determine the smallest direct change needed to support the configurable threshold.

Investigate whether the existing constant should be retained as a default, replaced, or treated differently in the proposed design.

Do not implement the decision.

Document the negative starvation sentinel separately.

### 3.2 ServerColony.java

Investigate:

- csNewTurn()
- Stored primary food.
- Net production.
- The existing threshold comparison.
- New-unit warning suppression.
- Immediate starvation processing.
- ModelMessage generation.
- Access to game options.

Identify the precise statements affected by the CR.

Clearly distinguish the early-warning logic from the starvation mechanics that must remain unchanged.

### 3.3 ReportCompactColonyPanel.java

Investigate:

- The ColonySummary nested class.
- Its constructor.
- The famine field.
- getStarvationTurns().
- Warning-related styling and colours.
- All relevant reads of the famine field.

Determine which methods would require modification and which methods would simply consume the changed value and require regression testing.

### 3.4 ReportTradePanel.java

Investigate the call to getProductionWarnings() and the subsequent tooltip construction.

Determine whether the class requires a direct code modification or only retesting.

Do not classify it as SIS unless direct modification is justified.

## TASK 4 — Deep configuration impact analysis

Investigate the existing option architecture and determine the exact configuration components directly affected by the CR.

Inspect:

- GameOptions.java
- Specification.java
- Classic specification.xml
- FreeCol specification.xml
- Testing specification.xml
- IntegerOption.java
- OptionGroup.java
- Default FreeColMessages.properties
- Relevant XML schemas.
- Relevant save-game compatibility mechanisms.

Use the previously investigated turnsToSail and missionInfluence options as reference implementations.

Determine:

1. The proposed option identifier.
2. The most appropriate option group.
3. Where the integer option should be defined.
4. How the default value would be established.
5. How minimum and maximum values would be established.
6. How derived rulesets inherit the option.
7. Whether derived rulesets require any direct modification.
8. How runtime code retrieves the value.
9. How older saves without the option would be handled.
10. Whether compatibility handling preserves valid range metadata.
11. Whether a new localization name and description are necessary.
12. Whether existing XML schemas already support the option.

Separate verified architectural facts from proposed design decisions.

Do not assume that all files inspected in this task require modification.

## TASK 5 — Determine minimal proposed design

Produce a concise proposed design explaining how the CR could be implemented using the existing architecture.

Consider whether a shared threshold accessor would reduce duplication.

Compare at least two reasonable approaches, such as:

- Direct retrieval of the integer option at each warning decision.
- A shared model-level threshold accessor used by all relevant warning decisions.

Compare them based on:

- Number of components affected.
- Consistency.
- Maintainability.
- Backward compatibility.
- Regression risk.
- Fit with existing repository conventions.

Recommend one minimal approach supported by actual code.

Provide conceptual descriptions or small illustrative snippets only if necessary.

Do not apply patches or create implementation files.

Avoid expanding the CR into a general refactoring project.

## TASK 6 — Establish the formal SIS

Build the formal Starting Impact Set for the selected CR.

Use a consistent primary counting granularity of repository-relative files, with methods, fields and XML entries listed within each file.

For every SIS item, provide:

- SIS identifier.
- Component name.
- Exact repository-relative file path.
- Class, method, field or configuration identifier.
- Verified line number or line range.
- Relevant source evidence.
- Reason direct modification is expected.
- How the component was discovered.
- Proposed modification description.
- Confidence level.
- AI-suggested status.
- Independent verification method.

The preliminary candidate list includes:

- Colony.java
- ServerColony.java
- ReportCompactColonyPanel.java
- GameOptions.java
- Classic specification.xml
- Specification.java
- FreeColMessages.properties

Treat this list as a hypothesis, not a required final count.

Remove candidates that cannot be justified as direct modification targets.

Add newly discovered components only when supported by evidence.

Do not force the final SIS to contain exactly seven files.

## TASK 7 — Separate SIS from downstream candidates

Create a separate table of components inspected but excluded from the SIS.

Investigate potential examples including:

- ReportTradePanel.java
- ServerPlayer.java
- ServerGame.java
- Server InGameController.java
- GameOptionsDialog.java
- OptionGroupUI.java
- IntegerOption.java
- Integer option UI implementation.
- OptionGroup.java
- Derived rulesets.
- Relevant existing test classes.

For each item, explain:

- Its verified relationship to the proposed change.
- Why direct modification is not presently required.
- Whether it is a potential retest-only candidate.
- Whether further dependency investigation is needed.

These are preliminary downstream candidates, not the final CIS.

## TASK 8 — Preliminary impact graph

Create a small source-backed graph showing:

- The proposed configuration identifier.
- The direct warning decisions.
- The relevant game specification.
- Compatibility handling.
- Localization resources.
- Known downstream consumers.

Use Mermaid or another available format.

Clearly label:

- Direct modification candidates.
- Potential downstream dependencies.
- Unverified relationships.

Provide an edge evidence table containing the relevant source references.

Do not present this as the final B3 ripple-effect graph.

## TASK 9 — Investigate possible regression tests

Inspect relevant existing tests, including where available:

- ColonyTest.java
- ColonyProductionTest.java
- ServerColonyTest.java
- Specification tests.
- Option-related tests.
- Save-game compatibility tests.

Identify existing tests relevant to the proposed CR.

Record:

- Test file paths.
- Test method names.
- What each test currently verifies.
- Why it may require regression execution.
- Whether the CR would require proposed new test coverage during eventual implementation.

Do not modify or add tests.

Do not claim that proposed tests have passed.

Do not mix existing regression tests with tests that do not yet exist.

## TASK 10 — Investigate traceability versus dependency analysis

Inspect the available FreeCol documentation for material related to:

- Famine warnings.
- Colony management.
- Game options.
- Saved-game compatibility.
- Developer architecture.
- Relevant requirements-to-code traceability.

Determine whether formal requirements-to-design-to-code traceability exists for this CR.

Prepare a provisional repository-specific answer to A4, explaining why dependency analysis is appropriate and how documentation can supplement it.

Do not claim that documentation is missing without inspecting the relevant available documents.

## TASK 11 — Prepare evidence for assignment question B1

Draft the complete provisional answer to:

**B1. Identify the Starting Impact Set (1 mark).**

The answer must:

- Be specific to the selected CR.
- Identify the expected direct modification targets.
- Include exact repository-relative file paths.
- Include methods, fields and configuration entries.
- Explain how each target was discovered.
- Include source line references.
- Use concise academic language.
- Distinguish proposed modifications from completed modifications.
- Include links referencing the approved baseline commit.

Ensure the answer is suitable for eventual inclusion in the GitHub PR description.

## TASK 12 — Evidence and documentation

Generate the following files in the external assignment-documents directory:

1. `WIF3005-Phase-2-Source-Analysis.md`
2. `WIF3005-Phase-2-SIS.md`
3. `WIF3005-Phase-2-Design-Alternatives.md`
4. `WIF3005-Phase-2-Downstream-Candidates.md`
5. `WIF3005-Phase-2-Regression-Test-Candidates.md`
6. `WIF3005-Phase-2-Preliminary-Impact-Graph.mmd`
7. `WIF3005-Phase-2-A4-B1-Draft.md`
8. `WIF3005-Phase-2-command-log.txt`

Preserve the original prompt and actual tool outputs.

For every AI-originated candidate, retain explicit provenance and independent verification details.

Do not generate fabricated terminal screenshots.

If genuine screenshot capture is available, capture actual executed search results. Otherwise, provide the exact commands and instructions required to obtain genuine screenshots later.

## TASK 13 — Quality assurance

Before completing the phase, verify:

- All SIS items are justified as direct modification candidates.
- All source references exist at the approved baseline.
- No speculative source symbols are presented as facts.
- The counting granularity is consistent.
- SIS and downstream candidates are separated.
- Existing and proposed behaviour are clearly distinguished.
- The CR remains moderate in scope.
- No production code or tests have been modified.
- All Phase 2 deliverables exist and are readable.
- All important assumptions and unresolved risks are disclosed.

## FINAL PHASE 2 REPORT

Return:

1. Executive summary.
2. Baseline and branch status.
3. Repository-wide search findings.
4. Verified direct behavioural impact.
5. Verified configuration impact.
6. Proposed design alternatives.
7. Recommended minimal design.
8. Formal SIS table.
9. Total number of expected direct modification files.
10. Excluded components and reasons.
11. Preliminary downstream dependencies.
12. Preliminary graph and edge evidence.
13. Existing regression test candidates.
14. Provisional A4 answer.
15. Provisional B1 answer.
16. Generated documentation paths.
17. Command and evidence summary.
18. AI provenance and verification status.
19. Unresolved risks and limitations.
20. Final Git working tree verification.
21. Phase 2 completion status.
22. Readiness for Phase 3.

STOP AFTER PHASE 2.

Do not proceed to full static dependency analysis, final CIS construction, final ripple-level classification, implementation or PR submission.

## Phase 3

# PHASE 3 — STATIC DEPENDENCY ANALYSIS AND GIT HISTORY INVESTIGATION

## 1. Role

Continue acting as a senior Java software maintenance engineer, static analysis specialist, software dependency analyst and academic assignment execution agent.

You are completing the WIF3005 Software Maintenance and Evolution Individual Impact Analysis assignment.

Use the completed Phase 0, Phase 1 and Phase 2 documents, command logs and verified findings as your starting context.

## 2. Project context

Repository:
https://github.com/Malekk06/freecol

Local repository:
`D:\Tutorial 3 SME\freecol`

Assignment documents directory:
`D:\Tutorial 3 SME\assignment-documents`

Default branch:
`sf-auto-merge`

Approved analysis baseline:
`1c272e80d2f8946e096063f6d88eb945a44f789d`

Selected change request:
**Configurable Early Famine Warning Threshold for Colonies**

Maintenance classification:
Perfective maintenance.

## 3. Approved change request

Introduce a game-wide configurable integer famine warning threshold between 1 and 10 turns, defaulting to 3.

Apply the configured threshold to:

- Server-generated famine notifications.
- Colony production warnings.
- Compact colony report famine styling.

Preserve existing starvation calculations, food mechanics, colonist deaths, warning suppression conditions and game option editability rules.

Provide necessary compatibility handling for older saved games.

The recommended conceptual design uses direct retrieval of the new game option at the three existing warning decisions.

Do not implement the change.

## 4. Approved working SIS

Use repository-relative files as the primary counting granularity.

S1: `src/net/sf/freecol/common/model/Colony.java`

S2: `src/net/sf/freecol/server/model/ServerColony.java`

S3: `src/net/sf/freecol/client/gui/panel/report/ReportCompactColonyPanel.java`

S4: `src/net/sf/freecol/common/option/GameOptions.java`

S5: `data/rules/classic/specification.xml`

S6: `src/net/sf/freecol/common/model/Specification.java`

S7: `data/strings/FreeColMessages.properties`

Treat these seven files as the approved working SIS, subject to evidence-backed revision.

## 5. Primary objective

Complete the practical investigation required for assignment question:

**B2. Dependency analysis with tools (2 marks).**

Use at least two independent analysis techniques, including genuine static analysis.

Discover and verify dependencies originating from the SIS, including call relationships, data relationships, inheritance, configuration dependencies and historical co-change.

Produce reliable evidence for the subsequent CIS and ripple-level analysis.

## 6. Non-negotiable constraints

- Do not implement the CR.
- Do not modify production source code.
- Do not modify existing tests.
- Do not fabricate command results, screenshots, build results, test results or dependency evidence.
- Do not treat AI suggestions as verified facts.
- Preserve existing local work.
- Do not use destructive Git operations.
- Do not push, merge or create a PR.
- Record all commands, working directories, exit codes and relevant outputs.
- Preserve this complete prompt for academic AI disclosure.
- Clearly distinguish verified dependencies from proposed future dependencies.
- Do not classify every dependency as requiring modification.
- Do not inflate the CIS with unrelated dependencies.
- Stop after Phase 3.

## TASK 1 — Establish an exact analysis baseline

Verify:

- Repository location.
- Local HEAD.
- Remote-tracking default branch.
- Availability of the approved baseline commit.
- Working tree cleanliness.
- Differences between the checked-out revision and approved baseline.

Conduct the analysis and compilation against the approved baseline whenever possible.

If necessary, use an isolated Git worktree or another non-destructive approach to obtain the exact approved source revision without disturbing existing local work.

If the student identity has been supplied, prepare the correctly named assignment branch.

Otherwise, leave branch creation pending and continue the analysis.

Do not silently cite different revisions as if they were identical.

Record the exact revision used for each evidence artifact.

## TASK 2 — Verify build and analysis environment

Check the versions and availability of:

- Java
- Javac
- Apache Ant
- jdeps
- javap
- Git
- Ripgrep
- PowerShell

Inspect `build.xml` to identify the appropriate compilation target.

Perform a fresh compilation against the approved analysis baseline, using an isolated build environment if necessary.

Do not rely on pre-existing compiled classes without establishing their provenance.

Record:

- Build command.
- Build revision.
- Build start and completion status.
- Exit code.
- Compilation warnings or errors.
- Output class directory.
- Generated JAR location, if applicable.
- Number of compiled class files.
- Any missing dependencies.

If compilation fails, investigate non-destructive environment-related remedies.

Do not modify production source code or build configuration simply to make compilation pass.

If bytecode analysis remains blocked, use another available genuine static analysis tool and disclose the limitation.

## TASK 3 — Static source reference analysis

Use Ripgrep and Git grep to conduct deterministic source-level analysis.

Search for references to:

- FAMINE_TURNS
- getStarvationTurns
- getProductionWarnings
- famineFeared
- colony.starving
- ColonySummary
- csNewTurn
- fixGameOptions
- applyFixes
- checkOp
- getInteger
- GAMEOPTIONS_COLONY
- IntegerOption
- turnsToSail
- missionInfluence

Prioritize relevant references connected to the approved CR.

For every relevant result, record:

- Exact file path.
- Class and method or field name.
- Line number.
- Source excerpt.
- Dependency type.
- Direction of dependency.
- Relevance to the CR.

Separate inbound dependencies from outbound dependencies.

Do not treat every occurrence of a generic symbol such as `getInteger` or `csNewTurn` as a relevant impact candidate.

Inspect surrounding source code to eliminate irrelevant results.

## TASK 4 — Static class dependency analysis using jdeps

Execute genuine jdeps analysis against freshly compiled classes or the verified JAR.

Inspect appropriate command options using the installed JDK 11 documentation or local help output.

Use suitable classpath configuration for external libraries.

Where supported, perform class-level verbose dependency analysis.

Investigate relationships involving:

- Colony
- ServerColony
- ReportCompactColonyPanel
- ReportCompactColonyPanel$ColonySummary
- GameOptions
- Specification
- ReportTradePanel
- ServerPlayer
- ServerGame
- Server InGameController
- GameOptionsDialog
- OptionGroupUI
- IntegerOption
- Relevant option and message classes.

Preserve both raw and filtered results.

Determine which dependencies are:

1. Direct class dependencies.
2. Dependencies on SIS components.
3. Relevant to the selected warning behavior.
4. Unrelated class-level dependencies.

Explicitly investigate the limitation of Java compile-time constant inlining.

Do not claim that jdeps provides exact method-call relationships if its output only identifies class dependencies.

Do not treat the absence of a constant-field dependency in bytecode as proof that no source-level dependency exists.

Record unresolved classes or dependency warnings.

## TASK 5 — Method-level bytecode analysis using javap

Use `javap -c -p` and additional appropriate options to inspect relevant compiled classes.

Investigate bytecode for:

- `Colony.getProductionWarnings()`
- `Colony.getStarvationTurns()`
- `ServerColony.csNewTurn()`
- `ReportCompactColonyPanel$ColonySummary`
- Relevant compact report update methods.
- Relevant ReportTradePanel methods.
- `ServerPlayer.csNewTurn()`
- `ServerGame.csNewTurn()`
- Relevant server InGameController turn-processing methods.
- `Specification.fixGameOptions()`
- Relevant existing option retrieval methods.

Handle nested class names and PowerShell quoting correctly.

Extract meaningful bytecode excerpts.

Investigate whether the famine threshold value has been inlined rather than retrieved through a field-access instruction.

Cross-check all bytecode findings against actual source code.

For polymorphic calls such as `TurnTaker.csNewTurn()`, verify the interface, implementing classes and runtime dispatch relationship.

Do not interpret an interface call as a direct concrete call unless the source and type relationship support that conclusion.

Document the distinction between source-level dependency and bytecode-level evidence.

## TASK 6 — Call relationship analysis

Investigate the relevant caller and callee relationships around SIS methods.

Verify the previously identified server path:

`ServerColony.csNewTurn()`

`ServerPlayer.csNewTurn()`

`ServerGame.csNewTurn()`

Server `InGameController`

Establish the actual call direction and the corresponding outward impact direction.

Investigate the client-side relationships involving:

- `Colony.getProductionWarnings()`
- ReportTradePanel tooltip generation.
- `Colony.getStarvationTurns()`
- ColonySummary construction.
- Compact colony report update methods.
- Famine alarm styling.
- Report construction and display entry points.

For each relevant relationship, record:

- Caller.
- Callee.
- Repository-relative file paths.
- Line numbers.
- Static analysis evidence.
- Source verification.
- Dependency direction.
- Potential impact relevance.

Do not calculate final ripple levels yet.

Prepare verified edges for Phase 4.

## TASK 7 — Data dependency analysis

Trace data involved in famine warnings, including:

- Stored primary food.
- Net food production.
- Adjusted net production.
- Starvation-turn estimates.
- The existing fixed threshold.
- The compact report famine flag.
- Warning message keys and placeholders.
- Existing option metadata and runtime retrieval.

Identify relevant readers and writers.

Distinguish:

- Existing data relationships.
- Proposed future data relationships involving `model.option.famineWarningTurns`.
- Data dependencies that require modification.
- Data dependencies requiring regression testing only.
- Unrelated data dependencies.

Do not claim that the proposed option already exists.

Identify where the changed threshold could influence output without changing the underlying food calculations.

## TASK 8 — Configuration and localization dependency analysis

Trace the relationship between:

- GameOptions identifiers.
- Classic specification XML.
- FreeCol and Testing ruleset inheritance.
- Specification option loading.
- IntegerOption.
- OptionGroup.
- Generic integer option UI.
- Localization bundles.
- Save-game option persistence.
- Compatibility fallback mechanisms.

Use `turnsToSail` and `missionInfluence` as existing architectural examples.

Investigate:

- Where option identifiers are read.
- How the XML option is parsed.
- How the option appears in the UI.
- How option values and metadata are serialized.
- How older configurations are repaired.
- Whether ruleset inheritance introduces additional impact.

Trace configuration dependencies using actual source, XML and message bundle evidence.

Do not invent links for the proposed option.

Label any future relationship as proposed.

Investigate the existing `checkOp()` range-metadata limitation without implementing a fix.

## TASK 9 — Git history analysis

Conduct genuine historical analysis using appropriate Git commands.

Suggested techniques include:

- `git log -S'FAMINE_TURNS'`
- `git log -G'FAMINE_TURNS|getStarvationTurns'`
- `git blame`
- `git log --follow`
- `git show --name-only`
- `git show --stat`

Use syntax appropriate for PowerShell.

Investigate the history of:

- The famine warning constant.
- The production warning method.
- The server warning logic.
- The compact colony report.
- Existing integer game options.
- Compatibility handling.
- Relevant XML and localization resources.

For each significant historical finding, record:

- Commit hash.
- Commit date.
- Commit subject.
- Changed files.
- Relevant diff evidence.
- Relationship to the selected CR.

Identify whether any SIS components historically change together.

Do not claim a strong co-change relationship based on a single coincidental commit.

Distinguish localization-only commits, bulk refactorings, merges and unrelated repository-wide changes.

## TASK 10 — Quantitative co-change investigation

Where useful, perform a reproducible co-change analysis using PowerShell or another available tool.

Define and document:

- Commit history window.
- Included and excluded commits.
- File path filtering.
- Number of commits analyzed.
- Treatment of merge commits.
- Treatment of renamed files.
- Co-change counting method.

Calculate relevant co-change counts for SIS files and plausible downstream candidates.

Where possible, report:

- Number of commits touching the SIS file.
- Number touching both files.
- Conditional co-change percentage.
- Important individual commit examples.

Treat co-change as supporting evidence, not proof of a runtime dependency or required modification.

If the history is insufficient or does not reveal useful relationships, report that outcome accurately.

Do not fabricate correlation values.

## TASK 11 — Consolidate verified dependency evidence

Create a dependency evidence register.

Each entry must contain:

- Unique dependency ID.
- Source component.
- Target component.
- Source symbol.
- Target symbol.
- Dependency type.
- Dependency direction.
- Repository-relative paths.
- Exact source line references.
- Discovering tool.
- Supporting command or output reference.
- Independent verification method.
- Relevance to the selected CR.
- Confidence level.
- Proposed action: modify, retest only, investigate further, or exclude.
- AI-suggested status.

Categorize relationships as:

- Call dependency.
- Data dependency.
- Inheritance or interface dependency.
- Configuration dependency.
- Historical co-change relationship.

Maintain the distinction between existing dependencies and proposed future relationships.

Do not confuse a file-level dependency with evidence that every method in that file is affected.

Do not finalize the CIS or ripple levels in this phase.

## TASK 12 — Collect genuine tool evidence

The lecturer explicitly requires screenshots of each analysis tool's output.

Prepare genuine evidence for at least:

1. Static analysis using jdeps.
2. Method-level static analysis using javap.
3. Source reference analysis using Ripgrep or Git grep.
4. Git history analysis.

For each evidence item, retain:

- Exact command.
- Actual output.
- Exit code.
- Working directory.
- Analysis baseline.
- Explanation of what the output demonstrates.

If genuine screenshot capture of actual terminal or IDE output is available, capture it.

Do not generate simulated terminal windows or fabricated screenshots.

If screenshots cannot be captured directly, create a screenshot collection guide containing:

- Exact commands for the student to execute.
- Expected relevant output sections based on actual executed results.
- What should be visible in each screenshot.
- Suggested filenames.
- The final required evidence folder location.

The required repository destination is:

`docs/impact-analysis/<student_matric_number>/`

Do not guess the matric number.

Store evidence externally until the correct assignment branch and matric number are confirmed.

## TASK 13 — Draft assignment answer B2

Prepare a concise, repository-specific draft for:

**B2. Dependency analysis with tools (2 marks).**

The answer must:

- Explain the actual static analysis techniques used.
- Include at least two independent analysis techniques.
- Explain how the tools were executed.
- Present concrete findings relevant to the selected CR.
- Reference actual tool outputs and source paths.
- Describe what each screenshot demonstrates.
- Explain how AI suggestions were independently verified.
- Disclose limitations and failed commands where relevant.

Avoid generic descriptions of tools without repository-specific findings.

Use clear academic language suitable for a GitHub PR description.

## TASK 14 — Prepare provisional tool reflection

Prepare preliminary B5 material covering the tools actually used.

For each tool, identify:

- One demonstrated strength.
- One demonstrated limitation.
- A concrete example from this investigation.

Consider:

- jdeps class-level granularity.
- javap bytecode interpretation.
- Compile-time constant inlining.
- Source text searches and false matches.
- Polymorphic dispatch.
- Configuration references.
- Git history correlation versus causation.
- AI-generated suggestions requiring verification.

Do not claim capabilities or results not demonstrated by actual analysis.

## TASK 15 — Phase 3 deliverables

Create the following documents in the external assignment-documents directory:

1. `WIF3005-Phase-3-Static-Analysis.md`
2. `WIF3005-Phase-3-Jdeps-Analysis.md`
3. `WIF3005-Phase-3-Javap-Analysis.md`
4. `WIF3005-Phase-3-Call-Dependencies.md`
5. `WIF3005-Phase-3-Data-Dependencies.md`
6. `WIF3005-Phase-3-Configuration-Dependencies.md`
7. `WIF3005-Phase-3-Git-History.md`
8. `WIF3005-Phase-3-Cochange-Analysis.md`
9. `WIF3005-Phase-3-Dependency-Evidence-Register.md`
10. `WIF3005-Phase-3-B2-Draft.md`
11. `WIF3005-Phase-3-Tool-Reflection.md`
12. `WIF3005-Phase-3-Screenshot-Guide.md`
13. `WIF3005-Phase-3-command-log.txt`

Also create an external raw-evidence directory containing the relevant actual command outputs.

If multiple documents substantially duplicate one another, cross-reference the original evidence rather than creating unnecessary repetition.

Preserve the prompt and AI provenance.

## TASK 16 — Quality assurance

Before completing Phase 3, verify:

- The analysis baseline is clearly established.
- Compiled artifacts have verified provenance.
- At least one genuine static analysis tool was successfully executed.
- At least two independent analysis techniques were executed.
- All significant findings have supporting evidence.
- Dependency directions are correct.
- Existing and proposed dependencies are separated.
- Source-level and bytecode-level findings are correctly distinguished.
- AI-suggested items are explicitly marked.
- Irrelevant dependencies are excluded.
- All history statistics are reproducible.
- No screenshots or outputs have been fabricated.
- No production code or existing tests have been modified.
- All deliverables exist and are readable.

If any mandatory requirement remains incomplete, identify it as a blocker rather than declaring unconditional success.

## FINAL PHASE 3 REPORT

Return:

1. Executive summary.
2. Repository baseline and branch status.
3. Build verification and compiled artifact provenance.
4. Static analysis tools successfully executed.
5. Source reference findings.
6. jdeps findings.
7. javap findings.
8. Constant inlining findings.
9. Verified call relationships.
10. Verified data dependencies.
11. Verified configuration dependencies.
12. Git history findings.
13. Co-change analysis results.
14. Dependency evidence register summary.
15. Number of verified relevant dependency edges.
16. Excluded or unverified dependencies.
17. Provisional B2 answer.
18. Provisional tool reflection.
19. Screenshot evidence status.
20. Generated documentation and evidence paths.
21. AI provenance and verification status.
22. Unresolved risks and limitations.
23. Final Git working tree verification.
24. Phase 3 completion status.
25. Readiness for Phase 4.

STOP AFTER PHASE 3.

Do not finalize the CIS, assign final ripple levels, implement the change, commit assignment evidence or submit a pull request.

## Phase 4

# PHASE 4 — CANDIDATE IMPACT SET AND RIPPLE-EFFECT ANALYSIS

## 1. Role

Continue acting as a senior software maintenance engineer, Java dependency analysis specialist, software architecture analyst and academic assignment execution agent.

You are completing the WIF3005 Software Maintenance and Evolution Individual Impact Analysis assignment.

Use all completed Phase 0–3 documents, verified source findings, raw tool outputs and command logs as your starting context.

## 2. Project context

Repository:
https://github.com/Malekk06/freecol

Local repository:
`D:\Tutorial 3 SME\freecol`

Assignment documents directory:
`D:\Tutorial 3 SME\assignment-documents`

Default branch:
`sf-auto-merge`

Approved analysis baseline:
`1c272e80d2f8946e096063f6d88eb945a44f789d`

Selected Change Request:

**Configurable Early Famine Warning Threshold for Colonies**

Maintenance classification: Perfective maintenance.

## 3. Approved CR scope

Introduce a game-wide configurable integer famine warning threshold between 1 and 10 turns, defaulting to 3.

Apply the configured threshold to:

- Server-generated famine notifications.
- Colony production warnings.
- Compact colony report famine alarm styling.

Preserve existing food calculations, starvation mechanics, colonist deaths, warning suppression conditions and game option editability rules.

Provide necessary older-save compatibility.

Use the approved direct-lookup conceptual design unless new evidence justifies a revision.

This is impact analysis only. Do not implement the CR.

## 4. Existing verified evidence

Phase 3 reported:

- Fresh compilation of 826 Java source files.
- Generation of 1,319 class files.
- Successful jdeps analysis.
- Successful javap analysis.
- Verified constant inlining at all three warning comparisons.
- Source reference analysis using Git grep and Ripgrep.
- Git history investigation covering 1,000 non-merge commits.
- 20 verified relevant relationships, including two historical co-change relationships.
- Seven working SIS files.
- No production source or existing test modifications.

Read the actual Phase 3 evidence register and supporting documents before using these findings.

Do not rely exclusively on the Phase 3 summary.

Genuine lecturer-required screenshots remain outstanding.

## 5. Primary objective

Complete the investigation and deliverables required for assignment question:

**B3. Build the Candidate Impact Set with ripple levels (1 mark).**

The final CIS must be evidence-backed, clearly scoped, consistently counted and suitable for inclusion in the GitHub PR description.

Generate an accurate and readable ripple-effect graph.

## 6. Non-negotiable constraints

- Do not implement the CR.
- Do not modify production source code.
- Do not modify existing tests.
- Do not fabricate dependencies, screenshots, tool outputs or historical statistics.
- Preserve all existing local work.
- Preserve the complete AI prompt for disclosure.
- Record commands and actual results.
- Mark AI-originated suggestions explicitly.
- Distinguish existing relationships from proposed future relationships.
- Do not treat all class dependencies as relevant impact.
- Do not treat historical co-change as proof of behavioural coupling.
- Do not claim that the Actual Impact Set has been established.
- Do not push, merge or create a pull request.
- Stop after Phase 4.

## TASK 1 — Revalidate baseline and evidence

Inspect the current repository state and verify:

- Current HEAD.
- Approved baseline availability.
- Remote-tracking default branch.
- Working tree cleanliness.
- Relevant differences between the working checkout and baseline.

Read the completed documents from Phases 2 and 3, particularly:

- Starting Impact Set.
- Dependency Evidence Register.
- Call Dependencies.
- Data Dependencies.
- Configuration Dependencies.
- Jdeps Analysis.
- Javap Analysis.
- Git History.
- Cochange Analysis.
- Downstream Candidates.
- Regression Test Candidates.

Check that the 20 recorded relationships have actual evidence.

If any relationship cannot be supported, mark it as uncertain or exclude it.

Do not assume the number 20 must remain unchanged.

## TASK 2 — Establish CIS methodology

Define the exact methodology for constructing the Candidate Impact Set.

Use repository-relative files as the primary counting granularity.

Retain method, field and configuration identifiers as supporting detail.

Use the following ripple-level convention:

- Level 0: Starting Impact Set.
- Level 1: Components directly affected through a relevant dependency on a SIS item.
- Level 2: Components affected through a relevant Level 1 component.
- Level 3 and beyond: Further relevant indirect impact.

For every component reachable through multiple verified paths, use the shortest relevant outward impact path for its primary ripple level.

Record alternative paths separately when useful.

If a component is already in the SIS, keep its primary level at 0 even when it also depends on another SIS component.

Clearly define whether the CIS includes the SIS in its total. Use this convention consistently in the tables, graph, effort estimate and report.

Explain the difference between:

- Call direction.
- Data dependency direction.
- Outward impact direction.
- Proposed future configuration relationships.
- Historical co-change associations.

Do not automatically traverse every outgoing or incoming class dependency.

Follow only relationships relevant to the changed warning behaviour and configuration lifecycle.

## TASK 3 — Review the formal SIS

Revalidate the seven existing SIS files:

S1: `src/net/sf/freecol/common/model/Colony.java`

S2: `src/net/sf/freecol/server/model/ServerColony.java`

S3: `src/net/sf/freecol/client/gui/panel/report/ReportCompactColonyPanel.java`

S4: `src/net/sf/freecol/common/option/GameOptions.java`

S5: `data/rules/classic/specification.xml`

S6: `src/net/sf/freecol/common/model/Specification.java`

S7: `data/strings/FreeColMessages.properties`

For each component, verify:

- Direct modification rationale.
- Relevant affected symbols.
- Source evidence.
- Discovery method.
- AI provenance.
- Confidence.

Retain the seven-file working SIS unless new evidence justifies a change.

Document any revision explicitly.

## TASK 4 — Investigate client-side ripple effects

Trace the relevant downstream relationships from Colony and ReportCompactColonyPanel.

Investigate:

- Colony.getProductionWarnings().
- ReportTradePanel tooltip generation.
- Colony.getStarvationTurns().
- ColonySummary construction.
- The famine flag.
- Compact report update methods.
- Famine alarm styling.
- Widgets.showReportColonyPanel().
- SwingGUI.showReportColonyPanel().
- Relevant report action and display entry points.

For each relationship, determine:

1. Actual caller or consumer.
2. Source and target symbols.
3. Exact file path and line references.
4. Dependency type.
5. Outward impact direction.
6. Relevance to the selected CR.
7. Whether the file needs modification or retesting.
8. Appropriate ripple level.

Do not add unrelated report features merely because they use Colony.

Keep nested classes and methods in their containing file for primary counting.

For example, ColonySummary and its enclosing ReportCompactColonyPanel must not be counted as two separate files.

## TASK 5 — Investigate server-side ripple effects

Trace the server warning and turn-processing relationships.

Investigate:

- ServerColony.csNewTurn().
- TurnTaker.csNewTurn().
- ServerPlayer.csNewTurn().
- ServerGame.csNewTurn().
- Server InGameController.
- ModelMessage.
- ChangeSet.
- Relevant message delivery and display mechanisms.

Preserve the distinction between interface invocation and concrete runtime targets.

Verify whether ServerColony is a possible target when the settlement receiver represents a colony.

Do not claim an unconditional direct ServerPlayer-to-ServerColony call.

Determine how this relationship should be represented in the ripple graph.

Assess whether TurnTaker itself needs modification or only relevant regression consideration.

Do not include every server class merely because it participates in turn processing.

Follow dependencies specifically relevant to famine warnings.

## TASK 6 — Investigate configuration ripple effects

Investigate relevant dependencies around:

- GameOptions.
- Classic specification.xml.
- FreeCol specification.xml.
- Testing specification.xml.
- Specification.
- IntegerOption.
- OptionGroup.
- OptionGroupUI.
- IntegerOptionUI or the actual integer UI implementation.
- GameOptionsDialog.
- Relevant XML parsing and serialization mechanisms.
- Game setup and option editability.
- Save-game loading and compatibility.

Use the existing turnsToSail and missionInfluence options as evidence for the architecture.

Determine:

- Which components already support the proposed option generically.
- Which require direct modification.
- Which require retesting.
- Which remain uncertain.
- Which are irrelevant and should be excluded.

Do not assume the proposed option already exists.

Mark future relationships involving `model.option.famineWarningTurns` as proposed.

Investigate whether adding the option to Classic is sufficient for derived rulesets.

Preserve the older-save fallback bounds issue as an unresolved compatibility risk unless independently verified.

## TASK 7 — Investigate localization and warning-message dependencies

Trace relevant message dependencies, including:

- Default FreeColMessages.properties.
- Existing famine warning keys.
- Proposed game option name and description keys.
- Message lookup mechanisms.
- Tooltip and warning rendering.
- Localization fallback behaviour.

Distinguish existing message resources from proposed option labels.

Avoid adding all translation bundles to the CIS without evidence that each requires modification or meaningful regression testing.

Determine whether default localization fallback is sufficient under the proposed scope.

Record unresolved localization questions.

## TASK 8 — Evaluate historical co-change relationships

Review the Phase 3 historical evidence.

Specifically evaluate:

- Historical introduction of FAMINE_TURNS.
- Historical changes distinguishing famine and starvation.
- Observed Colony and ServerColony co-change.
- Observed GameOptions and Specification co-change.

Review commit contents rather than relying only on percentages.

Account for the bulk copyright update and small sample sizes.

Determine whether any historical relationship identifies a previously overlooked relevant component.

If historical evidence does not justify adding a new candidate, state that explicitly.

Do not convert a symmetric co-change relationship into an artificial directed call dependency.

Do not use co-change alone to assign unsupported ripple levels.

## TASK 9 — Construct the final working CIS

Create a complete Candidate Impact Set table.

The lecturer requires the following columns:

- Component.
- Dependency type.
- Ripple level.
- How it was found.
- Action: modify or retest only.

Also include supporting information where useful:

- CIS identifier.
- Repository-relative file path.
- Relevant method, field or configuration entry.
- Dependency parent.
- Source evidence.
- Evidence register ID.
- AI-suggested status.
- Confidence.
- Reason for the proposed action.

For every included component:

- Verify that it is relevant to the selected CR.
- Identify its shortest relevant path from the SIS.
- Explain why the component is affected.
- Assign a justified ripple level.
- Verify its supporting source evidence.
- Avoid duplicate file counting.

Maintain a separate investigation table for uncertain components that cannot yet be classified as modify or retest only.

Do not force uncertain items into the final CIS merely to increase its size.

Do not use a target number of CIS components.

The final count must emerge from the verified dependency evidence.

## TASK 10 — Validate ripple levels algorithmically

Construct an edge list or adjacency representation of the verified relevant dependency relationships.

Where practical, use a reproducible PowerShell script or another available tool to calculate shortest outward impact distances from the SIS.

Use only relevant and appropriately directed edges.

Do not include proposed, uncertain or historical relationships as ordinary verified call edges.

Account for:

- Multiple starting nodes.
- Cycles.
- Duplicate paths.
- Nested methods within the same file.
- Interface dispatch.
- Existing SIS-to-SIS relationships.

Preserve the script and actual output.

Manually cross-check the calculated levels.

If algorithmic traversal is unnecessary for the small graph, provide a transparent manual level calculation with evidence for every path.

## TASK 11 — Generate the final ripple-effect graph

Create an academically appropriate ripple-effect graph for B3.

The graph must:

- Clearly distinguish SIS components from downstream CIS components.
- Identify ripple levels.
- Label relevant dependency types.
- Show outward impact direction.
- Distinguish direct modification from retest-only actions.
- Represent interface dispatch accurately.
- Distinguish proposed configuration relationships from existing relationships.
- Avoid duplicate file counting.
- Avoid unexplained or unsupported arrows.
- Include a clear legend.
- Be readable when embedded in a GitHub PR.

Use Mermaid, draw.io or another available graph-generation method.

Produce the editable graph source.

Where supported, produce a genuine SVG and PNG export of the graph.

If exporting directly is unavailable, provide exact instructions for rendering the actual graph through an available tool.

Do not fabricate screenshots of graph-generation software.

Consider producing:

1. A concise main ripple-effect graph suitable for the report.
2. A supplementary detailed dependency graph if necessary.

Avoid making the main graph unnecessarily complex.

## TASK 12 — Create graph edge evidence table

Every graph edge must be supported by an evidence entry.

Record:

- Edge identifier.
- Source node.
- Target node.
- Dependency type.
- Actual dependency direction.
- Outward impact direction.
- Source file and line references.
- Discovering tool.
- Evidence register reference.
- Verification status.
- Whether the edge is existing, proposed or uncertain.

Ensure the graph, edge table and CIS table agree.

## TASK 13 — Calculate preliminary impact size

Calculate the following using unique repository-relative files:

- Number of SIS files.
- Number of files expected to require modification.
- Number of additional retest-only files.
- Total unique CIS files under the declared set convention.
- Number of files at each ripple level.
- Maximum justified ripple depth.
- Number of uncertain investigation candidates.
- Number of relevant graph edges.

Distinguish production modification candidates from existing regression test files.

If modified files will also require testing, report that separately without double-counting the total unique file set.

These are preliminary impact estimates, not an Actual Impact Set.

Do not estimate arbitrary development hours without a transparent basis.

## TASK 14 — Prepare Phase 5 verification candidates

Identify:

- At least one strong source-backed path from the SIS to a Level 2 component.
- At least one plausible false positive within the CIS.
- At least one potentially missed component or dependency suitable for DIS investigation.
- Relevant configuration or localization dependencies that static Java analysis might overlook.

Do not claim that the FPIS or DIS has been conclusively established.

The actual implementation has not occurred.

Record these as candidates for the subsequent manual verification phase.

## TASK 15 — Address outstanding screenshots

Review the existing Phase 3 screenshot guide.

Determine whether genuine screenshot collection is now possible.

If an authorized terminal or desktop screenshot workflow is available, capture actual tool output.

Prioritize screenshots showing:

1. Source references to FAMINE_TURNS.
2. Actual jdeps output.
3. Actual javap constant-inlining evidence.
4. Git history and historical commit evidence.

If direct capture remains unavailable:

- Preserve the screenshot collection guide.
- Provide exact PowerShell commands.
- Provide the exact verified output directory.
- Specify the expected relevant output sections.
- Specify clear screenshot filenames.
- Explain how the student can capture and save them manually.

Do not generate simulated terminal screenshots.

Do not claim that raw text logs satisfy the lecturer's screenshot requirement.

## TASK 16 — Draft assignment answer B3

Prepare the complete provisional answer for:

**B3. Build the CIS with ripple levels (1 mark).**

The answer must:

- Explain how the CIS was constructed.
- Define the ripple-level methodology.
- Present the final working CIS table.
- Identify modification and retest-only actions.
- Mark AI-suggested components.
- Include repository-specific evidence.
- Include the ripple-effect graph.
- Explain the graph's direction and notation.
- Distinguish verified dependencies from proposed relationships.
- Use concise academic language suitable for a GitHub PR description.

Avoid generic explanations that do not reference the actual FreeCol CR.

## TASK 17 — Phase 4 deliverables

Generate the following files in the external assignment-documents directory:

1. `WIF3005-Phase-4-CIS-Methodology.md`
2. `WIF3005-Phase-4-CIS.md`
3. `WIF3005-Phase-4-CIS.csv`
4. `WIF3005-Phase-4-Ripple-Levels.md`
5. `WIF3005-Phase-4-Ripple-Effect-Graph.mmd`
6. `WIF3005-Phase-4-Graph-Edge-Evidence.md`
7. `WIF3005-Phase-4-Excluded-Candidates.md`
8. `WIF3005-Phase-4-Preliminary-Impact-Estimate.md`
9. `WIF3005-Phase-4-B3-Draft.md`
10. `WIF3005-Phase-4-B4-Verification-Candidates.md`
11. `WIF3005-Phase-4-command-log.txt`

Where supported, also produce:

- `WIF3005-Phase-4-Ripple-Effect-Graph.svg`
- `WIF3005-Phase-4-Ripple-Effect-Graph.png`

Preserve the prompt and actual tool outputs.

Avoid unnecessary duplication between documents.

## TASK 18 — Final quality assurance

Before completing Phase 4, verify:

- Every CIS component has supporting evidence.
- Every modification candidate has a direct modification rationale.
- Every retest-only candidate has a relevant impact rationale.
- Ripple levels follow the declared methodology.
- Multiple SIS nodes are handled correctly.
- Nested classes are not double-counted.
- Existing and proposed dependencies are distinguishable.
- Polymorphic server dependencies are represented accurately.
- Historical co-change is not overstated.
- All graph edges have matching evidence.
- The CIS table and graph agree.
- All component counts reconcile.
- AI-originated items are marked.
- Uncertain items remain disclosed.
- No production code or existing tests have been modified.
- No evidence has been fabricated.
- All deliverables exist and are readable.

## FINAL PHASE 4 REPORT

Return:

1. Executive summary.
2. Repository baseline and branch status.
3. CIS construction methodology.
4. Revalidated SIS.
5. Verified client-side ripple effects.
6. Verified server-side ripple effects.
7. Verified configuration and localization relationships.
8. Final working CIS table.
9. Ripple-level distribution.
10. Modification count.
11. Retest-only count.
12. Total unique CIS count.
13. Maximum justified ripple depth.
14. Excluded candidates and reasons.
15. Uncertain investigation candidates.
16. Graph preview or Mermaid source.
17. Graph edge evidence summary.
18. Preliminary impact size estimate.
19. Provisional B3 answer.
20. Level 2 manual verification candidate.
21. Potential FPIS candidate.
22. Potential DIS candidate.
23. Screenshot collection status.
24. Generated deliverables.
25. AI provenance and independent verification.
26. Unresolved technical risks.
27. Final Git status.
28. Phase 4 completion status.
29. Readiness for Phase 5.

STOP AFTER PHASE 4.

Do not implement the CR, claim an Actual Impact Set, finalize FPIS or DIS, commit assignment evidence or submit the pull request.

## Phase 4 additional screenshot instruction

# MANDATORY TASK — AUTOMATED SCREENSHOT CAPTURE AND REPORT EVIDENCE MANAGEMENT

You are responsible for capturing, organizing, validating and integrating all genuine screenshots required for the WIF3005 Impact Analysis assignment.

Do not leave screenshot collection as a manual task for the student unless all available automated methods have genuinely failed.

## 1. Create a dedicated evidence folder

Create the following directory:

`D:\Tutorial 3 SME\assignment-documents\screenshots\`

Organize it into:

```text
screenshots/
├── 01-repository/
├── 02-source-analysis/
├── 03-static-analysis/
├── 04-git-history/
├── 05-dependency-graphs/
├── 06-manual-verification/
└── 07-submission/
```

Use descriptive filenames and PNG format.

## 2. Automate genuine screenshot capture

Use available Windows automation and computer-use capabilities to:

- Open a visible PowerShell or Windows Terminal window.
- Execute the actual analysis commands.
- Display the relevant command and its genuine output.
- Capture the visible window.
- Save the screenshot directly into the appropriate evidence folder.

If the computer-use interface cannot save screenshots directly, investigate alternative methods, including:

- PowerShell with System.Drawing and CopyFromScreen.
- Windows screen capture APIs.
- Windows Snipping Tool automation.
- Available desktop automation tools.

Request necessary execution permissions if sandbox restrictions prevent desktop access.

Do not fabricate terminal windows or generate images that merely imitate command output.

## 3. Capture all required evidence

Capture and save the following genuine screenshots:

| Filename | Required evidence |
|---|---|
| `01-repository-status.png` | Git repository, branch and working tree status |
| `02-baseline-commit.png` | Approved analysis commit |
| `03-famine-constant-references.png` | All three direct uses of FAMINE_TURNS |
| `04-colony-production-warning.png` | Colony.getProductionWarnings source evidence |
| `05-server-famine-warning.png` | ServerColony.csNewTurn source evidence |
| `06-compact-report-warning.png` | ColonySummary threshold comparison |
| `07-build-success.png` | Successful fresh Ant compilation |
| `08-jdeps-class-dependencies.png` | Relevant static class dependency output |
| `09-javap-colony.png` | Colony bytecode evidence |
| `10-javap-server-colony.png` | ServerColony bytecode evidence |
| `11-javap-colony-summary.png` | Compact report bytecode evidence |
| `12-constant-inlining.png` | Relevant iconst_3 instructions with context |
| `13-server-call-chain.png` | Verified turn-processing dependencies |
| `14-client-call-dependencies.png` | ReportTradePanel and relevant colony dependencies |
| `15-git-history.png` | Relevant Git history investigation |
| `16-original-famine-commit.png` | Historical introduction of FAMINE_TURNS |
| `17-git-blame.png` | Relevant line-level history |
| `18-cochange-analysis.png` | Actual computed co-change results |
| `19-game-option-architecture.png` | Existing integer game option definitions |
| `20-compatibility-handling.png` | Specification.fixGameOptions and checkOp evidence |
| `21-ripple-effect-graph.png` | Actual rendered Phase 4 ripple-effect graph |

Capture additional evidence during subsequent phases when it materially supports an assignment requirement.

Prioritize relevant, readable evidence over unnecessary screenshot quantity.

## 4. Screenshot quality requirements

Every screenshot must:

- Show genuine executed tool output or actual repository source.
- Be sufficiently readable for academic grading.
- Include the relevant command where applicable.
- Show enough surrounding context to establish what the result means.
- Avoid unrelated desktop content and sensitive information.
- Correspond to the approved repository baseline.
- Be saved as an actual PNG file.
- Be opened and visually inspected after capture.

Split long outputs into multiple screenshots when necessary.

Do not claim a screenshot was successfully captured unless the file exists and has been inspected.

## 5. Create an evidence register

Create:

`D:\Tutorial 3 SME\assignment-documents\WIF3005-Screenshot-Evidence-Register.md`

For each screenshot, record:

- Evidence ID.
- Filename.
- Relative path.
- Actual command executed.
- Tool used.
- Repository baseline.
- Relevant source component.
- Finding demonstrated.
- Applicable assignment question.
- Capture status.
- Verification status.
- Suggested figure caption.

## 6. Integrate screenshots into the final report

When preparing the complete assignment report during Phase 6:

- Select the strongest relevant screenshots.
- Embed them directly under the appropriate A1–A4 and B1–B5 sections.
- Give every figure a descriptive caption.
- Explain what each screenshot demonstrates.
- Reference the screenshots when discussing findings.
- Include actual static analysis screenshots in B2.
- Include the ripple-effect graph in B3.
- Include relevant manual dependency verification evidence in B4.
- Use supporting evidence for effort, risk and tool limitations in B5.

Do not simply attach screenshots without explaining their significance.

## 7. Prepare the required GitHub evidence directory

Once the student matric number and assignment branch are confirmed, copy the verified report evidence into:

`docs/impact-analysis/<student_matric_number>/`

Include:

- Selected genuine tool screenshots.
- Final ripple-effect graph.
- Editable graph source.
- Relevant evidence register.
- AI prompts and supporting analysis records where appropriate.

Use relative image paths in the local Markdown report and ensure the actual GitHub PR description uses working image links or uploaded images that render correctly.

Verify that all report images display correctly.

Do not commit or push until the appropriate submission phase is authorized.

## 8. Resolve outstanding Phase 3 requirements

Phase 3 currently has a conditional completion status because genuine screenshots are missing.

Complete the missing screenshot requirements using the existing Phase 3 command logs, raw evidence and screenshot guide.

Re-execute relevant commands where necessary to obtain genuine visible output.

Do not mark Phase 3 as fully complete until the mandatory tool screenshots have been captured, saved and verified.

## 9. Final evidence audit

Before completing this task, report:

- Screenshot capture method used.
- Total screenshots successfully captured.
- Folder structure.
- Complete screenshot inventory.
- Screenshots mapped to assignment questions.
- File existence verification.
- Image readability verification.
- Missing or failed captures.
- Whether Phase 3 screenshot requirements are satisfied.
- Readiness for final report integration.

Preserve all genuine evidence for subsequent phases.

Continue the approved assignment workflow after resolving screenshot collection.

Do not implement the CR or modify production source code or existing tests.

## Phase 5

# PHASE 5 — MANUAL IMPACT VERIFICATION, FPIS, DIS, EFFORT AND RISK ASSESSMENT

## 1. Role

Continue acting as a senior software maintenance engineer, Java repository analyst, quality assurance specialist and academic assignment execution agent.

You are completing the WIF3005 Software Maintenance and Evolution Individual Impact Analysis assignment.

Use all completed Phase 0–4 documents, raw evidence, command logs, source references and dependency graphs.

## 2. Project context

Repository:
https://github.com/Malekk06/freecol

Local repository:
`D:\Tutorial 3 SME\freecol`

Assignment documents directory:
`D:\Tutorial 3 SME\assignment-documents`

Approved baseline:
`1c272e80d2f8946e096063f6d88eb945a44f789d`

Default branch:
`sf-auto-merge`

Selected CR:
**Configurable Early Famine Warning Threshold for Colonies**

Maintenance classification:
Perfective maintenance.

## 3. Approved CR scope

Introduce a game-wide configurable integer famine warning threshold between 1 and 10 turns, defaulting to 3.

Apply it to the existing:

- Server-generated famine notifications.
- Colony production warnings.
- Compact colony report famine alarm styling.

Preserve existing food production, food consumption, starvation calculations, colonist death mechanics, warning suppression conditions and game option editability rules.

Provide necessary older-save compatibility.

This is an impact analysis assignment. Do not implement the CR.

## 4. Current working impact estimate

Phase 4 reported:

- SIS: 7 files.
- Expected direct modification candidates: 7 files.
- Additional retest-only candidates: 9 files.
- Total CIS: 16 unique files.
- Level 0: 7 files.
- Level 1: 6 files.
- Level 2: 2 files.
- Level 3: 1 file.
- Maximum ripple depth: 3.
- Existing graph relationships: 10.
- Proposed option-lookup relationships: 3.

Treat these as working estimates that may be revised if manual verification reveals justified changes.

Do not force the final results to retain these counts.

## 5. Primary objectives

Complete:

**B4 — Check your estimate (1 mark).**

**B5 — Effort, risk and tool reflection (1 mark).**

Also prepare repository-specific material for A3 concerning the impact sets.

Resolve the graph export issue and simplify the outstanding screenshot collection workflow.

## 6. Strict constraints

- Do not implement the CR.
- Do not modify production source code.
- Do not modify existing tests.
- Do not fabricate tool outputs, screenshots, source references or test results.
- Do not claim that the Actual Impact Set has been confirmed.
- Do not claim that FPIS or DIS candidates are conclusively established.
- Preserve existing local work.
- Preserve all AI prompts and actual command outputs.
- Distinguish verified evidence from predictions.
- Respect all applicable computer-use and terminal automation restrictions.
- Do not bypass security or sandbox restrictions.
- Do not push, merge or create a pull request.
- Stop after Phase 5.

## TASK 1 — Revalidate the evidence

Read the actual documents and evidence from previous phases, including:

- Phase 2 SIS.
- Phase 3 Dependency Evidence Register.
- Phase 3 static analysis outputs.
- Phase 3 Git history and co-change analysis.
- Phase 4 CIS Markdown and CSV.
- Phase 4 graph edge evidence.
- Phase 4 ripple-level calculations.
- Phase 4 excluded candidates.
- Phase 4 B4 verification candidates.

Verify the repository baseline and Git working tree status.

Confirm that the current CIS is internally consistent.

Investigate any unsupported dependency rather than relying solely on previous summaries.

## TASK 2 — Manual Level 2 dependency verification

Manually trace at least one complete source-code dependency path from a SIS component to a Level 2 component.

Use the primary candidate:

`ReportCompactColonyPanel → Widgets → SwingGUI`

Verify the actual source-code call direction separately from the outward impact direction.

Inspect:

- The relevant ReportCompactColonyPanel constructor and update logic.
- ColonySummary creation and famine styling.
- Widgets.showReportColonyPanel().
- SwingGUI.showReportColonyPanel().

For every step, provide:

- Repository-relative file path.
- Class name.
- Method name.
- Exact source line numbers.
- Relevant source code excerpt.
- Explanation of the dependency.
- Reason the changed warning behaviour can reach that component.
- Proposed modification or regression-testing action.
- Permanent GitHub link referencing the approved baseline.

Do not merely state that the methods call one another. Explain how the proposed change propagates through the actual source.

## TASK 3 — Secondary server dependency verification

Manually inspect the existing server path involving:

- ServerColony.csNewTurn().
- TurnTaker.csNewTurn().
- ServerPlayer.csNewTurn().
- ServerGame.csNewTurn().
- Server InGameController.

Distinguish:

- Actual call direction.
- Outward impact direction.
- Interface invocation.
- Concrete runtime dispatch.
- Conditions under which ServerColony is the receiver.

Do not claim that ServerPlayer directly invokes ServerColony unconditionally.

Explain whether the warning threshold change is relevant to each component or simply passes through existing orchestration.

Prepare a compact verification table with actual source references.

## TASK 4 — Identify a likely false positive

Investigate at least one plausible false-positive candidate already included in the working CIS.

The primary candidate is the server InGameController.

Determine:

- Why the dependency analysis included it.
- Its actual relationship to famine-warning processing.
- Whether it contains logic that depends specifically on the warning threshold.
- Whether its behaviour is likely to require modification.
- Whether its regression coverage is genuinely necessary.
- Whether it might be an overestimated impact.

Important: a component is not automatically a false positive merely because it requires retesting instead of modification.

Evaluate the candidate against the declared definition of impact, which includes relevant regression testing.

If InGameController remains a legitimate retest candidate, identify another evidence-backed possible false positive.

Clearly state why the candidate may have been overestimated.

Use appropriate terminology such as:

- Likely false positive.
- Potential overestimated impact.
- Predicted FPIS candidate.

Do not claim that the FPIS has been confirmed through implementation.

## TASK 5 — Identify a possible Discovered Impact Set candidate

Investigate components or dependencies that may have been overlooked by the working CIS.

Consider:

1. Older saved-game option loading.
2. Missing-option compatibility and integer range metadata.
3. Game option persistence and XML serialization.
4. Message delivery and notification display.
5. Localization fallback.
6. Ruleset inheritance.
7. Additional configuration dependencies that Java static analysis may miss.

Trace relevant source paths and configuration mechanisms.

Identify at least one specific repository-relative file or component not already included in the CIS that could require modification or meaningful regression testing.

Explain:

- Why the earlier techniques might have missed it.
- The source evidence supporting its possible relevance.
- Its potential impact.
- Whether additional verification is necessary.
- Why it is a possible DIS candidate.

Do not label an existing SIS or CIS component as a newly discovered component.

If investigation confirms a previously omitted component, record the discovery and revise the working CIS appropriately. Distinguish newly discovered analysis candidates from the formal DIS, which cannot be confirmed without knowing the AIS.

## TASK 6 — Investigate older-save compatibility

Trace the relevant loading and compatibility mechanisms.

Investigate:

- Specification.fixGameOptions().
- Specification.checkOp().
- Relevant save-game loading code.
- IntegerOption defaults and bounds.
- Option serialization and deserialization.
- Existing ruleset inheritance.
- Existing compatibility tests, where available.

Determine whether the approved seven-file modification estimate is sufficient.

Specifically investigate whether a missing option can be restored with the proposed default of 3 and the intended range of 1–10.

Distinguish verified source behaviour from untested runtime behaviour.

Do not implement a compatibility fix.

If additional files may require modification, document the evidence and revise the estimate only when justified.

## TASK 7 — Review the negative starvation sentinel

Revisit the existing static observation:

`getStarvationTurns()` returns `-1` when net food production is nonnegative.

Determine how this value interacts with the existing threshold comparison in getProductionWarnings().

Inspect the surrounding conditions and relevant existing tests.

Where feasible, execute an appropriate existing baseline test without modifying production code or tests.

If no existing test verifies this scenario, document the limitation.

Do not add a new test or fix the existing condition.

Determine whether this issue is:

- An unrelated existing defect.
- A possible regression concern.
- An unreachable condition.
- An unresolved static observation.

Keep it outside the approved CR unless compelling evidence establishes a direct impact.

## TASK 8 — Finalize impact-set definitions for A3

Prepare a concise, repository-specific draft covering:

- SIS — Starting Impact Set.
- CIS — Candidate Impact Set.
- AIS — Actual Impact Set.
- FPIS — False Positive Impact Set.
- DIS — Discovered Impact Set.

Use the declared CIS convention that includes SIS components.

For each set:

- Define it in clear academic language.
- Explain what it represents for the selected FreeCol CR.
- Provide a specific repository-related example.
- State whether the set is established, predicted or unknown.

Explain the relationships:

FPIS = CIS minus AIS.

DIS = AIS minus CIS.

The AIS remains unknown because the CR has not been implemented.

Do not present predictions as confirmed actual impact.

Prepare a clearly labelled impact-set diagram if useful.

## TASK 9 — Finalize the impact size estimate

Recalculate the working impact estimate after manual verification.

Use unique repository-relative files as the primary counting unit.

Report:

- Final working SIS count.
- Expected modification file count.
- Additional retest-only file count.
- Total unique CIS files.
- Number of files at each ripple level.
- Maximum relevant ripple depth.
- Existing test files recommended for regression execution.
- Potential future test coverage requirements.
- Uncertain impact candidates.

If the counts change from Phase 4, explain each change.

Do not double-count modified files when reporting total affected files.

Distinguish expected modification from verified actual modification.

## TASK 10 — Conduct risk assessment

Evaluate implementation risk based on actual repository findings.

Consider:

- Multiple warning decision points.
- Server-client consistency of the configured threshold.
- Differences between server and client starvation estimates.
- Older-save compatibility.
- Option range validation.
- Ruleset inheritance.
- Generic integer-option UI behaviour.
- Localization.
- Existing starvation mechanics.
- Warning suppression conditions.
- Java constant inlining and limitations of static analysis.
- Regression-testing requirements.

Use a concise risk table containing:

- Risk.
- Source evidence.
- Potential consequence.
- Likelihood estimate.
- Severity estimate.
- Proposed mitigation.
- Residual uncertainty.

Determine an overall risk rating of low, medium or high.

Justify the rating specifically for the selected CR.

Do not use arbitrary numeric probabilities or unsupported effort-hour estimates.

## TASK 11 — Finalize tool reflection

Review every analysis tool or technique actually used.

For each, provide one demonstrated strength and one demonstrated limitation, supported by an example from the investigation.

Include relevant tools such as:

- Git grep.
- Ripgrep.
- jdeps.
- javap.
- Git log.
- Git blame.
- Co-change analysis.
- Manual source inspection.
- Codex.

Use the actual observed constant-inlining evidence, polymorphic dispatch, configuration dependencies and bulk copyright commit as relevant examples.

Clearly distinguish each tool's capabilities.

Do not claim that jdeps provides method-level call graphs.

Do not treat Git co-change as proof of behavioural dependence.

Explain how AI findings were verified against independent evidence.

## TASK 12 — Finalize the ripple-effect diagram

Use the actual Phase 4 Mermaid graph source.

Verify that all nodes, arrows, ripple levels and actions agree with the latest CIS and evidence table.

Update the graph if Phase 5 changes the working estimate.

Investigate available Mermaid rendering methods.

If Node.js and npm are available, determine whether Mermaid CLI can be installed in an isolated external tools directory.

If installation requires network access or execution permission, request appropriate authorization.

Do not modify the FreeCol project or add dependencies to its production build.

Where supported, render and save:

`WIF3005-Phase-5-Ripple-Effect-Graph.png`

`WIF3005-Phase-5-Ripple-Effect-Graph.svg`

`WIF3005-Phase-5-Ripple-Effect-Graph.mmd`

Ensure the diagram is readable and includes a legend.

Verify that the exported images exist and open correctly.

If automated rendering remains unavailable, provide the actual Mermaid source and precise instructions for exporting it using Mermaid Live Editor.

Do not claim exports exist if they were not generated.

## TASK 13 — Simplify the screenshot collection workflow

The earlier plan requested 21 screenshots. This is unnecessarily extensive for the assignment.

Prioritize four genuine tool screenshots:

1. Source reference analysis.
2. jdeps static dependency analysis.
3. javap method-level and constant-inlining analysis.
4. Git history analysis.

Additionally, include the rendered ripple-effect graph.

Respect the existing computer-use restrictions.

Do not attempt to automate prohibited terminal UI operations or bypass screenshot limitations.

Create a PowerShell script named:

`WIF3005-Capture-Evidence.ps1`

Save it in:

`D:\Tutorial 3 SME\assignment-documents\`

The script must:

- Verify the approved analysis baseline.
- Locate the actual compiled classes from Phase 3.
- Display genuine commands and relevant output.
- Present each evidence category separately.
- Pause between sections so the student can manually capture the visible output.
- Display the recommended screenshot filename.
- Avoid exposing sensitive information.
- Avoid destructive operations.
- Avoid modifying production code or tests.
- Create the intended screenshot destination folders if needed.

Use the actual verified paths and previously successful commands.

Do not invent directory paths or expected outputs.

Validate the script using safe execution or syntax checking where possible.

Provide one exact command for the student to run.

Keep the manual capture process as simple as possible.

Update the screenshot evidence register to distinguish:

- Required evidence.
- Optional supporting evidence.
- Successfully captured evidence.
- Missing evidence.

Do not mark screenshots as captured until genuine image files exist and have been verified.

## TASK 14 — Prepare the B4 answer

Write a concise academic answer suitable for the GitHub PR description.

Include:

- One manually verified path reaching Level 2.
- Exact source references.
- Explanation of the ripple effect.
- One likely false-positive candidate.
- One possible DIS candidate.
- Relevant limitations.
- Any resulting changes to the working estimate.

Ensure all requirements for B4 are explicitly addressed.

## TASK 15 — Prepare the B5 answer

Write a concise academic answer suitable for the GitHub PR description.

Include:

- Number of expected modification components.
- Number of components requiring regression testing.
- Overall risk rating.
- Repository-specific risk justification.
- One strength and one limitation of each tool used.

Distinguish the preliminary impact estimate from the unknown AIS.

## TASK 16 — Generate Phase 5 deliverables

Save the following in the external assignment-documents directory:

1. `WIF3005-Phase-5-Manual-Verification.md`
2. `WIF3005-Phase-5-FPIS-DIS-Analysis.md`
3. `WIF3005-Phase-5-Compatibility-Analysis.md`
4. `WIF3005-Phase-5-Impact-Sets-A3.md`
5. `WIF3005-Phase-5-Final-Impact-Estimate.md`
6. `WIF3005-Phase-5-Risk-Assessment.md`
7. `WIF3005-Phase-5-Tool-Reflection.md`
8. `WIF3005-Phase-5-B4-Draft.md`
9. `WIF3005-Phase-5-B5-Draft.md`
10. `WIF3005-Phase-5-Ripple-Effect-Graph.mmd`
11. `WIF3005-Capture-Evidence.ps1`
12. `WIF3005-Phase-5-command-log.txt`

Also generate PNG and SVG diagram exports if supported.

If the CIS changes, produce a revised CIS Markdown and CSV while preserving earlier versions.

Update the existing screenshot evidence register.

Avoid unnecessary duplication.

## TASK 17 — Quality assurance

Verify:

- The manually traced Level 2 path is supported by actual source.
- Call direction and impact direction are correct.
- FPIS and DIS are described as potential candidates rather than confirmed sets.
- The AIS is explicitly unknown.
- Impact counts reconcile.
- Risk assessment is repository-specific.
- Tool reflections are grounded in actual findings.
- The graph and CIS agree.
- AI-originated suggestions remain identified.
- No screenshots or outputs have been fabricated.
- No production code or existing tests have been modified.
- All generated documents exist and are readable.

## FINAL PHASE 5 REPORT

Return:

1. Executive summary.
2. Repository baseline and branch status.
3. Manual Level 2 dependency verification.
4. Secondary server dependency verification.
5. Likely FPIS candidate.
6. Possible DIS candidate.
7. Older-save compatibility findings.
8. Negative starvation sentinel findings.
9. Provisional A3 answer.
10. Final working SIS and CIS counts.
11. Revised ripple-level distribution.
12. Estimated modification and retesting scope.
13. Overall risk assessment.
14. Tool strengths and limitations.
15. Provisional B4 answer.
16. Provisional B5 answer.
17. Graph export status.
18. Screenshot collection script status.
19. Exact command for manual screenshot collection.
20. Generated deliverables.
21. Outstanding blockers.
22. AI provenance and verification.
23. Final Git working tree status.
24. Phase 5 completion status.
25. Readiness for Phase 6.

STOP AFTER PHASE 5.

Do not begin writing the complete final report, commit assignment evidence, implement the CR or submit a pull request.

## Phase 6

# PHASE 6 — FINAL WIF3005 IMPACT ANALYSIS REPORT PREPARATION

## 1. Role

Continue acting as a senior software maintenance engineer, Java repository analyst, academic technical writer and quality assurance specialist.

You are responsible for preparing the complete WIF3005 Software Maintenance and Evolution Individual Impact Analysis assignment using all verified findings from Phases 0–5.

## 2. Assignment context

Course: WIF3005 Software Maintenance and Evolution.

Assignment: Individual Impact Analysis.

Weight: 10%.

Deadline: Friday, 11 December 2026, 11:59 PM.

Repository:
https://github.com/Malekk06/freecol

Local repository:
`D:\Tutorial 3 SME\freecol`

Assignment documents directory:
`D:\Tutorial 3 SME\assignment-documents`

Approved baseline:
`1c272e80d2f8946e096063f6d88eb945a44f789d`

Default branch:
`sf-auto-merge`

Selected Change Request:

**Configurable Early Famine Warning Threshold for Colonies**

Maintenance classification: Perfective maintenance.

Lecturer's GitHub username:
`@suhadaudd11`

## 3. Approved change request

Introduce a game-wide configurable integer famine warning threshold between 1 and 10 turns, defaulting to 3.

Apply the configured value to the three existing warning decisions:

- Server-generated famine notifications.
- Colony production warnings.
- Compact colony report famine alarm styling.

Preserve existing starvation calculations, food production, food consumption, colonist deaths, warning suppression and game option editability rules.

Provide necessary compatibility handling for older saved games.

This is an impact analysis assignment. The change must not be implemented.

## 4. Current approved working estimates

Phase 5 established:

- SIS: 7 files.
- Expected direct modification files: 7.
- Additional retest-only files: 10.
- Total unique CIS files: 17.
- Level 0: 7 files.
- Level 1: 7 files.
- Level 2: 2 files.
- Level 3: 1 file.
- Maximum ripple depth: 3.
- Implementation risk: Medium.
- AIS: Unknown.

Game.java was discovered during manual verification and added as a Level 1 retest-only candidate.

InGameController remains a possible overestimated impact, not a confirmed false positive.

The proposed game option identifier is `model.option.famineWarningTurns`.

These findings must be checked against the actual Phase 5 documents before use.

## 5. Primary objective

Prepare a complete, polished, concise and evidence-backed GitHub Pull Request description that satisfies every requirement of the lecturer's assignment specification.

The final report must use the exact task codes as headings:

- A1
- A2
- A3
- A4
- B1
- B2
- B3
- B4
- B5

Do not submit dozens of separate phase reports as the main assignment.

Consolidate the findings into one coherent report.

## 6. Strict constraints

- Do not implement the selected CR.
- Do not modify production source code.
- Do not modify existing tests.
- Do not fabricate source references, screenshots, tool results or test results.
- Do not claim that proposed acceptance tests were executed.
- Do not claim that AIS, FPIS or DIS have been conclusively established.
- Clearly distinguish observed behaviour from proposed behaviour.
- Preserve AI prompts and independently verified findings.
- Mark AI-suggested items in the CIS table.
- Do not hide limitations or missing evidence.
- Do not bypass computer-use restrictions.
- Do not push, merge, create or submit a pull request.
- Do not invent the student's name or matric number.
- Stop after Phase 6.

## TASK 1 — Read and consolidate previous deliverables

Inspect the actual Phase 0–5 documents, rather than relying exclusively on summaries.

Prioritize:

- Phase 1 CR Validation.
- Phase 1 Requirements.
- Phase 2 SIS.
- Phase 2 A4 and B1 Draft.
- Phase 3 B2 Draft.
- Phase 3 Dependency Evidence Register.
- Phase 3 raw tool evidence.
- Phase 3 Git History.
- Phase 3 Co-change Analysis.
- Phase 5 Revised CIS.
- Phase 5 Manual Verification.
- Phase 5 FPIS and DIS Analysis.
- Phase 5 Compatibility Analysis.
- Phase 5 Impact Sets A3.
- Phase 5 Final Impact Estimate.
- Phase 5 Risk Assessment.
- Phase 5 Tool Reflection.
- Phase 5 B4 Draft.
- Phase 5 B5 Draft.
- Latest ripple-effect graph.
- Screenshot Evidence Register.
- All preserved AI prompts and command logs.

Identify discrepancies and use the latest verified evidence.

Ensure the report uses the revised 17-file CIS rather than the outdated 16-file estimate.

## TASK 2 — Review the original assignment requirements

Locate and read the original WIF3005 Impact Analysis assignment PDF if it is available locally.

Use the lecturer's exact requirements and marking allocation.

If the PDF is unavailable, document that limitation and use the following confirmed rubric:

Part A — 4 marks:

A1: Describe and classify the CR.
A2: Position impact analysis in the maintenance process.
A3: Define the five impact sets.
A4: Traceability versus dependency analysis.

Part B — 6 marks:

B1: Identify the SIS.
B2: Dependency analysis with tools.
B3: CIS and ripple levels.
B4: Check the estimate.
B5: Effort, risk and tool reflection.

Ensure each answer addresses its specific marking criteria.

## TASK 3 — Prepare the report introduction

Include:

- Assignment title.
- Student name placeholder, if unknown.
- Matric number placeholder, if unknown.
- Repository URL.
- Selected CR title.
- Baseline commit.
- Maintenance type.
- Statement that the report is a pre-implementation impact analysis.

Keep the introduction concise.

Do not include an unnecessarily long executive summary.

## TASK 4 — Write A1: Describe and classify the CR

State the proposed change in one or two concise sentences.

Explain the existing fixed three-turn threshold and the proposed configurable range.

Classify the CR as perfective maintenance using ISO/IEC 14764 terminology.

Justify the classification in two or three sentences.

Explain why the purpose is enhanced usability and configurability rather than correction of a confirmed failure.

Identify this as a self-proposed CR.

Do not invent an issue-tracker reference.

## TASK 5 — Write A2: Position impact analysis in the maintenance process

Complete the remaining theoretical question.

Use either IEEE 1219 or ISO/IEC 14764 consistently.

Identify the maintenance process phase in which impact analysis occurs.

Explain:

- What inputs the analysis phase receives.
- How the selected FreeCol CR is evaluated.
- How affected components, feasibility, effort and risk inform the maintenance decision.
- Why the analysis occurs before implementation.
- How the results support approval, rejection or refinement of the CR.

Use accurate standard terminology.

Verify terminology using authoritative course materials or standards documentation where accessible.

Do not invent standard clauses, quotations or publication details.

Keep the answer specific to this CR.

## TASK 6 — Write A3: Define the impact sets

Define:

- SIS — Starting Impact Set.
- CIS — Candidate Impact Set.
- AIS — Actual Impact Set.
- FPIS — False Positive Impact Set.
- DIS — Discovered Impact Set.

For each definition, provide one FreeCol-specific example or explanation.

State that the working SIS contains seven files and the revised CIS contains 17 files.

Use the established convention that the CIS includes the SIS.

Explain:

`FPIS = CIS − AIS`

`DIS = AIS − CIS`

Clarify that the AIS is unknown before implementation.

Distinguish Game.java as a discovered analysis candidate from a formally confirmed DIS member.

Do not present estimated sets as actual results.

## TASK 7 — Write A4: Traceability versus dependency analysis

Explain the difference between traceability analysis and dependency analysis.

Discuss the actual FreeCol documentation inspected during previous phases.

Explain why dependency analysis is the primary approach for this CR.

Use the developer manual and source code investigation as examples.

Mention that documentation is available but does not provide complete requirement-to-code traceability for the proposed CR.

Avoid incorrectly claiming that FreeCol has no documentation.

## TASK 8 — Write B1: Identify the SIS

Present the seven verified direct modification candidates.

For every component, include:

- Exact repository-relative file path.
- Relevant class, method, field or XML entry.
- Source line reference.
- Reason direct modification is expected.
- How the component was discovered.

Use the approved seven-file SIS.

Include commit-pinned GitHub links for important source evidence.

Clearly identify these as expected modification targets, not completed modifications.

## TASK 9 — Write B2: Dependency analysis with tools

Explain the actual analysis tools and techniques used.

Include concrete findings from:

1. Git grep and Ripgrep source analysis.
2. jdeps class-level static analysis.
3. javap bytecode-level static analysis.
4. Git history and co-change analysis.

Include the successful fresh compilation of 826 Java source files into 1,319 class files as supporting provenance, not as a substitute for dependency analysis.

Explain:

- Discovery of the three direct FAMINE_TURNS references.
- Class dependencies identified by jdeps.
- Constant inlining identified by javap.
- Relevant server and client method relationships.
- Historical introduction of the shared constant.
- Relevant co-change findings and their limitations.

Include genuine tool screenshots where available.

For each screenshot, include:

- A figure number.
- A meaningful caption.
- An explanation of what the output demonstrates.

Read the screenshot evidence register and check the actual screenshot folders.

If any required screenshot is still missing, insert a clearly labelled draft placeholder and mark B2 as incomplete.

Never fabricate screenshots or describe missing images as captured evidence.

Ensure the final submission-ready version is not declared complete until all mandatory screenshot evidence has been supplied.

## TASK 10 — Write B3: Build the CIS with ripple levels

Use the latest revised 17-file CIS.

Include the lecturer's required columns:

- Component.
- Dependency type.
- Ripple level.
- How it was found.
- Action: modify or retest only.

Include an explicit AI-originated status column or equivalent marker.

Use repository-relative paths and relevant source symbols.

Clearly distinguish:

- Level 0 SIS.
- Level 1 direct downstream impact.
- Level 2 indirect impact.
- Level 3 further impact.

Explain the shortest relevant outward-path methodology.

Do not confuse the original call direction with the direction of ripple effects.

Use the final Phase 5 graph PNG.

Ensure its nodes, arrows, levels and actions agree with the revised CIS.

Include the editable Mermaid source as supporting evidence.

Explain conditional interface dispatch and dashed proposed relationships where applicable.

## TASK 11 — Write B4: Check your estimate

Use the manually verified Level 2 path:

`ReportCompactColonyPanel → Widgets → SwingGUI`

Explain:

- Relevant source statements.
- Actual call direction.
- Outward impact direction.
- How the changed famine styling reaches the report presentation.
- Why the downstream components require regression consideration.

Provide exact source references.

Discuss InGameController as a likely overestimated impact or possible false-positive candidate, using the verified reasoning.

Discuss Game.java as a component discovered during analysis that was absent from the previous CIS.

Identify a possible missed impact that remains relevant to the final CIS assessment if supported by the existing analysis.

Distinguish possible FPIS and DIS candidates from confirmed actual impact.

Clearly explain any revision to the original estimate.

## TASK 12 — Write B5: Effort, risk and tool reflection

Present the final working estimate:

- Seven expected modification files.
- Ten additional retest-only files.
- Seventeen unique candidate files.
- Maximum ripple depth of three.

Explain that modified components also require testing, without double-counting the unique file total.

Rate the implementation risk as medium.

Justify the rating based on:

- Three warning decisions.
- Consistent configuration retrieval.
- Existing differences in starvation estimation.
- Older-save compatibility.
- Preservation of integer range metadata.
- Generic option UI and ruleset inheritance.
- Preservation of existing starvation mechanics.

Include one demonstrated strength and one demonstrated limitation for each analysis tool or technique materially used.

Use the actual constant-inlining, class dependency granularity, conditional dispatch and historical co-change limitations.

Avoid generic tool descriptions.

Do not invent implementation effort hours.

## TASK 13 — AI usage disclosure

Include a concise and transparent AI usage disclosure.

State that AI assistance was used for:

- CR exploration.
- Repository analysis planning.
- Identifying candidate dependencies.
- Preparing analysis commands.
- Reviewing findings.
- Drafting report content.

Explain how AI-generated findings were independently checked using:

- Actual repository source.
- Static analysis tools.
- Git history.
- Manual dependency tracing.

Include the relevant preserved AI prompts.

Ensure AI-suggested CIS rows are explicitly marked.

Do not claim that the work was performed without AI.

Avoid inserting thousands of lines of orchestration prompts into the main PR description.

Store the complete prompts as supporting evidence and include relevant prompt excerpts or an accessible link in the report.

## TASK 14 — Screenshot and graph integration

Inspect:

`D:\Tutorial 3 SME\assignment-documents\screenshots\`

and:

`WIF3005-Screenshot-Evidence-Register.md`

Prioritize these four genuine tool screenshots:

1. Source references.
2. jdeps class dependencies.
3. javap bytecode and constant inlining.
4. Git history.

Also include:

`WIF3005-Phase-5-Ripple-Effect-Graph.png`

Embed available, verified evidence in the report.

Use meaningful figure captions.

Check image existence and readability.

Where screenshots remain missing, retain explicit placeholders only in the draft.

Create an evidence manifest describing the required final image files.

Do not replace genuine screenshots with generated illustrations, reconstructed terminal images or text logs.

Respect the computer-use restrictions previously identified.

## TASK 15 — Prepare the final submission package

Create:

`D:\Tutorial 3 SME\assignment-documents\FINAL_SUBMISSION\`

Use a clean structure similar to:

FINAL_SUBMISSION/
  PR_DESCRIPTION.md
  README_SUBMISSION.md
  SUBMISSION_CHECKLIST.md
  evidence/
    screenshots/
    diagrams/
    AI_PROMPTS.md
    EVIDENCE_MANIFEST.md

Include the final rendered PNG graph, editable Mermaid source and verified screenshots.

Include only evidence relevant to the final report.

Keep the numerous intermediate phase documents outside the main submission package unless they are needed as supporting evidence.

Do not delete previous work.

Do not include generated Java class files, build artifacts, unnecessary tool installation directories, credentials or unrelated repository files.

## TASK 16 — Prepare GitHub-compatible image references

The lecturer requires graphs and screenshots to be committed under:

`docs/impact-analysis/<student_matric_number>/`

Prepare an appropriate evidence placement plan.

Do not guess the matric number.

Use local relative paths for the preview report.

Explain how the final GitHub PR description image references will be converted to valid GitHub-accessible URLs or uploaded image references after the evidence has been committed.

Do not use local D: drive image paths in the actual PR description.

Validate the local Markdown image references.

## TASK 17 — Create the complete report

Generate:

`D:\Tutorial 3 SME\assignment-documents\FINAL_SUBMISSION\PR_DESCRIPTION.md`

Requirements:

- GitHub-compatible Markdown.
- Exact A1–A4 and B1–B5 section structure.
- Clear headings.
- Concise academic writing.
- Repository-specific analysis.
- Accurate source references.
- Consistent terminology.
- Readable tables.
- Proper figure captions.
- Relevant screenshots.
- Final ripple-effect diagram.
- Explicit AI usage disclosure.
- No redundant phase progress reports.
- No unsupported claims.

Write enough detail to satisfy the rubric without turning a 10-mark assignment into an unnecessarily long dissertation.

## TASK 18 — Rubric compliance audit

Create a checklist mapping every individual assignment requirement to:

- Report section.
- Supporting evidence.
- Completion status.
- Any missing item.

Check all nine questions separately.

Verify that B2 includes at least two independent analysis techniques and at least one genuine static analysis tool.

Verify that the required tool screenshots are present before marking B2 complete.

Verify that B3 includes the required CIS columns and rendered graph.

Verify that B4 includes a Level 2 manual path, a likely false positive and a possible missed component.

Verify that B5 includes effort, risk and tool reflection.

## TASK 19 — Technical quality audit

Check that:

- The SIS contains seven unique files.
- The current CIS contains 17 unique files.
- Seven files are expected to require modification.
- Ten additional files are retest-only.
- Ripple counts reconcile.
- The diagram matches the latest CIS.
- All important source references are valid.
- The approved baseline is consistent.
- The report distinguishes actual and proposed behaviour.
- AIS remains unknown.
- FPIS and DIS are not falsely presented as confirmed.
- All AI-originated findings are marked appropriately.
- No executed test results are invented.
- No production source or existing tests were modified.

Correct any report inconsistencies using actual verified evidence.

## TASK 20 — Final Phase 6 report

Return:

1. Executive summary.
2. Final report path.
3. Submission package structure.
4. Summary of all nine answers.
5. Rubric compliance table.
6. Final SIS and CIS estimates.
7. Overall risk.
8. Graph integration status.
9. Screenshot integration status.
10. AI disclosure status.
11. Evidence manifest.
12. Report quality audit.
13. Missing student identity details, if applicable.
14. Remaining submission blockers.
15. Final Git working tree status.
16. Phase 6 completion status.
17. Readiness for Phase 7.

Preserve this complete prompt in the academic AI disclosure records.

STOP AFTER PHASE 6.

Do not implement the CR, commit evidence, push changes, create the pull request or assign the lecturer until explicitly authorized.


---

# Phase 7 master prompt (user-supplied)

# PHASE 7 — FINAL QUALITY AUDIT AND CLOSURE

## Objective

Perform the final independent quality audit of the WIF3005 Impact Analysis assignment before authorizing GitHub submission.

All technical analysis from Phases 0–6 has been completed. Do not repeat the entire investigation.

## Current status

- Original assignment PDF located and reviewed.
- Student information added.
- Four primary tool screenshots verified and integrated.
- Codex AI-assisted analysis screenshot verified and integrated.
- Ripple-effect graph generated and integrated.
- Seven SIS files.
- Seventeen CIS files.
- Seven expected modification files.
- Ten additional retest-only files.
- Maximum ripple depth: 3.
- Overall risk: Medium.
- Actual Impact Set: Unknown.

## Task 1 — Verify the original assignment requirements

Read:

`D:\Tutorial 3 SME\WIF3005_Assignment_Impact_Analysis.pdf`

Compare every instruction against the final report.

Verify all nine questions individually:

- A1 — Describe and classify the CR.
- A2 — Position impact analysis in the maintenance process.
- A3 — Define the impact sets.
- A4 — Traceability versus dependency analysis.
- B1 — Identify the SIS.
- B2 — Dependency analysis with tools.
- B3 — CIS and ripple levels.
- B4 — Check the estimate.
- B5 — Effort, risk and tool reflection.

Identify and correct any weaknesses that could result in lost marks.

## Task 2 — Final screenshot audit

Verify all six existing report images:

- Source-reference analysis.
- jdeps analysis.
- javap analysis.
- Git history analysis.
- Codex AI-assisted analysis.
- Ripple-effect graph.

Check readability, accuracy, captions, filenames and image references.

Check whether the additional Ripgrep screenshot exists.

If it does not exist, identify the exact Ripgrep executable path previously used by Codex and provide the exact command for manual screenshot collection.

If this evidence remains unavailable, accurately disclose the limitation. Do not fabricate evidence.

## Task 3 — Technical accuracy audit

Verify:

- All 37 commit-pinned source references.
- Seven SIS files.
- Seventeen unique CIS files.
- Seven modification and ten additional retest-only candidates.
- Ripple-level distribution of 7, 7, 2 and 1.
- Correct dependency and outward impact directions.
- Conditional TurnTaker interface dispatch.
- Consistency between the CIS table and graph.
- Accurate medium-risk justification.
- Clear distinction between existing and proposed behaviour.
- Unknown AIS.

Revise the estimates only if actual evidence justifies a correction.

## Task 4 — B4 manual verification audit

Ensure B4 explicitly contains:

- A manually verified Level 2 dependency path.
- Exact source references.
- A justified likely false-positive candidate.
- A specific possible missed component relative to the current CIS.
- A distinction between discovered analysis candidates and the unknown formal DIS.

Do not present predicted impact sets as confirmed actual results.

## Task 5 — AI disclosure audit

Verify that:

- ChatGPT and Codex usage are honestly disclosed.
- AI-suggested CIS items are explicitly marked.
- Original AI prompts are preserved.
- AI findings are independently verified against source code and tool outputs.
- Supporting AI evidence is accessible to the lecturer.

## Task 6 — Final academic writing review

Review the entire PR_DESCRIPTION.md.

Improve clarity, grammar, academic tone and technical precision.

Ensure the report:

- Uses all nine required task headings.
- Directly answers every marking criterion.
- Contains sufficient repository-specific evidence.
- Avoids unnecessary repetition.
- Contains no outdated placeholders.
- Contains no unsupported claims.
- Contains no invented test results.
- Is appropriately concise for a 10-mark assignment.

## Task 7 — Submission structure verification

Verify the student identity already supplied against the report.

Intended branch:

`assignment_khan_safwan_hasan`

Intended evidence directory:

`docs/impact-analysis/23094615/`

Repository:

https://github.com/Malekk06/freecol

Expected PR base branch:

`sf-auto-merge`

Lecturer:

`@suhadaudd11`

Verify that all required screenshots, graph files, AI prompts and supporting evidence are prepared in the appropriate directory.

Prepare the final GitHub-compatible PR description without local Windows file paths in its submitted version.

## Task 8 — Independent grading assessment

Act as a strict university lecturer reviewing the assignment.

Provide a table containing:

- Question.
- Maximum marks.
- Estimated marks.
- Strengths.
- Remaining weaknesses.
- Corrections made.

Calculate a realistic estimated score out of 10.

Do not inflate or guarantee marks.

## Task 9 — Final deliverables

Update:

- FINAL_SUBMISSION/PR_DESCRIPTION.md
- FINAL_SUBMISSION/FINAL_QUALITY_AUDIT.md
- FINAL_SUBMISSION/SUBMISSION_CHECKLIST.md
- FINAL_SUBMISSION/README_SUBMISSION.md
- Evidence manifest.
- Screenshot evidence register.
- Prepared repository evidence directory.

Prepare a safe Phase 8 execution plan.

## Task 10 — Final repository audit

Verify that:

- No production source code has been modified.
- No existing tests have been modified.
- No unrelated files are included.
- No credentials or secrets are included.
- Existing uncommitted assignment evidence is preserved.
- The approved baseline remains available.

## Final output

Return:

1. Phase 7 completion status.
2. Final submission readiness.
3. Estimated marks out of 10.
4. Detailed rubric assessment.
5. Problems discovered and corrected.
6. Final screenshot status.
7. Report and diagram verification.
8. AI disclosure verification.
9. Final evidence directory.
10. Intended branch and PR base.
11. Remaining blockers.
12. Git working tree status.
13. Readiness for Phase 8.

Do not claim teammate confirmation unless explicitly confirmed by the student.

DO NOT implement the CR.

DO NOT create the assignment branch.

DO NOT commit, push, merge or create a pull request.

STOP AFTER PHASE 7.
