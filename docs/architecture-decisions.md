# Architecture and Design Choices

This document explains the main technical choices behind the UI automation project. It focuses on why the current approach was selected and what trade-offs it introduces.

## Project purpose and application under test

The main goal is to demonstrate practical UI automation engineering with tools used in the industry.

The project uses Java, Playwright, JUnit Jupiter, Gradle, and Allure. It covers both the PrestaShop storefront and its back office.

PrestaShop was selected as the application under test because it provides realistic e-commerce workflows, multiple user roles, and a separate administration interface. It also allows the project to demonstrate browser automation against a real application rather than a purpose-built test page.

The project is not intended to provide complete PrestaShop test coverage. It focuses on representative scenarios that demonstrate test design, browser automation, diagnostics, and CI execution.

## Technology stack

### Java, Playwright, JUnit Jupiter, and Gradle

Java was selected to demonstrate automation engineering in a language widely used in enterprise environments.

Playwright provides browser automation across Chromium, Firefox, and WebKit. JUnit Jupiter provides the test framework, while Gradle handles dependencies, test execution, and build tasks.

Playwright for Java has a different ecosystem from Playwright Test for TypeScript. Some tooling and examples may appear in the TypeScript ecosystem first. This is an accepted trade-off for demonstrating Java-based automation.

### Playwright JUnit integration

The project uses `@UsePlaywright(PlaywrightOptions.class)` and an `OptionsFactory` to configure browser and context options.

This avoids maintaining a custom browser lifecycle and uses Playwright's JUnit integration to provide test-scoped browser objects.

Project-specific lifecycle logic remains separate. It handles tracing, screenshots, videos, and Allure attachments.

The integration is documented as experimental by Playwright. Its behaviour and compatibility should be checked when upgrading.

The JUnit extension owns the browser context lifecycle. Tests must not close the injected `BrowserContext` manually.

## Test architecture

### Page Objects

Page Objects separate page interaction from test scenarios.

Tests describe user actions and expected results. Page classes contain the locators and operations needed to interact with the application.

This keeps test methods focused on behaviour and reduces duplicated browser interaction code.

Page Objects should represent useful application areas and workflows. They should not become large collections of unrelated helper methods.

### Test data and localization

Test data is kept separate from test lifecycle code.

Shared test constants are stored in a dedicated data class. Localized UI text is handled by `Texts.java` and locale-specific property files.

This allows tests to use stable keys instead of hardcoded UI text. It also makes localization checks easier to maintain.

### Browser profiles

A profile defines the browser and its context configuration for a test run.

Profiles cover desktop browsers and selected mobile and tablet configurations. Mobile and tablet profiles use Playwright device emulation. They do not represent execution on physical devices.

One profile is selected per Gradle test invocation through the `profile` system property. Profile configuration is kept in `config.properties` and the existing profile configuration code.

This keeps browser configuration consistent across local and CI runs.

## Test execution and isolation

### Parallel execution

JUnit runs test classes in parallel. Tests within a class use the configured execution mode.

This provides useful concurrency while reducing conflicts between tests in the same class.

Some scenarios modify shared application state. These scenarios require explicit isolation where necessary. JUnit's `@Isolated` is used when a test needs exclusive execution.

Isolation is not a replacement for unique test data or cleanup. State-changing tests should define how their data is created and removed.

### Retries

The project uses the Gradle test-retry plugin.

A custom attempt tracker identifies retry attempts. This is needed because the JUnit test watcher does not expose the Gradle retry attempt number.

The project retains diagnostic artifacts for failed attempts and selected successful retries. Successful first attempts do not produce unnecessary retry artifacts.

`failOnPassedAfterRetry` is configurable through the project configuration and system properties. This controls whether a test that passes only after a retry causes the Gradle test task to fail.

CI supplies the setting according to the execution policy for that workflow. This allows strict and more tolerant execution modes without changing the test code.

Retries provide diagnostic information. They do not prove that a test is stable.

### Test cleanup and failure handling

Tests that create persistent data must attempt to remove that data in a `finally` block. This cleanup must run even when an assertion or browser action fails.

