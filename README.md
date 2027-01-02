# PrestaShop Playwright Java tests

Java UI tests for the PrestaShop demo application, built with Playwright, JUnit Jupiter, Gradle, Docker Compose, and Allure.

The suite exercises core application journeys such as navigation, catalog browsing, product details, cart, checkout, account, search, and localization. It is intended as a maintainable browser-automation project rather than a complete test strategy for PrestaShop.

## Technology stack

* Java 25
* Gradle Wrapper
* JUnit Jupiter
* Playwright for Java
* Docker Compose and the PrestaShop demo image
* Allure Report
* Checkstyle and PMD
* GitHub Actions

## Browser and device coverage

Desktop browser coverage includes Chromium, Firefox, and Playwright WebKit.
The `Desktop Safari` profile uses Playwright's WebKit browser. It does not launch Apple's installed Safari browser.
Mobile profiles use Playwright device emulation. They configure device characteristics such as viewport size, user agent, device scale factor, and touch support. They do not represent test execution on physical iPhone or iPad devices.
Real-device testing is outside the scope of this project.

## Project structure

```text
.
├── .github/
│   └── workflows/tests-run.yml
├── .opencode/
│   ├── agents/            # scenario design, test implementation, and test review
│   └── opencode.jsonc
├── docker/
│   └── docker-compose-prestashop.yml
├── docs/
│   ├── scenarios/
│   ├── standards/
│   ├── architecture-decisions.md
│   ├── agent-workflow-case-study.md
│   └── test-strategy.md
├── src/test/
│   ├── java/com/prestashop/test/
│   │   ├── base/          # shared configuration and parallel execution
│   │   ├── components/    # reusable UI components
│   │   ├── data/          # reusable test data
│   │   ├── helpers/       # reusable helper functions
│   │   ├── pages/         # Page Objects
│   │   ├── runner/        # Playwright options, retries, and artifact diagnostics
│   │   └── tests/         # test scenarios
│   └── resources/
│       ├── config.properties        # runtime configuration and browser profiles
│       ├── allure.properties        # Allure integration settings
│       ├── log4j.properties         # test logging
│       ├── checkstyle.xml
│       ├── pmd.ruleset.xml
│       ├── texts/                   # localized UI text
│       ├── snapshots/prestashop/    # accessibility snapshot baselines
│       └── logos/                   # image fixtures
├── allurerc.json
├── build.gradle
├── gradlew
└── gradlew.bat
```

## Prerequisites

* JDK 25.
* Docker Desktop or a compatible Docker Engine with Docker Compose.
* Git.

Gradle is provided through the wrapper.

## Run the application and tests

Start the local PrestaShop before running tests:

```powershell
docker compose -f docker\docker-compose-prestashop.yml up -d
```

The storefront is available at `http://localhost:8090`. Run the default regression suite:

```powershell
.\gradlew.bat clean test
```

On macOS or Linux, use `./gradlew clean test`. Stop the local application when it is no longer needed:

```powershell
docker compose -f docker\docker-compose-prestashop.yml down
```

### Select a profile

Tests extend `BaseTest`, which configures Playwright's JUnit integration with `PlaywrightOptions`. A profile selects both the browser and device/context configuration, so a local Gradle test run accepts one profile at a time. The default profile is `Desktop Chrome`.

```powershell
.\gradlew.bat test --tests "com.prestashop.test.tests.*" -Dprofile="iPhone 13"
```

Available profile names are defined by `availableProfiles` in `src/test/resources/config.properties`:

* `Desktop Chrome`
* `Desktop Firefox`
* `Desktop Safari`
* `iPhone 13`
* `iPhone 13 landscape`
* `iPad Mini`
* `iPad Mini landscape`
* `Desktop Chrome 2560x1600`
* `Desktop Firefox 2560x1600`
* `iPad Pro 11 Chromium`
* `iPad Pro 11 landscape Chromium`

NOTE: It is possible that some elements may not be fully supported in mobile\tablet viewports. Frameworks allows disabling scenarios for specific profiles using `@DisabledOnProfiles` annotation.


Other useful options:

```powershell
# Run a single test class with a desktop Firefox profile in headed mode.
.\gradlew.bat test --tests "com.prestashop.test.tests.storefront.HomePageTest" `
  -Dprofile="Desktop Firefox" `
  -Dheadless=false

# Override the storefront URL.
.\gradlew.bat test -DbaseUrlPrestaShop="http://localhost:8090"

# Set the number of parallel test threads.
.\gradlew.bat test -Dthreads=2

# Disable reruns.
.\gradlew.bat test -DretryAttempts=0

# Allow a test that passes only after a retry to keep the Gradle task green (default: true).
.\gradlew.bat test -DfailOnPassedAfterRetry=false

# Retain and attach screenshots for every attempt.
.\gradlew.bat test -DallureScreenshots=true
```

The `regression` tag is included by default and the `WIP` tag is excluded. Select a different tag with `-DincludeTags=<tag>`.

Runtime defaults are in `src/test/resources/config.properties`. System properties override those defaults. `failOnPassedAfterRetry` defaults to `true`, so a test that passes only after a retry fails the Gradle test task unless `-DfailOnPassedAfterRetry=false` is set.

