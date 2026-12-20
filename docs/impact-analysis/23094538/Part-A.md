## Part A – Theory

### A1 – Change Request and Maintenance Type

Change Request: Fix incorrect copying of GoldTradeItem and GoodsTradeItem.

Both classes use ColonyTradeItem.class in their copyIn() methods instead of their own class types. This may cause the copying process to fail.

This is corrective maintenance because the purpose is to fix an existing defect in the system.

### A2 – Maintenance Process

Impact analysis is carried out during the analysis phase of the software maintenance process.

It helps identify which components may be affected, estimate the effort needed and decide which parts of the system should be tested before implementing the change.

### A3 – Impact Sets

- SIS: The initial components identified for modification, which are GoldTradeItem and GoodsTradeItem.
- CIS: Components that may be affected, such as NativeTradeItem, DiplomaticTrade and NegotiationDialog.
- AIS: Components that are actually changed after implementing the CR.
- DIS: Additional affected components discovered during implementation that were not included in the CIS.
- FPIS: Components predicted to be affected but later found not to be affected.

NativeTrade is a possible missed impact found during manual analysis. The actual AIS, DIS and FPIS cannot be confirmed yet because the change has not been implemented.

### A4 – Traceability and Dependency Analysis

Traceability analysis identifies relationships between software requirements, design, source code and test cases.

Dependency analysis focuses on relationships between software components, such as method calls and inheritance.

For my CR, dependency analysis is more suitable because the problem is related to the copyIn() methods and their relationships with other Java classes.