### BO-STRUCT-MOD-01 - `Improve > Modules` menu pages structure

**Purpose**

Verify that the `Improve > Modules` menu pages (Module Manager, Alerts and Updates) are reachable and expose their main page elements, sub-tabs and controls.

**Profiles restrictions**

None. Viewport-specific action placement is listed in the Viewport differences section.

**Preconditions**

- Back office is available.
- The user is logged in with the demo back-office account used by BO-STRUCT-DASH-01.

**Scenario**

1. Expand the **Modules** item in the Improve section of the sidebar. On narrow viewports, open the **menu** drawer first and expand **Modules** there.
2. Verify that the submenu lists **Module Manager**.
3. Open the **Module Manager** submenu item.
4. Verify the Module Manager page structure:
   - Page heading "Module manager" is displayed.
   - **Upload a module** action and **Help** link are displayed.
   - Sub-tabs **Modules**, **Alerts** and **Updates** are displayed; **Modules** is selected.
   - Search field is displayed.
   - **Category** filter and **Status** filter are displayed.
   - **Bulk actions** control is displayed.
   - Module list is displayed. Each module card shows its image, name, version, author, description, a state action button and a dropdown toggle.
5. Open the **Alerts** sub-tab.
6. Verify the Alerts page structure:
   - Page heading "Module notifications" is displayed.
   - Sub-tabs **Modules**, **Alerts** and **Updates** are displayed; **Alerts** is selected.
   - **Upload a module** action and **Help** link are displayed.
   - Module notification list is displayed.
7. Open the **Updates** sub-tab.
8. Verify the Updates page structure:
   - Page heading "Module notifications" is displayed.
   - Sub-tabs **Modules**, **Alerts** and **Updates** are displayed; **Updates** is selected.
   - **Upload a module** action and **Help** link are displayed.
   - The update summary "modules to update" with the **Upgrade All** control is displayed.
   - Each module card shows its name, the current and the new version, a "Upgrade available" label and an **Upgrade** button.

**Expected result**

- The Improve > Modules submenu lists Module Manager.
- The Module Manager, Alerts and Updates pages display their headings, sub-tabs and main content.
- The Module Manager exposes its search, filters, bulk actions and module list.
- The Updates page exposes the update summary, **Upgrade All** and the per-module **Upgrade** controls.
- Navigation between the pages and sub-tabs completes without an error.

**Viewport differences**

| Element | Desktop (1280px) | Tablet (768px) | Mobile (375px) |
|---|---|---|---|
| **Upload a module** and **Help** | Displayed in the header | Displayed in the header | Displayed in the floating **add** menu |

**Notes**

- Structure check only: the scenario does not assert module counts, module names, versions, alert or update counters, or the enabled/disabled state of any module.
- The scenario does not click **Upgrade All**, any **Upgrade** button, any module state button, the **Bulk actions** options, or **Upload a module**. No module is installed, upgraded, enabled or disabled.
- State change: none.
- Cleanup: none required.
- Parallel execution: read-only. Module state is global, so the scenario must not run concurrently with BO-MOD-01 that changes module state, and it does not change state itself.

---

### BO-STRUCT-DES-01 - `Improve > Design` menu pages structure

**Purpose**

Verify that the `Improve > Design` menu pages (Theme & Logo, Email Theme, Pages, Positions, Image Settings and Link List) are reachable and expose their main page elements, sub-tabs and controls.

**Profiles restrictions**

None. Viewport-specific action placement is listed in the Viewport differences section.

**Preconditions**

- Back office is available.
- The user is logged in with the demo back-office account used by BO-STRUCT-DASH-01.

**Scenario**

1. Expand **Design** in the Improve section of the sidebar. On narrow viewports, open the **menu** drawer first and expand **Design** there.
2. Verify that the submenu lists **Theme & Logo**, **Email Theme**, **Pages**, **Positions**, **Image Settings** and **Link List**.
3. Open the **Theme & Logo** submenu item.
4. Verify the Theme & Logo page structure:
   - Page heading "Theme & Logo > Theme" is displayed.
   - **Add new theme**, **Export current theme** and **Help** are displayed.
   - Sub-tabs **Theme & Logo**, **Pages Configuration** and **Advanced Customization** are displayed; **Theme & Logo** is selected.
   - "Adaptation to Right-to-Left languages" section is displayed with the Generate RTL stylesheet options Yes and No and a **Save** action.
   - "Logo" section is displayed with the header logo, mail logo and favicon upload controls and a **Save** action.
   - "My theme for PrestaShop shop" section is displayed with the installed themes and the current theme marked.
