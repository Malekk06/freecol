# JaCoCo coverage

Run `ant -noinput -buildfile build.xml test-coverage` with Java 11 and Ant. On Windows, use Ant 1.10.16 or newer so cleanup can recognize junctions. The task uses the bundled JaCoCo Ant JAR and runs the same discovered, headless tests as `testall`, including its temporary exclusions. It returns a failing exit code on test or coverage-report errors. The task refuses `-Dskip.dist.test` and fails if the JUnit reports show no executed tests, because an empty or skipped run cannot produce meaningful coverage.

The task creates `build/jacoco.exec`, `build/coverage/index.html`, and `build/coverage/jacoco.xml`; JUnit reports are written to `build/report/`. It deletes these generated outputs and `build/jacoco-work/` at the start of each run, so do not keep personal files there. Cleanup does not follow symbolic links or junctions, and refuses a linked `build` directory. Existing normal compiled classes in `build/net` are not cleaned.

Coverage compiles fresh production classes in `build/jacoco-work/classes`, copies them to a production-only report inventory, then compiles tests into the runtime tree. It checks the production files still match before testing; test helpers and dependencies are not counted in the report. This target requires its isolated build directory and does not support overriding `freecol.build.dir` to a different directory. The existing Cobertura target is separate.

When an excluded test is fixed, update the shared `test.selection` patternset in `build.xml` so the ordinary and coverage targets remain consistent. Record test selection, versions and commit alongside reports before comparing coverage across changes. See `test/lib/jacoco-licenses/README.md` for the dependency version, checksum and license information.

Repeated local runs of the same test cases have produced different coverage counts, especially in server AI and mission code. The cause is not yet confirmed. Keep run-level reports and compare repeated measurements before interpreting small changes as coverage gains.

GitHub Actions runs `test-coverage` for pushes and pull requests targeting `sf-auto-merge`. Open the workflow run's **Artifacts** section and download `jacoco-coverage`; extract it and open `index.html` locally. The complete artifact includes `jacoco.xml` and the supporting HTML files. The existing `test-reports` artifact contains the JUnit reports. A failed test step may still upload partial reports for diagnosis; its coverage summary is marked diagnostic, not a successful measurement.

The CI summary reports overall production, the primary client `InGameController` class, the client GUI package and subpackages, and the common model package and subpackages. It sums covered and missed counters within each scope. The official before measurement is taken after the team's Phase 2 merges, and the after measurement after Members 6–8 merge; keep the commit, environment, test selection, scope and repeated-run variability with each comparison.

The bundled JUnit 4.12 setup lacked Hamcrest during a local annotation-based skipped-test probe, so end-to-end JUnit 4 `@Ignore` behavior has not been validated. A zero-test suite and the `skip.dist.test` property are rejected by the coverage target. Existing test logs have also shown background AWT exceptions despite passing JUnit assertions; investigate those independently of coverage results.
