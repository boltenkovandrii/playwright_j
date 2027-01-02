# Project instructions

## Project purpose

This repository contains Java Playwright UI tests for the PrestaShop demo.

The suite validates core behaviour and emphasizes reliable local and CI
execution, maintainable Page Objects, reproducible Docker-based application
setup, and actionable Allure diagnostics.

The repository does not contain the PrestaShop application source code.
The AUT runs separately in a local Docker environment.

Do not introduce browser-driver or remote-browser infrastructure that
is not supported by this Playwright-only project.

## Technology

- Java 25.
- Gradle Wrapper.
- JUnit Jupiter 6.
- Playwright for Java.
- Allure Report.
- Checkstyle and PMD.

## Project structure

- Tests: `src/test/java/com/prestashop/test/tests`
- Page Objects: `src/test/java/com/prestashop/test/pages`
- Reusable UI components: `src/test/java/com/prestashop/test/components`
- Shared helpers: `src/test/java/com/prestashop/test/helpers`
- Test data: `src/test/java/com/prestashop/test/data`
- Base and shared test configuration: `src/test/java/com/prestashop/test/base`
- Playwright profiles and diagnostics: `src/test/java/com/prestashop/test/runner`
- Runtime configuration: `src/test/resources/config.properties`
- Localised text: `src/test/resources/texts`
- Business scenarios: `docs/scenarios`
- Shared agent standards: `docs/standards`

## Framework conventions

- Tests extend `com.prestashop.test.base.BaseTest`.
- `BaseTest` uses `@UsePlaywright(PlaywrightOptions.class)`.
- Do not reintroduce the removed custom test runner.
- Use Page Objects and existing components for browser interactions.
- Keep browser contexts and Playwright lifecycle thread-safe.
- Preserve retry behaviour and Allure failure diagnostics.
- Use `@Tag("regression")` for the default suite.
- Exclude `WIP` tests from the default run.

## Browser profiles and environment

Available profiles are defined in `src/test/resources/config.properties`.

Use the exact profile name with `-Dprofile=<name>`.

A local Gradle test run uses one profile. CI runs profiles as separate matrix jobs.

The default local PrestaShop URL is `http://localhost:8090`.
The backoffice URL is `http://localhost:8090/admin-dev`.

Docker Compose configuration is in `docker/docker-compose-prestashop.yml`.

Do not start, stop, reset, or remove Docker containers or volumes
unless the user explicitly asks you to do so.

## Build and test commands

Use the Gradle Wrapper.

Windows:

```powershell
.\gradlew.bat clean test
.\gradlew.bat qualityCheck
.\gradlew.bat test --tests "com.prestashop.test.tests.*" -Dprofile="iPhone 13"
```
macOS and Linux:
```bash
./gradlew clean test
./gradlew qualityCheck
./gradlew test --tests "com.prestashop.test.tests.*" -Dprofile="iPhone 13"
```

Ask for approval before executing commands other than running tests and `qualityCheck` with the Gradle Wrapper.

Report the exact command and its result.

Do not hide failures or turn unexpected test, quality-check,
or workflow failures into successes.

## Reporting, retries, and CI

- Failed attempts retain and attach screenshots, videos, and traces to Allure.
- Successful first attempts discard these artifacts.
- Successful retries retain video.
- `-DallureScreenshots=true` attaches screenshots for all attempts.
- `-DretryAttempts=<count>` overrides the configured retry count.
- `-DfailOnPassedAfterRetry=<true|false>` overrides whether a test
  that passes only after a retry fails the Gradle task. The default is true.
- The generated report is at `build/reports/allure-report/allureReport/index.html`.

The workflow is `.github/workflows/tests-run.yml`.

It resolves parameters, runs quality checks, runs one test job per
selected profile, and generates a combined Allure report.

Preserve the workflow's failure semantics and artifact collection.

## Shared standards
Read the relevant standards before designing, implementing, or reviewing work:
- `docs/standards/coding-guidelines.md`
- `docs/standards/test-guidelines.md`
- `docs/standards/scenario-guidelines.md`
- `docs/standards/review-guidelines.md`

## Change guidelines
- Prefer focused changes.
- Follow existing Java, Gradle, JUnit, Playwright, and documentation conventions.
- Do not introduce dependencies or unrelated upgrades without approval.
- Do not expand the suite merely to increase the number of tests.
- Update the README when commands, runtime configuration, Docker startup,
  reporting paths, browser profiles, or CI behaviour change.
- Update the matching scenario when documented user-facing behaviour changes materially.
- Never claim that a build, test, quality check, Docker operation,
  or report publication passed unless it was run and verified.
- Preserve coherent end-to-end user journeys. Do not split scenarios or tests only because they involve multiple pages, user roles, or state changes.
- Avoid creating separate tests for every sub-page structure check.
  Group related structure checks when this provides useful coverage.

## Git
- Never commit or push unless explicitly requested.
- Never change Git history or force-push.
- Do not stage files unless explicitly requested or explicitly permitted
  by the active agent's instructions.
- Never bypass configured security or permission checks.
- If an operation is blocked, report the exact operation and error.
- Ask for approval or guidance rather than trying another route
  to bypass the restriction.
