# Agent Workflow Case Study

> **Illustrative example only.** This is a sample of the agents usage in the project. 

## Scenario

**Workflow:** Payment methods management  
**Scenario ID:** BO-PAY-01  
**Source scenario:** `docs/scenarios/backoffice/shipping-payment.md`

The goal is to review the existing BO-PAY-01 scenario and verify that it is correct, complete, and implementable. 
Then make any necessary corrections to the scenario and implement them as an automated test.

## 1. Human request to `test-reviewer` agent

Ask the `test-reviewer` to review the existing BO-PAY-01 scenario:

```
Please review existing scenario BO-PAY-01.
Provide proposed corrections if it does not comply the project guidelines.
```

## 2. Reviewer output

Reviewer output contains (only partial output is shown here):

```
## 1. Critical and high findings

### High — Scenario combines three independent responsibilities
- **Location:** `docs/scenarios/backoffice/shipping-payment.md` — BO-PAY-01, `Purpose`, `Scenario` steps 1–17, `Notes` lines 94–96.
- **Evidence (confirmed from source):** The scenario combines three separate workflows with independent state changes, verification points and cleanup rules:
  1. COD module disable/enable and restore (steps 1–8).
  2. Bank transfer/EUR currency restriction toggle and restore (steps 9–14).
  3. Bank transfer account fields update, intentionally not restored (steps 15–17).
- **Impact:** Violates `docs/standards/scenario-guidelines.md` § "One scenario, one responsibility": independent business objectives, independent state changes, separately verifiable results and different cleanup requirements. A failure in the COD toggle section prevents the restriction and Bank transfer configuration checks from running, and makes traceability and reporting ambiguous.
- **Recommended correction:** Obtain user approval, then split the scenario, for example:
  - `BO-PAY-01` — Payment module state management (COD disable/enable and restore).
  - `BO-PAY-02` — Payment restrictions configuration (Bank transfer/EUR restriction toggle and restore).
  - `BO-PAY-03` — Bank transfer configuration (account fields update and verification).
  If splitting identifiers is not approved, narrow BO-PAY-01 to one business responsibility and move the other workflows to separately identified scenarios. Also update the title so it reflects the actual single responsibility.

## 2. Medium and low findings

### Medium — Expected result claims Payment Methods page behavior that is not covered by any step
- **Location:** `docs/scenarios/backoffice/shipping-payment.md` — Expected result line 87, Notes line 99; compare Scenario step 9 line 74 and `ShippingPaymentTest.paymentMethods`.
- **Evidence (confirmed from source):** Expected result states "The Payment Methods page lists active payment modules; it is not the page used for enabling or disabling modules in this scenario." No scenario step opens Improve > Payment > Payment Methods, and the automated test never navigates there. The same observation is already recorded in Notes line 99.
- **Impact:** Expected results not derived from documented actions are misleading and not verifiable; traceability claims coverage that does not exist.
- **Recommended correction:** Either add an explicit step and implementation that opens Payment Methods and verifies the active payment modules are listed, or move this statement out of Expected result and keep it only as an AUT observation note. Since it is background information, removing it from Expected result is the simpler correction.

### Low — Overlap with BO-MOD-01 generic module management coverage
- **Location:** `docs/scenarios/backoffice/shipping-payment.md` — BO-PAY-01 steps 1–8 and 15; `docs/scenarios/backoffice/modules-design.md` — BO-MOD-01 steps 1–7; `ModulesDesignTest.java` lines 31–57.
- **Evidence (confirmed from source):** BO-MOD-01 already covers Module Manager page structure, module search, enable/disable with restore, and opening a module configuration page. BO-PAY-01 repeats the generic search/toggle/restore/configuration navigation using COD and Bank transfer.
- **Impact:** Duplicated coverage without a clearly payment-specific verification outcome; increases maintenance and runtime without adding distinct business coverage.
- **Recommended correction:** After splitting BO-PAY-01 (see high finding), either remove the generic module-toggle workflow and rely on BO-MOD-01 for generic module behavior, or state the payment-specific outcome that BO-PAY-01 uniquely verifies (for example, availability of the payment method in payment configuration/checkout, if that is in scope). Reference BO-MOD-01 in Notes to avoid duplicated documentation.

### Low — Test uses JUnit Assertions instead of AssertJ
- **Location:** `ShippingPaymentTest.java` — import line 13, `paymentMethods` lines 74, 80, 84, 90, 101, 104, 115, 130–132.
- **Evidence (confirmed from source):** `docs/standards/coding-guidelines.md` line 71 requires "Use AssertJ for assertions." The BO-PAY-01 implementation uses `org.junit.jupiter.api.Assertions` methods.
- **Impact:** Deviates from the documented testing convention and makes assertion style inconsistent with the project standard.
- **Recommended correction:** Use AssertJ `assertThat(...)` assertions with descriptive `as(...)` or `withFailMessage(...)` where useful. Apply the same correction consistently to the shared test class.


```


