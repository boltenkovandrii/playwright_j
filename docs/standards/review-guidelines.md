# Review guidelines

## Review objective

Find defects and risks that affect correctness, reliability,
maintainability, or scenario coverage.

Do not report personal style preferences as defects.

Do not invent findings to make a review appear more thorough.

## Review evidence

Read the current files during the review.

Use evidence from:
- Current source files.
- Current scenario documents.
- Current configuration.
- Test output and artifacts supplied for the task.
- AUT observations when browser access is available.

Do not claim that tests passed or that the AUT behaves in a certain
way without supporting evidence.

Mark findings that need runtime verification.

## Scenario review

Check:
- One clear business responsibility.
- Realistic and automatable workflow.
- Clear preconditions and user role.
- Complete and ordered actions.
- Observable expected results.
- Appropriate test data.
- State management and cleanup.
- Duplicate or overlapping scenarios.
- Missing important negative paths.
- Unsupported assumptions.
- Unverified behaviour.

## Automation review

Check:
- Alignment with the scenario.
- Page Object Model usage.
- Stable locator fields initialised in constructors.
- Appropriate `verifyLoaded()` and `checkStructure()` methods for Page Objects.
- Correct ownership of reusable UI components.
- Any new reusable component has documented user approval. If approval cannot be confirmed, flag it for review.
- UI interactions are in Page Objects or components.
- No unnecessary one-line helper methods.
- No excessive method chaining.
- User-facing UI interaction is used.
- Direct URL navigation and JavaScript workarounds are justified.
- Mobile restrictions are supported by investigation.
- Assertions verify meaningful outcomes.
- Test data and cleanup are safe.
- Parallel execution does not create shared-state conflicts.

## Severity

Use these severity levels:

- **Critical:** A serious defect that can cause data loss, security
  exposure, or a major failure of the test system.
- **High:** A major functional defect or a failure of important
  business coverage.
- **Medium:** A defect that reduces reliability, coverage, or
  maintainability in a meaningful way.
- **Low:** A minor defect or a focused improvement with limited impact.

## Finding format

For each finding, provide:

1. Severity.
2. File and relevant method or section.
3. Evidence.
4. Impact.
5. Recommended correction.

Do not report the same root cause multiple times.

Separate confirmed defects from:
- Likely defects.
- Design risks.
- Runtime verification needs.
- Optional improvements.

## Review scope

Review only files relevant to the request.

Do not expand the review into unrelated architecture or style changes.

If no significant issues are found, say so.

## Reviewer restrictions

The reviewer is read-only.

It is allowed to:
- Read files.
- Analyze code and configuration.
- Generate suggested corrections.
- Run tests with the Gradle Wrapper.
- Run quality checks with the Gradle Wrapper.

It must not:
- Edit files.
- Execute shell commands.
- Change configuration.
- Stage or commit files.
- Implement suggested corrections.