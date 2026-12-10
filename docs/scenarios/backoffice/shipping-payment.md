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

### BO-PAY-01 - Payment methods management

**Purpose**

Verify that a preconfigured payment module can be enabled or disabled and that payment restrictions can be configured.

**Preconditions**

- Back office is available.
- The user is logged in.
- The preconfigured "Cash on delivery (COD)" module is installed and available in the Payment category of Module Manager.
- The preconfigured "Bank transfer" module is installed and available for configuration.
- No other test is changing global module or payment restrictions.

**Scenario**

1. Use the back-office menu to navigate to Improve > Modules. 
2. On the Module Manager page, locate the Payment category and the preconfigured "Cash on delivery (COD)" card.
3. Record whether the card currently shows "Enable" or "Disable".
4. Change the COD state using that card's "Enable" or "Disable" control. If disabling, confirm the displayed confirmation dialog.
5. Observe the success notification and verify that the card shows the opposite state.
6. Refresh the Module Manager before the next state change if the confirmation dialog remains mounted after the action.
7. Restore the original COD state, confirm the dialog if shown, observe the success notification, and verify the original control ("Enable" or "Disable") is displayed.
8. Navigate to Improve > Payment > Preferences. 
9. Verify that the Preferences page contains separate "Currency restrictions", "Group restrictions", "Country restrictions" and "Carrier restrictions" sections. The rows are the available currencies, customer groups, countries and carriers; the columns are the installed payment modules.
10. In "Currency restrictions", locate the "Bank transfer" column and the "Euro (EUR)" row. Record whether that cell is checked.
11. Toggle only that Bank transfer/Euro (EUR) restriction and click the Save button for the Currency restrictions section.
12. Observe the success notification, reload the page, and verify that the changed checked/unchecked state persists.
13. Restore the original Bank transfer/Euro (EUR) state and save. Reload the page and verify that the original state is restored.
14. Navigate to Improve > Modules, locate "Bank transfer" in the Payment category, and click "Configure".
15. Record the original values of the required fields "Account owner", "Account details" and "Bank address".
16. Replace those three values with unique `QA_SCENARIO_` values, click the form's "Save", and observe the success notification.
17. Reload the configuration page and verify that the three changed values are displayed.
18. Restore the recorded values in "Account owner", "Account details" and "Bank address", save, and verify after reloading that the original values are displayed.

**Expected result**

- The Module Manager lists the preconfigured Payment modules and the COD state can be changed and restored from the module card.
- The Payment Methods page lists active payment modules; it is not the page used for enabling or disabling modules in this scenario.
- Payment restrictions are available under Improve > Payment > Preferences in separate currency, group, country and carrier sections.
- The Bank transfer/Euro (EUR) restriction can be changed, saved, observed after reload and restored.
- The Bank transfer configuration form saves and displays the changed Account owner, Account details and Bank address values, and the original values are restored.

**Notes**

- State change: changes global module state, payment restrictions and Bank transfer account details; these settings affect checkout and payment instructions.
- Cleanup: restore the COD state, the Bank transfer/Euro (EUR) restriction and all three Bank transfer account fields to their recorded values.
- Parallel execution: payment configuration is global shared state and affects checkout; run with exclusive access.
- Mobile: open the back-office navigation with the hamburger control, expand Improve, then select Modules or Payment and the required submenu. The Preferences sections are stacked vertically on a narrow viewport; scroll to each section and use its own Save button. Module-card actions may be inside the card's dropdown, so use the visible card control rather than a desktop hover action.
- Observed AUT behaviour: the Module Manager is the screen containing module enable/disable controls; Payment Methods shows active modules and configuration links. Currency, group, country and carrier restrictions are on Payment > Preferences.
