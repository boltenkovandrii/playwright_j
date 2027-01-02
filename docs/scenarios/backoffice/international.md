### BO-INT-01 - Change and restore the language identifier

**Purpose**

Verify that the back office language identifier can be changed and restored.

**Preconditions**

- Back office is available.
- The user is logged in.
- The current language identifier is recorded before modification.

**Scenario**

1. Navigate to Improve > International > Localization.
2. Open the Advanced localization settings.
3. Record the current Language identifier.
4. Change the Language identifier to the other supported value: i.e. `nl` when the original value is `en`.
5. Save the settings.
6. Observe the success confirmation.
7. Verify that the changed value is displayed.
8. Restore the original Language identifier.
9. Save the settings.
10. Observe the success confirmation.
11. Verify that the original value is displayed.

**Expected result**

- The Language identifier accepts the supported values (i.e., `en` and `nl`).
- Saving a changed identifier displays an update-success confirmation.
- The changed identifier is displayed after saving.
- The original identifier is restored and displayed after the second save.

**Notes**

- Page structure of the Localization page is checked by the structure scenario BO-STRUCT-INT-01 in `structure/improve.md`.
- State change: modifies a global localization setting.
- Cleanup: restore the original Language identifier even when an earlier step fails.
- Parallel execution: run with exclusive access because the setting is global.

---

### BO-INT-02 - Change and restore a location setting

**Purpose**

Verify that a configured zone can be renamed and restored.

**Preconditions**

- Back office is available.
- The user is logged in.
- The `Central America/Antilla` zone exists.

**Scenario**

1. Navigate to Improve > International > Locations > Zones.
2. Open the `Central America/Antilla` zone for editing.
3. Record the current zone name.
4. Rename the zone using a unique `QA_SCENARIO_ZONE_` value.
5. Save the zone.
6. Observe the success confirmation.
7. Verify that the new zone name is displayed in the Zones list.
8. Restore the original zone name.
9. Save the zone.
10. Observe the success confirmation.
11. Verify that `Central America/Antilla` is displayed in the Zones list.

**Expected result**

- The selected zone can be opened for editing.
- Saving a changed zone name displays an update-success confirmation.
- The changed zone name is displayed in the Zones list.
- The original zone name is restored and displayed after cleanup.

**Notes**

- Page structure of the Zones page is checked by the structure scenario BO-STRUCT-INT-01 in `structure/improve.md`.
- State change: modifies a global zone record.
- Cleanup: restore the original zone name even when an earlier step fails.
- Parallel execution: run with exclusive access because location data can affect storefront and shipping behaviour.