Cleanup failures can replace the original test failure. This is a known limitation of Java's `finally` behaviour.

The project accepts this trade-off. Cleanup failures must remain visible because they can leave test data in the application. We do not add custom exception-handling logic to every test just to preserve the original exception when cleanup also fails.

If this becomes a recurring diagnostic problem, more complex logic could be introduced, but it is not currently justified for this demo project.

Restarting the test application between runs remains an acceptable additional way to restore a clean environment for this demo project.

## Reporting and diagnostics

### Allure

Allure is used for test reports, metadata, steps, and attachments.

The CI workflow combines results from separate profile jobs into one report. Profile information helps distinguish executions in different browser environments.

Playwright traces, videos, and screenshots provide additional evidence when a test fails or needs investigation.

The project keeps artifact retention selective to avoid unnecessarily large reports.

The Allure Gradle plugin, CLI, and report configuration must remain compatible. Changes to report grouping or environment metadata should be checked against the actual report output.

### Screenshots and other artifacts

Screenshots can be controlled through project configuration. Failure diagnostics and retry artifacts follow the project's retention rules.

Full-page screenshots are preferred when practical. If a browser cannot capture a full page because of its image dimension limit, the screenshot utility falls back to a viewport screenshot.

Tracing and video capture are handled separately from the JUnit extension's browser context ownership.

## CI pipeline

GitHub Actions runs quality checks and browser tests.

The execution scope depends on the event:

- Main branch commits: primary desktop profile.
- Feature branch commits: primary desktop profile.
- Pull requests: all tests on all available profiles.
- Scheduled runs: all tests on all available profiles.
- Manual runs: selected profiles and test tags.

Each profile runs in a separate matrix job with its own PrestaShop container. This avoids sharing application state between independent CI jobs.

Raw Allure results are collected from the profile jobs and combined in a report job.

Quality checks run separately from the browser matrix. This avoids repeating the same static analysis for every profile.

The workflow also handles cases where test jobs fail before producing Allure results. Report generation is skipped when there are no test result files to process.

## Code quality

Checkstyle and PMD enforce coding conventions and identify common code quality issues.

They run as part of the project's quality checks in CI.

The goal is to keep the code consistent and maintainable without adding unnecessary abstractions or complexity.

## Documentation and scenarios

Project documentation stored in `docs/` and includes design decisions, test strategy, and other relevant information.

Business-level test scenarios are stored in `docs/scenarios/`. Java tests implement these scenarios.

Keeping scenarios separate from implementation makes them easier to review and discuss. It also provides a clear reference for the intended behaviour.

## AI-assisted development

AI agents assist with application exploration, scenario design, and test implementation. The workflow is human-orchestrated: the user reviews the work and controls the handoff between tasks.

Agent permissions restrict access to project files and potentially risky operations. The current agent roles and instructions may evolve as the workflow develops. Permissions are intentionally not too restrictive and should be reviewed if i.e. sensitive data like credentials will be added to the project.

AI-generated scenarios and code are not considered verified until they have been reviewed and the relevant tests have been executed.

### Git staging by the test implementer

The `test-implementer` agent can stage files that it creates or modifies under `src/test/`. This prepares its changes for human review.

OpenCode shell permissions cannot reliably enforce this directory boundary. A staging command that starts with `git add src/test/` can also include files outside that directory.

The project accepts this limitation because staging does not publish changes. The agent must stage only files related to its current task and must not stage unrelated user changes. The human reviews the staged diff before committing.

Commit and push operations remain prohibited for the agent. The human retains control over both operations.

If stricter enforcement becomes necessary, two options are available:

- Require human approval for every `git add` command. This provides stronger control but adds an approval step to routine staging.
- Use a dedicated staging script. The script validates every file path and stages only files under `src/test/`. This allows automatic staging but adds a script that must be maintained and protected from agent modification.

## Reviewing design choices

The current architecture is intended to remain practical for a focused portfolio project.

Design choices should be revisited when actual problems appear in reliability, maintainability, test execution, or delivery speed.

Avoid adding tools, abstractions, or infrastructure without a clear benefit to the project.