5. Open the **Pages Configuration** sub-tab.
6. Verify the Pages Configuration page structure:
   - Page heading "Pages Configuration" is displayed, with **Help**.
   - Sub-tab **Pages Configuration** is selected.
   - Page selector buttons **Homepage**, **Category page** and **Product page** are displayed.
   - Expandable content block list is displayed for the selected page.
7. Open the **Advanced Customization** sub-tab.
8. Verify the Advanced Customization page structure:
   - Page heading "Advanced Customization" is displayed, with **Help**.
   - Sub-tab **Advanced Customization** is selected.
   - Three numbered steps are displayed: download the current theme, edit the child theme and upload the child theme.
   - **Upload child theme** control and the parent/child theme documentation link are displayed.
   - Information alert about overriding the theme CSS and HTML is displayed.
9. Open the **Email Theme** submenu item.
10. Verify the Email Theme page structure:
    - Page heading "Email Theme" is displayed, with **Help**.
    - "Configuration" section is displayed with the default email theme selector and a **Save** action.
    - "Generate emails" section is displayed with the email theme and language selectors, the overwrite option and a **Generate emails** control.
    - "Translate emails" section is displayed with the language selector and a **Translate emails** control.
    - "Email themes" table is displayed with columns Name and Actions.
11. Open the **Pages** submenu item.
12. Verify the Pages page structure:
    - Page heading "Pages" is displayed.
    - **Add new page category**, **Add new page** and **Help** are displayed.
    - Categories list and its **Settings** control are displayed.
    - "Pages in category" list is displayed with a **Bulk actions** control and columns ID, URL, Title, Meta title, Position, Displayed and Actions.
13. Open the **Positions** submenu item.
14. Verify the Positions page structure:
    - Page heading "Positions" is displayed.
    - **Transplant a module** and **Help** are displayed.
    - Hook list is displayed. Each hook shows its name, description, module count and the modules attached to it, with **Edit** and actions controls.
15. Open the **Image Settings** submenu item.
16. Verify the Image Settings page structure:
    - Page heading "Image Settings" is displayed.
    - **Add new image type** and **Help** are displayed.
    - Information notice about the default image settings is displayed.
    - `Image Settings (XXX)` list and its **Settings** control are displayed.
    - Table columns are displayed: ID, Name, Width, Height, Products, Categories, Brands, Suppliers, Stores and Actions.
17. Open the **Link List** submenu item.
18. Verify the Link List page structure:
    - Page heading "Link List" is displayed.
    - **New block** and **Help** are displayed.
    - Blocks are grouped by hook. Each group shows its heading with the block count and a table with columns ID, Name of the block, Position and Actions.

**Expected result**

- The Improve > Design submenu lists Theme & Logo, Email Theme, Pages, Positions, Image Settings and Link List.
- Theme & Logo, Pages Configuration and Advanced Customization display their sub-tabs, and each sub-tab opens its own page with its heading.
- Every visited page displays its heading and main content.
- The Theme & Logo, Pages, Positions and Link List pages expose their add or create actions, and Image Settings exposes **Add new image type**.
- The Pages Configuration, Advanced Customization and Email Theme pages expose no add action.
- Navigation between the pages and sub-tabs completes without an error.

**Viewport differences**

| Element | Desktop (1280px) | Tablet (768px) | Mobile (375px) |
|---|---|---|---|
| Theme & Logo: **Add new theme**, **Export current theme**, **Help** | Displayed in the header | Displayed in the header | Floating **add** button is displayed |
| Pages: **Add new page category**, **Add new page**, **Help** | Displayed in the header | Displayed in the header | Floating **add** button is displayed |
| Positions: **Transplant a module**, **Help** | Displayed in the header | Displayed in the header | Floating **add** button is displayed |
| Link List: **New block**, **Help** | Displayed in the header | Displayed in the header | Floating **add** button is displayed |
| Email Theme: **Help** | Displayed in the header | Displayed in the header | Floating **add** button is displayed |
| Pages Configuration: **Help** | Displayed in the header | Inside the **Menu** toggle | Inside the **Menu** toggle |
| Advanced Customization: **Help** | Displayed in the header | Inside the **Menu** toggle | Inside the **Menu** toggle |
| Image Settings: **Add new image type**, **Help** | Displayed in the header | Inside the **Menu** toggle | Inside the **Menu** toggle |

