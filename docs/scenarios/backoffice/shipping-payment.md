### BO-SHIP-01 - Shipping carriers management

**Purpose**

Verify that carriers can be listed, created and edited in the back office.

**Preconditions**

- Back office is available.
- The user is logged in.
- An existing carrier is available for editing (preferred) so shared carriers are not affected.

**Scenario**

1. Navigate to Improve > Shipping.
2. Inspect the Carriers list.
3. Click "Add new carrier".
4. Fill in a unique carrier name using the `QA_SCENARIO_` prefix, transit time, speed grade and status.
5. Save the carrier.
6. Observe the confirmation.
7. Delete the created test carrier to clean up.
8. Open an existing test carrier for editing.
9. Record the original value of a field to be changed.
10. Change the field and save; observe the confirmation.
11. Restore the changed field to its original value and save.

**Expected result**

- The "Carriers" page lists existing carriers.
- A new carrier can be created with the required fields.
- The created test carrier can be removed after verification.
- Required-field validation prevents saving incomplete carrier data.
- An existing carrier can be edited and saved.
- The edited carrier's changed field is restored to its original value.

**Notes**

- State change: creates a carrier and modifies an existing carrier (affects shipping options).
- Test data: use a unique carrier name with the `QA_SCENARIO_` prefix.
- Cleanup: delete the created test carrier; restore the edited carrier's changed field to its original value.
- Parallel execution: carrier configuration is shared and affects checkout; use dedicated test carriers or run with exclusive access.

---

### BO-PAY-01 - Payment methods management

**Purpose**

Verify that payment methods can be listed and their restrictions configured.

**Preconditions**

- Back office is available.
- The user is logged in.
- A non-critical payment module is available for enabling/disabling (preferred) so essential payment methods remain available.

**Scenario**

1. Navigate to Improve > Payment.
2. Inspect the Payment Methods page.
3. Record the current enabled/disabled state of a non-critical payment module.
4. Enable/disable the payment module and observe the change.
5. Restore the payment module to its original enabled/disabled state.
6. Open a payment method's restrictions (currencies, countries, groups) and record the current values.
7. Change the restrictions and save; observe the confirmation.
8. Restore the restrictions to their original values and save.

**Expected result**

- The "Payment Methods" page lists the installed payment modules.
- A payment module can be enabled or disabled and restored.
- Restrictions can be configured and saved and restored.
- The changes are reflected in the storefront checkout.

**Notes**

- State change: enables/disables a payment module and changes its restrictions (global, affects checkout).
- Cleanup: restore the payment module's enabled/disabled state and its restrictions to their original values.
- Parallel execution: payment configuration is global shared state and affects checkout; run with exclusive access.