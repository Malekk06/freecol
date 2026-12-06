# AI usage and prompt evidence

ChatGPT and Codex assisted with planning, repository analysis, report drafting and verification for this individual impact analysis. The excerpts below are copied from the actual prompts used during the work; they represent the main analysis stages, rather than every instruction in the original conversations. The selected change was analysed before implementation.

## Change request selection and scope

> **Configurable Early Famine Warning Threshold for Colonies**
>
> The proposed change replaces the existing fixed three-turn famine warning threshold with a configurable game option between 1 and 10 turns, retaining three turns as the default.

> Establish a precise, technically justified, repository-backed change request with a controlled scope suitable for the 10-mark impact analysis assignment.

## Starting Impact Set

> Build the formal Starting Impact Set for the selected CR.
>
> Use a consistent primary counting granularity of repository-relative files, with methods, fields and XML entries listed within each file.

> Independently verify all previous AI-generated findings.

## Dependency analysis

> Execute genuine jdeps analysis against freshly compiled classes or the verified JAR.
>
> Where supported, perform class-level verbose dependency analysis.

> Separate inbound dependencies from outbound dependencies.
>
> Inspect surrounding source code to eliminate irrelevant results.

## Candidate Impact Set and ripple effects

> Define the exact methodology for constructing the Candidate Impact Set.
>
> Use repository-relative files as the primary counting granularity.

> For every component reachable through multiple verified paths, use the shortest relevant outward impact path for its primary ripple level.

> Clearly define whether the CIS includes the SIS in its total. Use this convention consistently in the tables, graph, effort estimate and report.

## Manual verification

> Manually trace at least one complete source-code dependency path from a SIS component to a Level 2 component.
>
> Verify the actual source-code call direction separately from the outward impact direction.

> Do not claim that ServerPlayer directly invokes ServerColony unconditionally.

## Independent checking and limitations

AI suggestions were treated as hypotheses. Findings were checked against commit-pinned FreeCol source, actual Git and Ripgrep searches, compiled-class `jdeps` and `javap` output, Git history, and manual tracing. The report identifies AI-suggested CIS entries and distinguishes source-backed relationships from proposed or conditional links. Screenshots document representative tool output and the AI-assisted analysis.

The reported impact sets and risks are estimates for a proposed change; the actual impact set is unknown. No implementation or proposed feature-test result is claimed. The original full prompt record is retained locally, while this document publishes the concise excerpts relevant to the analysis.
