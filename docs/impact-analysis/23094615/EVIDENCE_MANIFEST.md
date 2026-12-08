# Evidence manifest

Approved repository baseline `1c272e80d2f8946e096063f6d88eb945a44f789d`.

| Item | Package path | Status | Purpose |
|---|---|---|---|
| Revised ripple graph | diagrams/ripple-effect-graph.png | Present, Phase 5 PNG visually inspected | Figure 6, B3 |
| Editable graph | diagrams/ripple-effect-graph.mmd | Present | Graph source |
| Source references | screenshots/03-famine-constant-references.png | Recaptured command and complete output inspected and matched to baseline search | B2 Figure 1 |
| jdeps class dependencies | screenshots/08-jdeps-class-dependencies.png | Inspected, command and output matched | B2 Figure 2 |
| javap inlining | screenshots/11-javap-colony-summary.png | Inspected, command and output matched | B2 Figure 3 |
| Git history | screenshots/15-git-history.png | Inspected, command and output matched | B2 Figure 4 |
| Ripgrep source search | screenshots/22-ripgrep-analysis.png | User-captured command and results visually inspected; results match baseline source search | B2 Figure 5 |
| Codex analysis | screenshots/23-codex-analysis.png | User-captured Phase 2 SIS analysis visually inspected; seventh row partially cropped | AI disclosure Figure 7 |
| AI prompts | AI_PROMPTS.md | Concise academic disclosure with verbatim excerpts from the original analysis prompts | Disclosure |

Five genuine tool-output images are embedded and their commands and outputs were checked. A sixth screenshot records Codex's Phase 2 analysis. The original screenshot filenames carry an extra `.png` extension; package copies use single extensions and have matching SHA-256 hashes. Raw source search, jdeps, javap, Git history and compilation outputs exist in the external Phase 3 evidence and command log.

The graph is a generated diagram, not a tool screenshot. Its PNG has been visually inspected. The source is the Phase 5 graph used for the 17-file CIS. The optional SVG exists outside this package; its XML parses, but an alternate rasterizer did not display Mermaid foreignObject labels.