**Notes**

- Structure check only: the scenario does not assert theme names, logo files, hook names, module counts, image type sizes or block contents.
- No file is uploaded. The **Choose file(s)** and **Upload child theme** controls are displayed but not used.
- The **Generate emails**, **Translate emails** and **Save** actions are not clicked. Generating or translating emails rewrites email template files.
- The **Transplant a module**, **New block** and **Add new image type** actions are displayed but not opened.
- State change: none.
- Cleanup: none required.
- Parallel execution: read-only. Theme, logo, email and hook settings are global shop state, so the scenario must not run concurrently with any scenario that changes them.

---

### BO-STRUCT-SHIP-01 - `Improve > Shipping` menu pages structure

**Purpose**

Verify that the `Improve > Shipping` menu pages (Carriers and Preferences) and the add-carrier form are reachable and expose their main page elements, sections and controls.

**Profiles restrictions**

None. Viewport-specific action placement is listed in the Viewport differences section.

**Preconditions**

- Back office is available.
- The user is logged in with the demo back-office account used by BO-STRUCT-DASH-01.

**Scenario**

1. Expand **Shipping** in the Improve section of the sidebar. On narrow viewports, open the **menu** drawer first and expand **Shipping** there.
2. Verify that the submenu lists **Carriers** and **Preferences**.
3. Open the **Carriers** submenu item.
4. Verify the Carriers page structure:
   - Page heading "Carriers" is displayed.
   - **Add new carrier** action and **Help** link are displayed.
   - Carriers list header with its count and its **Settings** control is displayed.
   - Table columns are displayed: ID, Name, Logo, Delay, Status, Free Shipping, Position and Actions.
   - Filter row is displayed with fields for ID, name, delay, position, status and free shipping, and with a **Search** control.
   - Each row exposes a selection checkbox and an actions menu.
   - **Bulk actions** control is displayed.
5. Open the **Add new carrier** form without saving it.
6. Verify the add-carrier form structure:
   - Page heading "Carriers" is displayed.
   - Required **Company** and **Transit time** fields are displayed.
   - **Logo** upload control is displayed.
   - Status options Yes and No are displayed, with Yes selected.
   - **Apply shipping cost** options Yes and No are displayed, with No selected.
   - **Shipping and handling** options Yes and No are displayed, with Yes selected.
   - **Maximum package weight** field is displayed.
   - Zone checkboxes, the **Group access** table and the **Tax** selector are displayed.
   - **Save** and **Cancel** controls are displayed.
7. Open the **Preferences** submenu item.
8. Verify the Preferences page structure:
   - Page heading "Preferences" is displayed.
   - "Handling" section is displayed with the handling charges, free shipping price threshold and free shipping weight threshold fields, and a **Save** action.
   - "Carrier options" section is displayed with the **Default carrier**, **Sort by** and **Order by** controls, and a **Save** action.

**Expected result**

- The Improve > Shipping submenu lists Carriers and Preferences.
- The Carriers page displays its list, columns, filter row and bulk actions.
- The add-carrier form displays its required fields, options, zone and group access sections, and its **Save** and **Cancel** controls, without saving a carrier.
- The Preferences page displays its Handling and Carrier options sections, each with a **Save** action.
- Navigation between the pages and the form completes without an error.

**Viewport differences**

| Element | Desktop (1280px) | Tablet (768px) | Mobile (375px) |
|---|---|---|---|
| Carriers: **Add new carrier** and **Help** | Displayed in the header | Inside the **Menu** toggle | Inside the **Menu** toggle |
| Preferences: **Help** | Displayed in the header | Displayed in the header | Floating **add** button is displayed |

**Notes**

- Structure check only: the scenario does not assert carrier counts, carrier names, delays, prices, zones or group values.
- The add-carrier form is opened only to check its structure. It is not submitted, so no carrier is created.
- The Preferences **Save** actions are not clicked. Shipping preferences are global shop settings.
- State change: none.
- Cleanup: none required.
- Parallel execution: read-only. Shipping configuration is global, so the scenario must not run concurrently with any scenario that changes carriers or shipping preferences.

---

### BO-STRUCT-PAY-01 - `Improve > Payment` menu pages structure

**Purpose**

Verify that the `Improve > Payment` menu pages (Payment Methods and Preferences) are reachable and expose their main page elements, sections and controls.

**Profiles restrictions**

