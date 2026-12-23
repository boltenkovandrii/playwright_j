### BO-SHIP-01 - Shipping carriers management

**Purpose**

Verify that carriers can be listed, created, validated and edited in the back office.

**Preconditions**

- Back office is available.
- The user is logged in.

**Scenario**

1. Navigate to Improve > Shipping.
2. Inspect the Carriers list.
3. Click "Add new carrier".
4. Without entering any data, click "Next" on the carrier wizard's "General settings" step.
5. Verify the required-field messages "The name field is required." and "The field delay is required at least in English (English)." are displayed, and that the wizard does not advance.
6. Enter a unique carrier name with the `QA_SCENARIO_` prefix.
7. Enter a transit-time value in the required "Transit time" field. Leave "Speed grade" empty or enter a valid value; it is not required.
8. Click "Next" and complete the remaining wizard steps using valid values for the displayed shipping locations, costs, size, weight and group-access controls.
9. On "Summary", click "Finish".
10. Observe the success confirmation and verify that the created carrier is listed in the Carriers table.
11. Open the created `QA_SCENARIO_` carrier with its row's "Edit" action.
12. Record the current value of the editable "Speed grade" field, change it to another valid value, save, and observe the success confirmation.
13. Reopen the same carrier and verify that the changed speed grade is displayed.
14. Delete the created test carrier, observe the success confirmation and check that it is no longer listed.

**Expected result**

- The "Carriers" page lists existing carriers.
- The carrier wizard identifies carrier name and transit time as required on the first step and prevents progression while either is empty.
- A carrier can be created with valid values through all four wizard steps.
- The created carrier appears in the Carriers table and can be edited.
- The edited carrier can be saved and the changed speed grade is displayed when the carrier is reopened.
- The created test carrier can be removed after verification.

**Notes**

- State change: creates, edits and deletes one dedicated carrier (affects shipping options while it exists).
- Test data: use a unique carrier name with the `QA_SCENARIO_` prefix.
- Cleanup: delete the created test carrier. No existing carrier is modified, so no restoration of shared data is required.
- Parallel execution: carrier configuration is shared and affects checkout; use dedicated test carriers or run with exclusive access.
- Mobile: the carrier wizard is displayed as a vertically scrollable form with four compact step tabs. Use the visible "Next", "Previous" and "Finish" controls; do not rely on desktop-only hover actions.

---

### BO-PAY-01 - Payment module enable and disable

**Purpose**

Verify that the preconfigured payment module can be disabled and enabled again.

**Preconditions**

- Back office is available.
- The user is logged in.
- The preconfigured "Cash on delivery (COD)" module is installed, available in the Payment category of Module Manager, and expected to be enabled.
- No other tests are using the same payment modules at the moment (including tests which create orders with this payment module).

**Scenario**

1. Use the back-office menu to navigate to Improve > Modules.
2. On the Module Manager page, locate the Payment category and the preconfigured "Cash on delivery (COD)" card.
3. Verify that the card displays the "Disable" control. This is the initial enabled state.
4. Click "Disable" on the COD card and confirm the displayed confirmation dialog.
5. Observe the success notification and verify that the card now displays "Enable".
6. Refresh the Module Manager if the confirmation dialog remains mounted after the action.
7. Click "Enable" on the COD card.
8. Observe the success notification and verify that the card again displays "Disable", confirming that the original enabled state has been restored.

**Expected result**

- The Module Manager lists the preconfigured Payment modules. The COD card changes from "Disable" to "Enable" and back to "Disable", proving that the module can be disabled and enabled while ending in its initial enabled state.

**Notes**

- State change: temporarily changes global COD module state. These settings affect checkout and payment instructions.
- Cleanup: leave COD enabled.
- Parallel execution: payment configuration is global shared state and affects checkout; run with exclusive access.
- Mobile: open the back-office navigation with the hamburger control, expand Improve, then select Modules. Use the visible COD card controls to disable and then enable the module; do not rely on desktop-only hover actions.
- Observed AUT behaviour: the Module Manager is the screen containing module enable/disable controls; Payment Methods shows active modules and configuration links.

