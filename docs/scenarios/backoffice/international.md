### BO-INT-01 - International localization settings

**Purpose**

Verify that localization settings (languages, currencies, taxes, etc.) can be viewed and updated.

**Preconditions**

- Back office is available.
- The user is logged in.

**Scenario**

1. Navigate to Improve > International > Localization.
2. Inspect the localization settings (default language, country, currency, time zone).
3. Record the current value of one non-critical localization setting.
4. Change the setting and save; observe the success confirmation.
5. Restore the setting to its original value and save; observe the confirmation.
6. Navigate to the sub-sections (Languages, Currencies, Taxes, Zones, Countries, States) and inspect their lists.
7. If a new entry is added in a sub-section for verification, remove it afterwards.

**Expected result**

- The "Localization" page displays the current localization configuration.
- Settings can be changed and saved with a success confirmation.
- The changed setting is restored to its original value.
- The sub-sections list the configured languages, currencies, taxes, zones, countries and states.
- New entries can be added in each sub-section and removed afterwards.

**Notes**

- State change: changes a localization setting and possibly adds entries in sub-sections (global).
- Cleanup: restore the changed localization setting; remove any test entry added in a sub-section.
- Parallel execution: localization settings are global shared state and affect the storefront; run with exclusive access or restore carefully.