None. Viewport-specific action placement is listed in the Viewport differences section.

**Preconditions**

- Back office is available.
- The user is logged in with the demo back-office account used by BO-STRUCT-DASH-01.

**Scenario**

1. Expand **Payment** in the Improve section of the sidebar. On narrow viewports, open the **menu** drawer first and expand **Payment** there.
2. Verify that the submenu lists **Payment Methods** and **Preferences**.
3. Open the **Payment Methods** submenu item.
4. Verify the Payment Methods page structure:
   - Page heading "Payment Methods" is displayed, with **Help**.
   - "Active payment" section is displayed with the payment module cards. Each card shows the module name, version, description and a **Configure** link.
5. Open the **Preferences** submenu item.
6. Verify the Preferences page structure:
   - Page heading "Preferences" is displayed, with **Help**.
   - Information alert explaining the check mark for each payment module is displayed.
   - "Currency restrictions" section is displayed with a table of payment modules and a **Save** action.
   - "Group restrictions" section is displayed with a table of payment modules and a **Save** action.
   - "Country restrictions" section is displayed with a table of payment modules and a **Save** action.
   - "Carrier restrictions" section is displayed with a table of payment modules and a **Save** action.

**Expected result**

- The Improve > Payment submenu lists Payment Methods and Preferences.
- The Payment Methods page displays its active payment section with the payment module cards.
- The Preferences page displays its information alert and its four restriction sections, each with a **Save** action.
- Neither page exposes an add action.
- Navigation between the pages completes without an error.

**Viewport differences**

| Element | Desktop (1280px) | Tablet (768px) | Mobile (375px) |
|---|---|---|---|
| **Help** on Payment Methods and Preferences | Displayed in the header | Displayed in the header | Floating **add** button is displayed |

**Notes**

- Structure check only: the scenario does not assert payment module names, versions, counts or restriction values.
- The **Configure** links, the restriction checkboxes and the **Save** actions are not used. Module configuration and payment restrictions are global shop settings.
- State change: none.
- Cleanup: none required.
- Parallel execution: read-only. Payment configuration is global, so the scenario must not run concurrently with any scenario that changes payment modules or restrictions.

---

### BO-STRUCT-INT-01 - `Improve > International` menu pages structure

**Purpose**

Verify that the `Improve > International` menu pages (Localization, Locations, Taxes and Translations) and their sub-tabs are reachable and expose their main page elements, sections and controls.

**Profiles restrictions**

None. Viewport-specific action placement is listed in the Viewport differences section.

**Preconditions**

- Back office is available.
- The user is logged in with the demo back-office account used by BO-STRUCT-DASH-01.

**Scenario**

1. Expand **International** in the Improve section of the sidebar. On narrow viewports, open the **menu** drawer first and expand **International** there.
2. Verify that the submenu lists **Localization**, **Locations**, **Taxes** and **Translations**.
3. Open the **Localization** submenu item.
4. Verify the Localization page structure:
   - Page heading "Localization" is displayed, with **Help**.
   - Sub-tabs **Localization**, **Languages**, **Currencies** and **Geolocation** are displayed; **Localization** is selected.
   - "Import a localization pack" section is displayed with its file field and an **Import** control.
   - "Configuration" section is displayed with the default language, set language from browser, default country, set default country from browser language, default currency and time zone controls, and a **Save** action.
   - "Local units" section is displayed with the weight, distance, volume and dimension unit fields, and a **Save** action.
   - "Advanced" section is displayed with the language identifier and country identifier fields, and a **Save** action.
5. Open the **Languages** sub-tab.
6. Verify the Languages page structure:
   - Page heading "Languages" is displayed, with **Add new language** and **Help**.
   - Information alert about deleting a language is displayed.
   - `Languages (XXX)` list, its **Settings** control and its table are displayed.
   - **Bulk actions** control is displayed and disabled while no row is selected.
   - Table columns are displayed: ID, Flag, Name, ISO code, Language code, Date format, Date format (full), Enabled and Actions.
   - Pagination is displayed with the page range and the **Items per page** control.
7. Open the **Currencies** sub-tab.
8. Verify the Currencies page structure:
   - Page heading "Currencies" is displayed, with **Add new currency** and **Help**.
   - `Currencies (XXX)` list and its **Settings** control are displayed.
   - Table columns are displayed: ID, Currency, Symbol, ISO code, Exchange rate, Enabled and Actions.