---

### BO-PAY-02 - Payment restrictions configuration

**Purpose**

Verify that payment restrictions can be configured.

**Preconditions**

- Back office is available.
- The user is logged in.
- The preconfigured "Bank transfer" module is installed and available for configuration.
- No other test is changing global payment restrictions.
- No other tests are using the same payment modules at the moment (including tests which create orders with this payment module).

**Scenario**

1. Navigate to Improve > Payment > Preferences. Payment restrictions are configured here, not on Improve > Payment > Payment Methods.
2. Verify that the Preferences page contains separate "Currency restrictions", "Group restrictions", "Country restrictions" and "Carrier restrictions" sections. The rows are the available currencies, customer groups, countries and carriers; the columns are the installed payment modules.
3. In "Currency restrictions", locate the "Bank transfer" column and the "Euro (EUR)" row. Record whether that cell is checked.
4. Toggle only that Bank transfer/Euro (EUR) restriction and click the Save button for the Currency restrictions section.
5. Observe the success notification, and verify that the changed checked/unchecked state persists.
6. Restore the original Bank transfer/Euro (EUR) state and save. Verify that the original state is restored.

**Expected result**

- Payment restrictions are available under Improve > Payment > Preferences in separate currency, group, country and carrier sections.
- The Bank transfer/Euro (EUR) restriction can be changed, saved, observed after reload and restored.

**Notes**

- State change: temporarily changes global payment restriction. These settings affect checkout and payment instructions.
- Cleanup: restore the Bank transfer/Euro (EUR) restriction to its recorded value.
- Parallel execution: payment configuration is global shared state and affects checkout; run with exclusive access.
- Mobile: open the back-office navigation with the hamburger control, expand Improve, then select Payment and the required submenu. The Preferences sections are stacked vertically on a narrow viewport; scroll to each section and use its own Save button.
- Observed AUT behaviour: Currency, group, country and carrier restrictions are on Payment > Preferences.

---

### BO-PAY-03 - Bank transfer configuration

**Purpose**

Verify that the Bank transfer account details can be updated and saved.

**Preconditions**

- Back office is available.
- The user is logged in.
- The preconfigured "Bank transfer" module is installed and available for configuration.
- The "Account owner", "Account details" and "Bank address" fields of the "Bank transfer" module may be empty (clean environment) or may already contain values written by a previous run. No particular values are required.
- No other test is changing Bank transfer configuration.
- No other tests are using the same payment modules at the moment (including tests which create orders with this payment module).

**Scenario**

1. Navigate to Improve > Modules, locate "Bank transfer" in the Payment category, and click "Configure".
2. Replace the three values in "Account owner", "Account details" and "Bank address" with new unique `QA_SCENARIO_` values for this run, click the form's "Save", and observe the success notification.
3. Reload the configuration page and verify that the three new values are displayed.

**Expected result**

- The Bank transfer configuration form saves and displays the new Account owner, Account details and Bank address values after reload. These values are intentionally not restored (see Notes).

**Notes**

- State change: the Bank transfer account details are changed and kept (see below). These settings affect checkout and payment instructions.
- Cleanup: no restoration (intentional; see below).
- Bank transfer account fields (intentional, no restoration): the AUT rejects default empty values for "Account owner", "Account details" and "Bank address" on save. The original state may therefore be empty and cannot be reinstated through the UI. On every run the test writes new unique `QA_SCENARIO_Owner_<suffix>`, `QA_SCENARIO_Details_<suffix>` and `QA_SCENARIO_Address_<suffix>` values, saves, reloads and verifies them. The values written by the last run remain in place, and the next run overwrites them. This should not affect other tests - real payment integration is not in the scope.
- Parallel execution: payment configuration is global shared state and affects checkout; run with exclusive access.
- Mobile: open the back-office navigation with the hamburger control, expand Improve, then select Modules and the required submenu.