## Test data

Scenarios create customers, addresses and orders in the local Docker instance. Placing orders there is acceptable because the storefront runs locally: no real payment or fulfilment happens.

Created records may accumulate between runs. Use unique, recognizable values, such as a `QA_SCENARIO_` prefix and randomized email addresses, so data from different runs does not interfere.

## Quality checks and reports

Run the configured static analysis checks:

```powershell
.\gradlew.bat qualityCheck
```

Each test run finalizes the Allure report. Open the generated report at:

```text
build/reports/allure-report/allureReport/index.html
```

Failed attempts retain and attach a full-page screenshot, Playwright trace, and video. Successful first attempts discard these artifacts; successful retry attempts retain the video. Use `-DallureScreenshots=true` to attach screenshots for all attempts.

## CI

`.github/workflows/tests-run.yml` runs on PRs to `main`, pushes to `main` and `feature/**`, on a monthly schedule, and on manual dispatch. It has four jobs:

1. **Resolve test parameters** validates the selected profile names and resolves tags and thread count.
2. **Quality checks** runs Checkstyle and PMD once.
3. **Tests** runs one matrix job per selected profile, installing Playwright browsers and dependencies and starting PrestaShop for each job. Each invocation uses a single `-Dprofile`.
4. **Generate combined Allure report** downloads and merges the per-profile Allure results, generates one report, and uploads it as an artifact.

Manual workflow dispatch accepts comma-separated profile names, the test tag, thread count, and `failOnPassedAfterRetry`. Pushes to `main` and `feature/**` use `Desktop Chrome` with `failOnPassedAfterRetry=true`; pull requests and scheduled runs cover all profiles with `failOnPassedAfterRetry=false`. Manual runs use the provided value (default `true`). The combined report is generated when the test jobs succeed or fail, and the per-profile results and report are uploaded as artifacts.

## Scenario documentation

Business-level descriptions of the scenarios are in `docs/scenarios/`. Keep these documents aligned when adding or materially changing a test scenario.

## Agentic development workflow

### Tools
- **OpenCode** – AI coding agent.
- **IntelliJ IDEA with AI Chat** – IDE and interface for interacting with OpenCode.
- **Playwright MCP** – Browser automation tools for AI agents (requires Node.js 20+).
- **Ollama (optional)** – Runs local models. Quality and performance depend heavily on the model and available hardware.

### Setup
1. Install Node.js 20+ and OpenCode.
2. Configure Playwright MCP in the global OpenCode configuration (`~/.config/opencode/opencode.jsonc`).
   Example for Windows:
   ```jsonc
   "mcp": {
     "servers": {
       "playwright": {
         "type": "local",
         "command": [
           "C:\\Windows\\System32\\cmd.exe",
           "/c",
           "C:\\Program Files\\nodejs\\npx.cmd",
           "-y",
           "@playwright/mcp@0.0.87"
         ],
         "environment": {
           "PATH": "C:\\Program Files\\nodejs;{env:PATH}"
         },
         "codemode": false
       }
     }
   },
   ```
   Adjust the paths if Node.js is installed elsewhere. A global npm installation of Playwright MCP is not required. The configuration uses `npx` to download and launch it when needed.
3. Configure IntelliJ IDEA with JetBrains Air plugin. Add OpenCode to `~/.jetbrains/acp.json`.
   Example for Windows:
   ```jsonc
   {
     "default_mcp_settings": {
       "use_idea_mcp": true,
       "use_custom_mcp": false
     },
     "agent_servers": {
       "OpenCode": {
         "command": "C:\\opencode\\opencode.exe",
         "args": ["acp"]
       }
     }
   }
   ```
   Adjust the OpenCode executable path. Add `--print-logs` to the arguments when troubleshooting ACP communication.
4. Enable the IntelliJ IDEA MCP server in **Settings | Tools | AI Assistant | MCP Server** (the exact location may depend on the IDE version).
5. Review the project OpenCode configuration in `.opencode/opencode.jsonc`. Pay particular attention to agent permissions and MCP tool access.
6. (Optional) Install Ollama and configure a local model in OpenCode.
   Example configuration:
   ```jsonc
   "model": "ollama/qwen3.5:9b",
   "providers": {
     "ollama": {
       "models": {
         "qwen3.5:9b": {
           "limit": {
             "context": 32768,
             "output": 8192
           }
         }
       }
     }
   },
   ```
   This is an example, not a recommended configuration for all systems. Adjust the model name, context and output limits to match the selected model and available hardware. Large context and output limits can increase memory requirements and reduce performance.
7. Restart OpenCode and verify the MCP connection:
   ```bash
   opencode mcp list
   ```

### Agents
The project contains three specialized agents:
- **test-designer** – Explores the running AUT and creates or updates test scenarios in `docs/scenarios/`. It can also review existing scenarios and identify differences between documented and observed application behaviour.
- **test-implementer** – Implements and maintains Java Playwright tests based on the scenarios. It runs tests, analyses results, identifies discrepancies between scenarios, tests and actual AUT behaviour, and reports proposed corrections.
- **test-reviewer** – Independently reviews scenarios, Java Playwright tests, Page Objects, and scenario-test alignment without implementing fixes.