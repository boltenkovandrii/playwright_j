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

- The Localization page displays the Advanced localization settings.
- The Language identifier accepts the supported values (i.e., `en` and `nl`).
- Saving a changed identifier displays an update-success confirmation.
- The changed identifier is displayed after saving.
- The original identifier is restored and displayed after the second save.

**Notes**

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

- The Zones page displays the configured zones.
- The selected zone can be opened for editing.
- Saving a changed zone name displays an update-success confirmation.
- The changed zone name is displayed in the Zones list.
- The original zone name is restored and displayed after cleanup.

**Notes**

- State change: modifies a global zone record.
- Cleanup: restore the original zone name even when an earlier step fails.
- Parallel execution: run with exclusive access because location data can affect storefront and shipping behaviour.

---

### BO-INT-03 - International pages and tab structure

**Purpose**

Verify that the International menu pages and their top-level tabs are available and expose their main page elements.

**Preconditions**

- Back office is available.
- The user is logged in.

**Scenario**

1. Open Improve > International > Localization.
2. Open the Localization tab.
3. Verify the Localization page structure:
   - Page heading is displayed.
   - "Import a localization pack", "Configuration", "Local units", and "Advanced" sections are displayed.
   - The main form controls and Save actions are displayed:
     - Configuration: "Default language, Set language from browser, Default country, Set default country from browser language, Default currency, Time zone."
     - Local units: "Weight unit, Distance unit, Volume unit, Dimension unit."
     - Advanced: "Language identifier, Country identifier."
     - One Save action per section (three in total).
4. Open the Languages tab.
5. Verify the Languages page structure:
   - Page heading is displayed.
   - Add new language action is displayed.
   - Languages list and its table are displayed.
6. Open the Currencies tab.
7. Verify the Currencies page structure:
   - Page heading is displayed.
   - Add new currency action is displayed.
   - Currencies list and its table are displayed.
8. Open the Geolocation tab.
9. Verify the Geolocation page structure:
   - Page heading is displayed.
   - Sections are displayed: "Geolocation by IP address", "Options", and "IP address whitelist".
   - The main geolocation controls and actions are displayed:
     - Geolocation by IP address: Yes/No toggle.
     - Options: behaviour selects for restricted countries and for other countries, and the countries table.
     - IP address whitelist: whitelisted IP addresses field.
     - One Save action per section (three in total).
10. Open Improve > International > Locations.
11. Open the Zones tab.
12. Verify the Zones page structure:
   - Page heading is displayed.
   - Add new zone action is displayed.
   - Zones list and its table are displayed.
13. Open the Countries tab.
14. Verify the Countries page structure:
   - Page heading is displayed.
   - Add new country action is displayed.
   - Countries list and its table are displayed.
15. Open the States tab.
16. Verify the States page structure:
   - Page heading is displayed.
   - Add new state action is displayed.
   - States list and its table are displayed.
17. Open Improve > International > Taxes.
18. Open the Taxes tab.
19. Verify the Taxes page structure:
   - Page heading is displayed.
   - Add new tax action is displayed.
   - Taxes list and its table are displayed.
20. Open the Tax Rules tab.
21. Verify the Tax Rules page structure:
   - Page heading "Tax Rules" is displayed.
   - Add new tax rules group action is displayed.
   - Tax rules table is displayed with ID, Name, and Enabled columns, and its filter row with a Search button.
22. Open Improve > International > Translations.
23. Verify the Translations page structure:
   - Page heading is displayed.
   - The main translation controls and action are displayed: block with KPI cards (Enabled Languages, Main Country, Front office Translations) and sections "Modify translations", "Add / Update a language", "Export a language" and "Copy".

**Expected result**

- The four International menu items are reachable:
  - Localization
  - Locations
  - Taxes
  - Translations
- Localization exposes the tabs Localization, Languages, Currencies, and Geolocation.
- Locations exposes the tabs Zones, Countries, and States.
- Taxes exposes the tabs Taxes and Tax Rules.
- Translations has no top-level tab and is inspected directly.
- Every visited page displays its heading, main content, and primary actions or controls.
- Navigation between the pages and tabs completes without an error.

**Notes**

- State change: none.
- Cleanup: none required.
- Parallel execution: this scenario only reads page structure and can run in parallel with non-mutating scenarios.
- Profile difference (narrow viewports, below 1024px): the legacy pages Countries, States, and Tax Rules do not render their "Add new ..." action at all. Their add-action checks (steps 14, 16, and 21) are only verified on tablet-wide and desktop viewports, and skipped with a recorded Allure step on narrow profiles.
- On narrow viewports the Symfony pages (Languages, Currencies, Zones, Taxes) show their "Add new ..." action inside the floating add menu. The check verifies that the floating add button is displayed and that the action is present in its menu, without expanding the menu, because an expanded menu covers the page tabs.
