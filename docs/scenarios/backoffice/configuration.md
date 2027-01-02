### BO-CFG-01 - Shop parameters preferences

**Purpose**

Verify that shop preference parameters can be viewed and updated.

**Preconditions**

- Back office is available.
- The user is logged in.

**Scenario**

1. Navigate to Configure > Shop Parameters > General.
2. Inspect the available preference tabs and sections (General and Maintenance).
3. Record the current value of a non-critical preference (for example "Display suppliers").
4. Change the preference value and save.
5. Observe the confirmation.
6. Restore the preference to its original value and save.
7. Observe the confirmation.

**Expected result**

- The "Preferences" page displays the shop preference parameters.
- The page exposes the General and Maintenance preference tabs.
- Parameters can be changed and saved.
- A success confirmation is shown after saving.
- The preference is restored to its original value after the check.

**Notes**

- State change: changes a shop preference parameter (global).
- Cleanup: restore the changed preference to its original value.
- Parallel execution: shop preferences are global shared state; concurrent changes can conflict. Run with exclusive access to this configuration or restore carefully.
- Validation: the Preferences page exposes constrained radio and select controls only. The Maintenance IP field is free text and accepted invalid input when checked against PrestaShop 8.2.9, so invalid-value validation is not asserted by this scenario.