### Observed behaviour

Reviewer shows list of findings and recommendations to fix it. 
Also explains which areas were reviewed and which was not (this part has been excluded from the response provided above).

## 3. Human review gate

Human accesses the output and decides which findings should be fixed and how. The human can accept, reject or edit the proposed corrections.

## 4. Human request to `test-designer` agent

```
Please rework the BO-PAY-01 scenario according to the proposed corrections.
- Split the scenario into three separate scenarios with independent responsibilities.
- Remove the Expected result statement about Payment Methods page behavior that is not covered by any step.
- Do not try to fix other findings (like JUnit vs AssertJ).
- Avoid unnecessary modifications to the original scenario text.
```

## 5. Designer output

Test scenario was updated according to the request. 

Designer output:
```
## Summary of changes

Updated `docs/scenarios/backoffice/shipping-payment.md` only.

### BO-PAY-01 — Payment module enable and disable
- Retained BO-PAY-01 for the first responsibility: disabling and re-enabling the COD payment module.
- Kept the original steps and expected result wording for that workflow.
- Removed the Expected result statement about the Payment Methods page not being covered by any step.
- Trimmed preconditions and Notes to the COD workflow.

### BO-PAY-02 — Payment restrictions configuration
- Created as a separate scenario with the original Payment Preferences restriction steps and expected results renumbered.
- Kept the original restriction wording, cleanup rule, parallel-execution note and observed AUT behaviour relevant to Preferences.
- Adjusted preconditions and mobile notes to the restrictions workflow.

### BO-PAY-03 — Bank transfer configuration
- Created as a separate scenario with the original Bank transfer account fields steps and expected result renumbered.
- Kept the original intentional non-restoration note unchanged.
- Added scoped preconditions and cleanup note for this workflow.
- Kept the relevant mobile navigation note.

## Verification
- Confirmed the Payment Methods Expected result bullet was removed from BO-PAY-01.
- No Java tests, Page Objects, fixtures, configuration or README changes were made.
- README’s scenario documentation section remains accurate and required no change.

## Current alignment gap
- The existing `ShippingPaymentTest.paymentMethods` test still uses the old `@DisplayName("BO-PAY-01 - Payment methods management.")` and covers all three workflows in one method. It now no longer matches the split scenario identifiers/titles. This was intentionally left untouched per instruction not to fix other findings.

## Evidence status
- **Documentation refactor only** — no new AUT exploration or test execution was performed in this task.
- Runtime behaviour for the split scenarios remains based on the previously documented/reviewed scenario content and is not newly verified by this change.
```
## 6. Human review gate

Review updated scenarios and modify them if necessary.

## 7. Human request to `test-implementer` agent

```
- Please implement the updated scenarios BO-PAY-01, BO-PAY-02 and BO-PAY-03 as automated tests.
- Use the existing `ShippingPaymentTest` class and Page Objects.
- Existing implementation of BO-PAY-01 should be split into three separate test methods, one for each scenario.
- Replace JUnit assertions with AssertJ assertions.
```

