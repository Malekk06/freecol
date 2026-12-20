# Fix incorrect copying of GoldTradeItem and GoodsTradeItem

Name: Li Yijie
Matric Number: 23094538
Project: FreeCol
Baseline Commit: 77e30b703

## Part A – Theory

### A1 – Change Request and Maintenance Type

The copyIn() methods in GoldTradeItem and GoodsTradeItem incorrectly use ColonyTradeItem.class instead of their own class types. This may cause the copying process to fail.

This is corrective maintenance because the purpose is to fix an existing defect in the system.

### A2 – Maintenance Process

Impact analysis is carried out during the analysis phase of the software maintenance process.

It helps identify affected components, estimate the effort needed and decide which parts of the system should be tested before implementing the change.

### A3 – Impact Sets

* SIS: The initial components identified for modification, which are GoldTradeItem and GoodsTradeItem.
* CIS: Components that may be affected, such as NativeTradeItem, DiplomaticTrade and NegotiationDialog.
* AIS: Components that are actually changed after implementing the CR.
* DIS: Additional affected components discovered during implementation that were not included in the CIS.
* FPIS: Components predicted to be affected but later found not to be affected.

NativeTrade is a possible missed impact found during manual analysis. The actual AIS, DIS and FPIS cannot be confirmed yet because the change has not been implemented.

### A4 – Traceability and Dependency Analysis

Traceability analysis identifies relationships between requirements, design, source code and test cases.

Dependency analysis focuses on relationships between software components, such as method calls and inheritance.

For my CR, dependency analysis is more suitable because the problem is related to the copyIn() methods and their relationships with other Java classes.

## Part B – Practical Impact Analysis

### B1 – Starting Impact Set (SIS)

The SIS contains two classes:

* GoldTradeItem.java – copyIn(), lines 127–132.
* GoodsTradeItem.java – copyIn(), lines 181–193.

Both classes are located in src/net/sf/freecol/common/model/.

These two classes need to be modified because they use the wrong class type in their copyInCast() method calls.

Evidence: B1-SIS.png

### B2 – Tools Used

Tool 1: Git grep (Static Analysis)

I used git grep to search for GoldTradeItem, GoodsTradeItem and copyIn() in the source code. This helped me identify related classes, method calls and inheritance relationships.

Tool 2: Git History

I used git log and git show to check previous changes. Commit 7a6f8f7d2 shows that GoldTradeItem, GoodsTradeItem and several related classes were modified together in the past.

This helped me identify additional components to review, although historical co-changes do not necessarily mean that all these components are affected by the current CR.

Evidence:

* B2-Source-Analysis.png
* B2-Git-History.png
* B2-Additional-Evidence.png
* B2-Co-Change.png

### B3 – Candidate Impact Set (CIS)

|Component|Dependency Type|Ripple Level|Found By|Action|
|-|-|-|-|-|
|GoldTradeItem|SIS|0|Source code|Modify|
|GoodsTradeItem|SIS|0|Source code|Modify|
|TradeItem|Inheritance|1|Source code, Git history|Retest|
|FreeColObject|Method call|1|Source code, Git history|Retest|
|Goods|Method call|1|Source code, Git history|Retest|
|NativeTradeItem|Inheritance|1|Source code|Retest|
|DiplomaticTrade|Data dependency|1|Source code, Git history|Retest|
|InGameController|Object creation|1|Source code|Retest|
|EuropeanAIPlayer|Object usage|1|Source code|Retest|
|NegotiationDialog|Object usage|1|Source code|Retest|
|Game|Indirect dependency|2|Source code, Git history|Check and retest|

I identified these components by searching the source code and checking previous Git commits, with assistance from ChatGPT. The relationships were checked against the command results. Further testing is needed to confirm the actual impacts.

Ripple-effect diagram: B3-Ripple-Effect.jpg

Evidence: B3-Dependency-Verification.png

### B4 – Manual Impact Verification

I manually checked the following dependency path:

GoodsTradeItem → TradeItem → Game

GoodsTradeItem calls super.copyIn() at line 183 after a successful cast. TradeItem then uses Game.updateRef() at lines 248–249 to update object references.

This shows a Level 2 dependency, but it does not prove that Game needs to be modified.

I also found that NativeTradeItem calls the copyIn() method of GoodsTradeItem through inheritance.

Possible false positive:

FreeColObject was identified because it provides the copyInCast() method. However, the helper appears to be working correctly and may not require any changes.

Possible missed impact:

NativeTrade was not included in my original CIS. It uses Game.update() to update trade items at lines 504–506, so it should also be considered for testing.

Evidence:

* B4-Manual-Verification.png
* B4-Ripple-Verification.png

### B5 – Effort and Risk Estimation

* Components to modify: 2
* Original additional components to review or retest: 9
* Additional candidate found during manual verification: 1
* Total additional components to review or retest: 10
* Estimated development effort: Low
* Estimated risk: Medium

The modification should be small because only the incorrect casting in GoldTradeItem and GoodsTradeItem needs to be corrected. However, testing is needed because other trading components may depend on these methods.

Git grep helped me find references in the source code, while Git history helped me find classes that were changed together in the past. Neither method can fully confirm the actual runtime impact without testing.

## AI Usage Declaration

AI Tool: ChatGPT

I used ChatGPT to help identify potential dependencies, prepare Git commands, organize the CIS table, generate the PlantUML diagram and draft the written answers.

The AI-assisted candidate suggestions were checked against the source-code and Git history results obtained from my local repository. No runtime testing or implementation of the proposed change was carried out.

## Evidence Location

docs/impact-analysis/23094538/