9. Open the **Geolocation** sub-tab.
10. Verify the Geolocation page structure:
    - Page heading "Geolocation" is displayed, with **Help**.
    - Information alert with the geolocation data source link is displayed.
    - "Geolocation by IP address" section is displayed with the Yes and No options and a **Save** action.
    - "Options" section is displayed with the restricted-countries and other-countries behaviour selectors and the countries table, and a **Save** action.
    - "IP address whitelist" section is displayed with the whitelisted IP addresses field and a **Save** action.
11. Open **Locations** from the sidebar and verify the **Zones** page:
    - Page heading "Zones" is displayed, with **Add new zone** and **Help**.
    - Sub-tabs **Zones**, **Countries** and **States** are displayed; **Zones** is selected.
    - `Zones (XXX)` list and its **Settings** control are displayed.
    - Table columns are displayed: ID, Zone, Enabled and Actions.
12. Open the **Countries** sub-tab.
13. Verify the Countries page structure:
    - Page heading "Countries" is displayed, with **Add new country** and **Help**.
    - Sub-tabs **Zones**, **Countries** and **States** are displayed; **Countries** is selected.
    - Table is displayed with columns ID, Country, ISO code, Call prefix, Zone, Enabled and Actions, and a filter row with a **Search** control.
14. Open the **States** sub-tab.
15. Verify the States page structure:
    - Page heading "States" is displayed, with **Add new state** and **Help**.
    - Sub-tabs **Zones**, **Countries** and **States** are displayed; **States** is selected.
    - Table is displayed with columns ID, Name, ISO code, Zone, Country, Enabled and Actions, and a filter row with a **Search** control.
16. Open the **Taxes** submenu item.
17. Verify the Taxes page structure:
    - Page heading "Taxes" is displayed, with **Add new tax** and **Help**.
    - Sub-tabs **Taxes** and **Tax Rules** are displayed; **Taxes** is selected.
    - `Taxes (XXX)` list and its **Settings** control are displayed.
    - Table columns are displayed: ID, Name, Rate, Enabled and Actions.
18. Open the **Tax Rules** sub-tab.
19. Verify the Tax Rules page structure:
    - Page heading "Tax Rules" is displayed, with **Add new tax rules group** and **Help**.
    - Table is displayed with columns ID, Name, Enabled and Actions, and a filter row with a **Search** control.
20. Open the **Translations** submenu item.
21. Verify the Translations page structure:
    - Page heading "Translations" is displayed, with **Help**.
    - KPI block is displayed with the cards Enabled Languages, Main Country and Front office Translations.
    - Sections "Modify translations", "Add / Update a language", "Export a language" and "Copy" are displayed.
    - The **Export** control in the "Export a language" section is displayed.

**Expected result**

- The Improve > International submenu lists Localization, Locations, Taxes and Translations.
- Localization exposes the sub-tabs Localization, Languages, Currencies and Geolocation.
- Locations exposes the sub-tabs Zones, Countries and States.
- Taxes exposes the sub-tabs Taxes and Tax Rules.
- Translations has no sub-tab and is inspected directly.
- Every visited page displays its heading, main content and primary actions or controls.
- Navigation between the pages and sub-tabs completes without an error.

**Viewport differences**

| Element | Desktop (1280px) | Tablet (768px) | Mobile (375px) |
|---|---|---|---|
| Localization, Languages, Currencies, Geolocation, Zones, Taxes: page actions and **Help** | Displayed in the header | Displayed in the header | Floating **add** button is displayed |
| Countries, States, Tax Rules: page actions and **Help** | Displayed in the header | Inside the **Menu** toggle | Inside the **Menu** toggle |
| Translations: **Help** | Displayed in the header | Displayed in the header | Floating **add** button is displayed |
| Geolocation information alert | Displayed with its source link | Displayed with its source link | Displayed with a **Read More** control |

**Notes**

- Structure check only: the scenario does not assert language, currency, zone, country, state, tax or translation counts, row contents, KPI values or pagination ranges.
- The **Import**, **Save**, **Add / Update a language**, **Export**, **Copy** and **Modify** controls are displayed but not used. Language packs, languages, translations, currencies and geolocation settings are global shop state.
- The Countries, States and Tax Rules pages keep their add action inside the **Menu** toggle on narrow viewports. 
- State change: none.
- Cleanup: none required.
- Parallel execution: read-only. The scenario reads International pages but does not change them. Localization, location and tax settings are global, so they must not change during the run.
