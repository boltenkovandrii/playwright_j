# Test guidelines

## Test purpose

- Test meaningful user workflows.
- Keep tests aligned with the corresponding scenario document.
- Prefer observable business outcomes over internal implementation details.
- Avoid duplicating coverage without a clear reason.
- Do not add tests only to increase the test count.

## Test classes

- Put tests in `src/test/java/com/prestashop/test/tests`.
- Extend `com.prestashop.test.base.BaseTest`.
- Use `@Tag("regression")` for the default suite.
- Exclude `WIP` tests from the default run.
- Use `@DisplayName` with the scenario identifier.
- Keep test methods focused on the user journey.
- Put UI interactions in Page Objects or components, not in test methods.

## Page Objects

- Put Page Objects in `src/test/java/com/prestashop/test/pages`.
- Put reusable UI fragments in `src/test/java/com/prestashop/test/components`.
- Define stable locators as `private final Locator` fields.
- Initialise them in the constructor.
- Use method-local locators for genuinely dynamic elements.
- Use `verifyLoaded()` to verify that the expected page is loaded
  when this is useful.
- Use `checkStructure()` to verify important page structure when
  this is useful.
- Follow the conventions of nearby Page Objects.
- Do not add verification methods as empty ceremony.

## Reusable components

- Check existing components before adding new UI abstractions.
- Ask the user before creating a new component.
- Keep shared component behaviour independent of one specific page.
- Do not move page-specific behaviour into a component without a
  clear reuse requirement.

## UI interactions

Use the user-facing UI path first.

If an interaction fails:
1. Inspect the current page and locator.
2. Check visibility, enabled state, overlays, and viewport position.
3. Check whether a menu, tab, or other control must be opened first.
4. Check whether the selected locator points to the actual interactive element.
5. Check the required waiting condition.
6. Record the result before considering a workaround.

Direct navigation and JavaScript interaction are last resorts.
Explain why user-facing interaction cannot work and get user approval
before adding such a workaround.

## Mobile profiles

Do not assume that an element is unavailable because it is not
visible in the initial mobile viewport.

Investigate:
- Mobile navigation.
- Expandable menu sections.
- Tabs.
- Overflow menus.
- Scrolling.
- Responsive layout.
- Alternative controls.
- Overlays.

Use `@DisabledOnProfiles` only when the workflow is genuinely
unavailable or unsuitable for the profile after investigation.

Get user approval before adding a profile restriction.

Document the reason in the scenario under `Profiles restrictions`.

## Assertions

- Assert observable behaviour.
- Use assertions that verify the purpose of the scenario.
- Avoid assertions that only repeat locator existence checks
  without adding useful coverage.
- Do not weaken assertions to make tests pass.
- Do not silently remove failing checks.
- Do not use retry success to hide an initial failure.

## Test data and state

- Use unique test data.
- Prefer recognisable values with a `QA_SCENARIO_` prefix.
- Use randomized email addresses where needed.
- Do not depend on data created by another test unless the dependency
  is explicitly managed.
- Respect parallel execution and shared-state restrictions.
- Clean up only data created by the test.
- Restore modified settings when required by the scenario.
- Do not reset the application or database unless explicitly permitted.

## Test execution

- Use the Gradle Wrapper.
- Run relevant tests and `qualityCheck` when needed.
- Ask for approval before executing commands other than running tests and `qualityCheck` with the Gradle Wrapper.
- Report the exact command and result.
- Check desktop and vertical mobile behaviour when applicable.
- Report skipped, blocked, and unexecuted tests accurately.

## Diagnostics

Use available:
- Allure results.
- Screenshots.
- Videos.
- Playwright traces.
- Browser console messages.
- Network requests.
- Gradle output.

Separate application defects, automation defects, environment
problems, and inconclusive results.