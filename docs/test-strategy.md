# Test Strategy

## 1. Purpose

This project demonstrates a maintainable Java and Playwright UI automation suite for the PrestaShop demo application.

The suite focuses on important storefront and back-office user workflows. It is not intended to provide complete PrestaShop coverage.

The strategy aims to show how the team selects valuable UI checks, controls test data, limits shared-state conflicts, and diagnoses failures.

## 2. Scope

### In scope

- Storefront navigation and catalog browsing.
- Product details and search.
- Cart and checkout workflows.
- Customer account workflows.
- Localization.
- Selected back-office workflows.
- Important user-visible validation and error states.
- Browser and viewport compatibility for selected profiles.
- Test execution, retry diagnostics, and CI reporting.

### Out of scope

- API and service-level testing. These belong in a separate project or test layer.
- Exhaustive validation of every field and input combination.
- Performance, load, and stress testing.
- Security and penetration testing.
- Full coverage of the PrestaShop administration interface.
- Native mobile application testing.

## 3. Test approach

UI tests are the top layer of the test strategy. They cover representative end-to-end workflows that provide value across multiple application components.

Use lower test levels for broad combinations and detailed validation where those levels are available. Do not move large volumes of data and business-rule checks into browser tests.

Prioritise scenarios by:

1. Business importance.
2. User impact if the workflow fails.
3. Frequency of use.
4. Integration risk across application components.
5. Value of validating the workflow through the browser.

Prefer a small number of meaningful workflows over long journeys that combine unrelated features.

Use negative scenarios when they protect an important business rule or a common failure path. Do not add negative cases only to increase test count.

## 4. Browser and device coverage

The project defines browser and device-emulation profiles in `src/test/resources/config.properties`.

The current profile set includes:

- Desktop Chromium, Firefox, and WebKit.
- iPhone and iPad device-emulation profiles.
- Custom desktop viewport profiles.
- Custom iPad Chromium profiles.

`Desktop Safari` uses Playwright WebKit. It is not a test on Apple's Safari browser.

The iPhone and iPad profiles emulate device characteristics. They do not run on physical devices.

### Execution policy (for demo project - should be reviewed for production)

Use coverage based on risk and execution cost:

- Main branch commit: run the primary desktop profile.
- Feature branch: run the primary desktop profile.
- Pull requests: run all the tests on all available profiles.
- Scheduled runs: run all the tests on all available profiles.
- Release validation: no releases for the demo project - not applicable.

Do not assume that every test must run on every profile. Use profile restrictions only when the workflow is genuinely unavailable or has no useful coverage on that profile. Document each restriction and its reason.

For real-device coverage, use a managed device cloud or a maintained device lab. Treat that as a separate execution target, not as a capability of local Playwright device emulation.

## 5. Test data and state

Use unique, recognisable test data. Prefer a `QA_SCENARIO_` prefix and a unique suffix.

For each scenario, define:

- Data required before the test.
- Data created by the test.
- Data modified by the test.
- Cleanup or restoration requirements.
- Shared application state that can conflict with parallel execution.

Delete test-created records when practical. Restore modified shared records to their original values.

Use exclusive execution or separate application instances when tests modify shared state that cannot be isolated safely.

Do not rely on an application restart as the normal cleanup strategy.

## 6. Isolation and parallel execution

Tests run in separate Playwright contexts through the JUnit integration.

JUnit executes test classes concurrently. Tests within a class use the configured default execution mode.

Use `@Isolated` or another explicit control when a test changes shared application state and can conflict with other tests.

Do not add isolation without a reason. Prefer unique test data and independent workflows where possible.

## 7. Reliability and retries

Retries are a diagnostic safety net. They are not a substitute for stable tests.

Track at least:

- First-attempt failures.
- Tests that pass after retry.
- Tests that fail on every attempt.
- Retry rate by test, profile, and failure category.

Investigate repeated retry failures. Classify them as automation defects, application defects, environment problems, or inconclusive results.

Do not report a test as fully stable only because a retry passed. Keep the original attempt visible in the report.

By default, `failOnPassedAfterRetry=true`, so a test that passes only after a retry fails the Gradle test task. The retry attempts and this flag have defaults in `config.properties`; system properties override them.

The target is a low and decreasing first-attempt flake rate. The acceptable threshold should be defined from observed project data, not assumed in advance.

## 8. Failure diagnostics

Use Allure and Playwright artifacts to support failure analysis.

Retain the trace, video, and screenshot for failed attempts. Retain selected artifacts for successful retries when needed to investigate intermittent failures.

Avoid retaining large artifacts for every successful first attempt by default.

A diagnostic failure must not hide the original test failure or prevent other cleanup actions.

## 9. CI execution

The workflow separates:

1. Parameter resolution.
2. Static quality checks.
3. Test execution by profile.
4. Combined Allure report generation.

Each profile job starts its own PrestaShop instance. This prevents different profile jobs from sharing application state.

Use bounded matrix parallelism. Increase it only after measuring runner capacity, application startup cost, and test stability.

A missing report must not turn a failed test job into a successful workflow.

Retry-only passes fail the Gradle test task on pushes to `main` and `feature/**` (`failOnPassedAfterRetry=true`). Pull requests and scheduled runs set `failOnPassedAfterRetry=false`; manual dispatch uses the provided input (default `true`).

## 10. Quality gates

A change is ready for review when:

- Relevant tests compile and run.
- The configured static analysis checks pass.
- Scenario documentation matches material changes in test behaviour.
- Test data is unique and cleanup is defined.
- No unexpected skips or retries are hidden.
- Failures have enough evidence for diagnosis.
- The final report states what was and was not executed.

Do not claim that a profile was tested if its job did not run.

## 11. Known limitations

- Device profiles provide emulation, not physical-device coverage.
- WebKit is not identical to Safari on a physical Apple device.
- The demo application and its data may change outside this repository.
- The suite covers selected workflows. It does not claim complete PrestaShop coverage.
- API and lower-level tests are outside this project's scope.

## 12. Review and maintenance

Review the strategy when:

- The application scope changes.
- New high-risk workflows are added.
- Browser or device support changes.
- CI execution cost changes materially.
- Retry data shows a persistent reliability problem.

Keep the strategy short and aligned with the actual suite.