## 8. Implementer output
```
## 1. Changes made
- **`src/test/java/com/prestashop/test/tests/backoffice/ShippingPaymentTest.java`**
  - Split the former combined `paymentMethods` test into three independent tests:
    - `paymentModuleEnableAndDisable` — `BO-PAY-01 - Payment module enable and disable.`
    - `paymentRestrictions` — `BO-PAY-02 - Payment restrictions configuration.`
    - `bankTransferConfiguration` — `BO-PAY-03 - Bank transfer configuration.`
  - Each test now establishes its own back-office session through `loginToBackoffice(page)`, so payment restrictions and Bank transfer configuration no longer depend on the COD test running first.
  - Replaced JUnit `Assertions` with AssertJ `assertThat(...)` in all assertions in `ShippingPaymentTest`, including the existing BO-SHIP-01 test.
  - Preserved existing Page Objects, cleanup/finally behavior, `@Isolated`, test data prefixes, and retry/reporting configuration.
  - No new components, dependencies, or Page Object changes were introduced.

- The scenario document from the previous task was not modified further.

## 2. Tests executed and results
- Command: `.\gradlew.bat test --tests "com.prestashop.test.tests.backoffice.ShippingPaymentTest"`
  - First run: failed for BO-PAY-02 and BO-PAY-03 because the split tests no longer logged in before navigating. Fixed by using `loginToBackoffice(page).openPaymentPreferences()` and `loginToBackoffice(page).openBankTransferConfiguration()`.
  - Final run: **BUILD SUCCESSFUL**
    - Tests: 4
    - Failures: 0
    - Errors: 0
    - Skipped: 0
    - Test report: `build/test-results/test/TEST-com.prestashop.test.tests.backoffice.ShippingPaymentTest.xml`
    - All four tests passed: BO-SHIP-01, BO-PAY-01, BO-PAY-02 and BO-PAY-03.

## 3. Checkstyle and PMD
- Command: `.\gradlew.bat qualityCheck`
- Final result: **BUILD SUCCESSFUL** — `checkstyleTest` and `pmdTest` passed. No new violations introduced.

## 4. Scenario/test differences found and handled
- The scenario split identified three independent workflows; the test implementation now has one test method and display name per scenario ID.
- BO-PAY-02 and BO-PAY-03 previously relied on the initial BO-PAY-01 session; they now independently log in as required by their preconditions.
- Assertions in the test class now use AssertJ as requested.
- No changes were made for unrelated findings such as the existing AUT reload behavior, cleanup strategy, or Page Object structure.

## 5. Changes requiring approval
- None pending.

## 6. Blockers, unresolved issues, and unverified behavior
- Only the default `Desktop Chrome` profile was executed; mobile profiles and other browsers were not verified in this task.
- No staging, committing, or push was performed.
```

## 9. Human review gate

The human reviews the implementation report and test results, then confirms whether the implementation is correct.

If everything is correct, the human commits and pushes the changes to the repository.


## 10. What this workflow demonstrates

This example demonstrates how multiple agents can support a controlled QA automation workflow:

1. **Independent review:** The reviewer examines an existing scenario and identifies issues with its scope, expected results, coverage and implementation.
2. **Evidence-based recommendations:** Findings include supporting evidence, impact and proposed corrections.
3. **Human control of test design:** The human decides which findings to accept and defines the scope of the changes.
4. **Focused scenario updates:** The designer updates the documentation without making unrelated changes or claiming new runtime verification.
5. **Separate implementation:** The implementer converts the approved scenarios into independent automated tests.
6. **Implementation feedback:** The implementer identifies and corrects an issue exposed by splitting the original test: each test must establish its own back-office session.
7. **Automated verification:** The implementer runs the relevant tests and quality checks and reports the results and remaining limitations.
8. **Human review:** The human reviews the changes and execution evidence before accepting the result.

The value of this workflow is not the number of agents. It is the separation of responsibilities, evidence-based decisions, controlled changes and human oversight.