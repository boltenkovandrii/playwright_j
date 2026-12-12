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

---

### BO-ADV-01 - Advanced parameters and system information

**Purpose**

Verify that advanced parameters and system information are accessible.

**Preconditions**

- Back office is available.
- The user is logged in.

**Scenario**

1. Navigate to Configure > Advanced Parameters.
2. Open "Information" and inspect the system details (PrestaShop version, PHP version, server info).
3. Open "Performance" and inspect the caching/performance settings.
4. Open "E-mail" and inspect the mail configuration.
5. If a Performance or E-mail setting is changed for verification, record its original value, apply the change, observe the result, then restore the original value and save.

**Expected result**

- The Advanced Parameters section lists its sub-pages (Information, Performance, E-mail, Import, etc.).
- System information displays the application and server versions.
- Performance settings can be viewed and updated.
- E-mail configuration can be viewed and saved.
- Any changed Performance or E-mail setting is restored to its original value.

**Notes**

- State change: optional; only if a Performance or E-mail setting is saved.
- Cleanup: restore any changed setting to its original value.
- Parallel execution: performance and e-mail settings are global shared state; run with exclusive access when modifying them.
- The automated check inspects the Performance and E-mail settings without saving changes, so no global configuration is modified.