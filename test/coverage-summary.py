"""Write a GitHub Actions summary from JaCoCo's XML report."""

import os
from pathlib import Path
import sys
import xml.etree.ElementTree as ET


def counters(nodes, kind):
    covered = missed = 0
    for node in nodes:
        counter = node.find(f"counter[@type='{kind}']")
        if counter is not None:
            covered += int(counter.attrib["covered"])
            missed += int(counter.attrib["missed"])
    total = covered + missed
    return f"{covered}/{total} ({100 * covered / total:.2f}%)" if total else "N/A"


def main():
    outcome = os.environ.get("COVERAGE_OUTCOME", "unknown")
    summary = Path(os.environ["GITHUB_STEP_SUMMARY"])
    report = Path("build/coverage/jacoco.xml")
    with summary.open("a", encoding="utf-8") as output:
        output.write("## JaCoCo coverage\n\n")
        if outcome != "success":
            output.write("**Diagnostic only:** the coverage test step did not succeed.\n\n")
        try:
            root = ET.parse(report).getroot()
            if root.tag != "report" or any(root.find(f"counter[@type='{kind}']") is None for kind in ("LINE", "BRANCH")):
                raise ValueError("Overall line or branch counters are missing")
            controller = root.findall("./package/class[@name='net/sf/freecol/client/control/InGameController']")
            if len(controller) != 1:
                raise ValueError("Client InGameController is missing or duplicated")
            packages = root.findall("package")
            scopes = [
                ("Overall production", [root]),
                ("Client InGameController (primary class)", controller),
                ("Client GUI and subpackages", [p for p in packages if p.get("name") == "net/sf/freecol/client/gui" or p.get("name", "").startswith("net/sf/freecol/client/gui/")]),
                ("Common model and subpackages", [p for p in packages if p.get("name") == "net/sf/freecol/common/model" or p.get("name", "").startswith("net/sf/freecol/common/model/")]),
            ]
            if any(not nodes for _, nodes in scopes):
                raise ValueError("A requested coverage scope is missing")
            output.write("| Scope | Lines covered / total | Branches covered / total |\n")
            output.write("| --- | ---: | ---: |\n")
            for label, nodes in scopes:
                output.write(f"| {label} | {counters(nodes, 'LINE')} | {counters(nodes, 'BRANCH')} |\n")
        except (OSError, ET.ParseError, KeyError, ValueError) as exc:
            output.write(f"Coverage summary unavailable: {exc}\n")
            return 1 if outcome == "success" else 0
    return 0


if __name__ == "__main__":
    sys.exit(main())
