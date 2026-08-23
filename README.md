# iHungryBurgers — Maintainability Analysis & Refactoring

This repository documents a maintainability case study performed on the
**iHungryBurgers** Java Swing application.

The project was analyzed using **JDepend** and **SonarQube**, followed by
metric-driven cross-class refactoring to improve dependency structure,
separation of concerns, reuse, and code duplication.

## Tools Used

- Java / NetBeans
- Apache Ant
- JDepend 2.10
- SonarQube Community Build
- SonarScanner
- Classic Maintainability Index (supplementary analysis)

## Refactoring Approach

The refactoring decisions were based on measured maintainability problems
rather than arbitrary code changes.

Main concepts applied:

- Dependency Restructuring
- Separation of Concerns
- Single Responsibility Principle
- Delegation
- DRY (Don't Repeat Yourself)
- Reuse
- Generalization
- Inheritance
- Parameterization

## Main Refactoring Changes

### 1. Breaking the Circular Dependency
The original architecture contained a circular dependency between:

`model ↔ storage`

Persistence responsibilities were moved away from the model and coordinated
through `OrderController`.

**Result:** the targeted model-storage circular dependency was removed.

### 2. Centralized Validation
Repeated validation logic from UI classes was centralized in `Validate.java`.

Examples include:

- Customer name validation
- Integer validation
- Positive quantity validation

### 3. Business Logic Delegation
Order placement and update responsibilities were moved from Swing panels to
`OrderController`.

This reduced business responsibilities inside the presentation layer.

### 4. Generalization of Order Status Panels
Four highly duplicated panels:

- CancelledOrdersPanel
- DeliveredOrdersPanel
- PendingOrdersPanel
- PreparingOrdersPanel

were generalized using a reusable `OrderStatusPanel`.

The individual panels now contain only the status-specific configuration.

## Maintainability Index

Classic Maintainability Index was used as a supplementary indicator during
hotspot selection.

It supported the identification of problematic classes such as:

- PlaceOrderPanel
- UpdateOrderPanel
- SearchOrderPanel
- SearchCustomerPanel
- HomePanel

MI was not used as the primary measure of refactoring success because it does
not directly measure architectural improvements such as dependency direction,
responsibility distribution, or removal of circular dependencies.

## SonarQube Results

| Metric | Before | After |
|---|---:|---:|
| Maintainability Issues | 215 | 168 |
| Technical Debt | 2d 7h | 2d 2h |
| Debt Ratio | 1.7% | 1.5% |
| Cyclomatic Complexity | 287 | 274 |
| Duplication | 29.7% | 14.7% |
| Duplicated Lines | 1,043 | 461 |
| Duplicated Blocks | 87 | 33 |
| Duplicated Files | 12 | 8 |

## JDepend Result

The targeted circular dependency between the `model` and `storage` packages
was removed after refactoring.

## Branches

- `before-refactoring` — original version before maintenance work
- `main` — final refactored version

Use GitHub's branch comparison to inspect the exact code changes between the
original and refactored versions.

## Project Purpose

This work demonstrates how static analysis metrics can be used to identify
maintenance risks, guide refactoring decisions, and verify the effects of
cross-class and architectural refactoring.
