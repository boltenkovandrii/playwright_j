# Scenario guidelines

## Purpose

Scenarios describe meaningful business workflows that the UI
automation suite can verify.

They should be clear, realistic, observable, and suitable for
automation through the user interface.

## One scenario, one responsibility

A scenario must have one clear business responsibility.

A scenario may contain many steps, pages, and user roles when they form one coherent user journey.

Consider splitting a scenario when it contains:
- Independent business objectives.
- Tasks that can be performed and verified separately.
- Unrelated workflows grouped only because they belong to the same application area.
- Separate configuration or maintenance tasks that are not part of the main user journey.
- Different preconditions or cleanup requirements that make the scenario difficult to understand or execute as one workflow.

Different user roles, pages, state changes, or expected results do not automatically require separate scenarios.

Do not create a separate scenario for every small UI operation or page structure check.

### Examples

**Keep as one scenario:**
- A customer submits a message through Contact Us.
- A back-office user opens the resulting thread and replies to the customer.

These steps form one end-to-end customer service workflow.

**Consider a separate scenario:**
- Editing and restoring the default customer service reply message.

This is an independent configuration task.

**Keep related structure checks together:**
- Several top-level back-office pages can be checked in one scenario when the purpose is to verify their availability and basic structure.
- Sub-page structure checks do not normally need separate scenarios or tests. Include them in a related workflow when useful.

Split scenarios only when the separation provides a clear benefit to test design, execution, maintenance, or reporting.

## AUT exploration

Explore the running local PrestaShop application before documenting
a workflow whenever possible.

Use Playwright MCP to:
- Navigate through the workflow.
- Inspect the relevant pages and controls.
- Perform important actions.
- Observe the resulting application state.
- Trigger validation where relevant.
- Verify important expected results.

Do not assume that documentation or existing tests describe
the current AUT behaviour.

If the full workflow cannot be explored:
- Document only what was verified.
- Mark unverified steps clearly.
- Explain why the workflow could not be completed.
- Do not present assumptions as observed behaviour.

## Evidence status

Use these statuses in investigation notes and reports:

- **Explored:** Relevant pages and controls were inspected.
- **Partially explored:** Some workflow steps were inspected.
- **Executed:** Important actions were performed and results observed.
- **Unverified:** Behaviour could not be confirmed.

Opening a page is not the same as executing a workflow.

## Scenario content

Follow the existing repository format.

Where appropriate, include:
- Scenario ID and title.
- Purpose and business objective.
- Preconditions.
- Required test data.
- Numbered user actions.
- Observable expected results.
- Cleanup requirements.
- Profiles restrictions, when applicable.

Use concise English and present tense.

## Actions and expected results

- Describe actions in the order a user performs them.
- Use clear and specific control names.
- Describe results that a user or test can observe.
- Avoid vague results such as "the operation succeeds".
- Avoid internal implementation details.
- Do not describe an expected result that has not been observed
  or specified by an authoritative requirement.
- Mark uncertain behaviour as unverified.

## Test data

Use unique, recognisable data.

Prefer a `QA_SCENARIO_` prefix and randomized email addresses.

Do not expose real passwords, access tokens, session cookies, API keys, or personal data in review findings, reports, logs, or documentation.

Explicitly defined demo credentials used by the test framework, such as credentials in TestData.java, are permitted. Do not treat them as secrets if they are intended for the local demo environment.

Do not copy credentials from environment files, configuration secrets, or external services into review output.

If the origin or purpose of a credential is unclear, report it as a potential security concern. Do not reproduce its value.

## State management

Specify whether the scenario:
- Retains created data.
- Removes test-created data.
- Restores modified settings.
- Uses shared application state.
- Requires exclusive execution or isolation.

Do not assume that database reset or broad cleanup is safe.

When cleanup is unclear, document the uncertainty.

## Mobile profiles

Do not mark a scenario as unsupported on mobile only because
a control is not visible initially.

Check mobile navigation, menus, tabs, scrolling, overflow controls,
and alternative UI paths.

Use profile restrictions only when the workflow is genuinely
unavailable or unsuitable after investigation.

Explain the reason under `Profiles restrictions`.

## Scenario review

Check:
- Business purpose.
- Scope and responsibility.
- Preconditions.
- User actions.
- Expected results.
- Test data.
- State changes and cleanup.
- Duplicated coverage.
- Feasibility through the UI.
- Evidence and unverified behaviour.