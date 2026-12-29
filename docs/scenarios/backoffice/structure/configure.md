### BO-STRUCT-SHOP-01 - Configure > Shop Parameters menu pages structure

**Purpose**

Verify that the Configure > Shop Parameters menu pages (General, Order Settings, Product Settings, Customer Settings, Contact, Traffic & SEO and Search) and their sub-tabs are reachable and expose their main page elements, sections and controls.

**Profiles restrictions**

None. Viewport-specific action placement is listed in the Viewport differences section.

**Preconditions**

- Back office is available.
- The user is logged in with the demo back-office account used by BO-STRUCT-DASH-01.

**Scenario**

1. Expand **Shop Parameters** in the Configure section of the sidebar. On narrow viewports, open the **menu** drawer first and expand **Shop Parameters** there.
2. Verify that the submenu lists **General**, **Order Settings**, **Product Settings**, **Customer Settings**, **Contact**, **Traffic & SEO** and **Search**.
3. Open the **General** submenu item.
4. Verify the General page structure:
   - Page heading "Preferences" is displayed, with **Help**.
   - Sub-tabs **General** and **Maintenance** are displayed; **General** is selected.
   - "General" section is displayed with the SSL, front office security, iframe, HTMLPurifier, round mode, round type, suppliers, brands, best sellers and multistore options, the main activity selector and a **Save** action.
   - The **Enable SSL on all pages** option is displayed as disabled.
5. Open the **Maintenance** sub-tab.
6. Verify the Maintenance page structure:
   - Page heading "Maintenance" is displayed, with **Help**.
   - Sub-tab **Maintenance** is selected.
   - "General" section is displayed with the Enable store and Enable store for logged-in employees options, the Maintenance IP field with its **Add my IP** control, the maintenance message editor and a **Save** action.
7. Open the **Order Settings** submenu item.
8. Verify the Order settings page structure:
   - Page heading "Order settings" is displayed, with **Help**.
   - Sub-tabs **Order Settings** and **Statuses** are displayed; **Order Settings** is selected.
   - "General" section is displayed with the final summary, guest checkout, reordering, minimum purchase total, shipping recalculation, delayed shipping, terms of service, terms page selector and backorder status controls, and a **Save** action.
   - "Gift options" section is displayed with the gift wrapping, gift-wrapping price, gift-wrapping tax and recycled packaging controls, and a **Save** action.
9. Open the **Product Settings** submenu item.
10. Verify the Product Settings page structure:
    - Page heading "Product Settings" is displayed, with **Help**.
    - "General product settings" section is displayed with a **Save** action.
    - "Product page" section is displayed with a **Save** action.
    - "Products stock" section is displayed with the in-stock, out-of-stock and delivery-time label fields and a **Save** action.
    - "Pagination" section is displayed with the default order method selector and a **Save** action.
11. Open the **Customer Settings** submenu item.
12. Verify the Customers settings page structure:
    - Page heading "Customers" is displayed, with **Help**.
    - Sub-tabs **Groups** and **Titles** are displayed.
    - "General" section is displayed with the registration email, password reset delay, B2B mode, birth date, partner offers and affiliate options, and a **Save** action.
13. Open the **Contact** submenu item.
14. Verify the Contacts page structure:
    - Page heading "Contacts" is displayed, with **Add new contact** and **Help**.
    - Sub-tabs **Contacts** and **Stores** are displayed; **Contacts** is selected.
    - `Contacts (XXX)` list and its **Settings** control are displayed.
    - Table columns are displayed: ID, Title, Email address, Description and Actions.
15. Open the **Stores** sub-tab.
16. Verify the Stores page structure:
    - Page heading "Stores" is displayed, with **Add new store** and **Help**.
    - Sub-tabs **Contacts** and **Stores** are displayed; **Stores** is selected.
    - Table is displayed with columns ID, Name, Address, City, Zip/Postal code, State, Country, Phone, Fax, Enabled and Actions, and a filter row with a **Search** control.
17. Open the **Traffic & SEO** submenu item.
18. Verify the SEO & URLs page structure:
    - Page heading "SEO & URLs" is displayed, with **Add a new page** and **Help**.
    - Sub-tabs **SEO & URLs** and **Search Engines** are displayed; **SEO & URLs** is selected.
    - "SEO & URLs" list with its **Settings** control, pagination and a filter row with a **Search** control is displayed.
    - "Set up URLs" section is displayed with the friendly URL, accented URL, canonical redirect and Apache options, and a **Save** action.
    - "Set shop URL" section is displayed with the shop domain, SSL domain and base URI fields, and a **Save** action.
    - "Schema of URLs" section is displayed with the route fields for products, categories, suppliers, brands, pages, page categories and modules, and a **Save** action.
    - "SEO options" section is displayed.
19. Open the **Search Engines** sub-tab.
20. Verify the Search Engines page structure:
    - Page heading "Search Engines" is displayed, with **Add new search engine** and **Help**.
    - Sub-tabs **SEO & URLs** and **Search Engines** are displayed; **Search Engines** is selected.
    - `Search Engines (XXX)` list and its **Settings** control are displayed.
    - Table columns are displayed: ID, Server, GET variable and Actions, and a filter row is displayed.
21. Open the **Search** submenu item.
22. Verify the Search page structure:
    - Page heading "Search" is displayed, with **Add new alias** and **Help**.
    - Sub-tabs **Search** and **Tags** are displayed; **Search** is selected.
    - `Search (XXX)` alias list with its toolbar and a filter row is displayed.
    - Indexation section is displayed with the automatic indexing option and a **Save** action.
    - Stop words section is displayed with a language selector and a **Save** action.
    - Weight section is displayed with the search weight fields and a **Save** action.
23. Open the **Tags** sub-tab.
24. Verify the Tags page structure:
    - Page heading "Tags" is displayed, with **Add new tag** and **Help**.
    - Sub-tabs **Search** and **Tags** are displayed; **Tags** is selected.
    - Table is displayed with columns ID, Language, Name, Products and Actions, and a filter row.

**Expected result**

- The Configure > Shop Parameters submenu lists General, Order Settings, Product Settings, Customer Settings, Contact, Traffic & SEO and Search.
- The General, Order Settings, Customer Settings, Contact, Traffic & SEO and Search pages expose their sub-tabs, and each sub-tab opens its own page with its heading.
- Every visited page displays its heading and main content.
- Contact, Stores, SEO & URLs, Search Engines, Search and Tags expose their add action; General, Order Settings, Product Settings and Customer Settings expose no add action.
- Each settings page exposes its **Save** action or actions.
- Navigation between the pages and sub-tabs completes without an error.

**Viewport differences**

| Element | Desktop (1280px) | Tablet (768px) | Mobile (375px) |
|---|---|---|---|
| General, Maintenance, Order Settings, Product Settings, Customer Settings: **Help** | Displayed in the header | Displayed in the header | Floating **add** button is displayed |
| Contacts, SEO & URLs, Search Engines: add action and **Help** | Displayed in the header | Displayed in the header | Floating **add** button is displayed |
| Stores, Search, Tags: add action and **Help** | Displayed in the header | Inside the **Menu** toggle | Inside the **Menu** toggle |

**Notes**

- Structure check only: the scenario does not assert shop name, domain, language, currency, carrier, order status, tag, alias, search engine or product counts, nor the values of any setting.
- No setting is saved. The **Save** actions, **Add my IP**, the SEO and URL route fields, and the indexation and weight controls are displayed but not changed.
- Maintenance mode is not enabled or disabled by this scenario. The **Enable store** option is displayed only.
- The Maintenance page logs console errors when it loads in the local environment. This scenario does not assert the browser console. The error is recorded for separate investigation.
- The SSL option on the General page is displayed as disabled in the local environment. The scenario checks its availability only.
- State change: none.
- Cleanup: none required.
- Parallel execution: read-only. Shop Parameters are global shared state, so the scenario must not run concurrently with any scenario that changes them.

---

### BO-STRUCT-ADV-01 - Configure > Advanced Parameters menu pages structure

**Purpose**

Verify that the Configure > Advanced Parameters menu pages (Information, Performance, Administration, E-mail, Import, Team, Database, Logs, Webservice, New & Experimental Features and Security) and their sub-tabs are reachable and expose their main page elements, sections and controls.

**Profiles restrictions**

None. Viewport-specific action placement is listed in the Viewport differences section.

**Preconditions**

- Back office is available.
- The user is logged in with the demo back-office account used by BO-STRUCT-DASH-01.

**Scenario**

1. Expand **Advanced Parameters** in the Configure section of the sidebar. On narrow viewports, open the **menu** drawer first and expand **Advanced Parameters** there.
2. Verify that the submenu lists **Information**, **Performance**, **Administration**, **E-mail**, **Import**, **Team**, **Database**, **Logs**, **Webservice**, **New & Experimental Features** and **Security**.
3. Open the **Information** submenu item.
4. Verify the Information page structure:
   - Page heading "Information" is displayed, with **Help**.
   - Configuration information section is displayed with its reporting note.
   - Server information and Database information sections are displayed with their information rows, including the PrestaShop version, PHP version and server software version values.
   - List of overrides section is displayed with an information alert.
   - Store information, Mail configuration, Your information and Check your configuration sections are displayed.
   - List of changed files section is displayed with an information alert.
5. Open the **Performance** submenu item.
6. Verify the Performance page structure:
   - Page heading "Performance" is displayed, with **Clear cache** and **Help**.
   - Smarty, Debug mode, Modules, Optional features, CCC (Combine, Compress and Cache), Media servers and Caching sections are displayed.
   - Smarty cache, template compilation and cache enablement controls are displayed.
   - Smarty, Debug mode, Optional features, CCC, Media servers and Caching sections expose a **Save** action; Modules exposes a **Disable** action.
7. Open the **Administration** submenu item.
8. Verify the Administration page structure:
   - Page heading "Administration" is displayed, with **Help**.
   - General section is displayed with its administration options and a **Save** action.
   - Upload quota section is displayed with the upload limit fields and a **Save** action.
   - Notifications section is displayed with its notification options and a **Save** action.
9. Open the **E-mail** submenu item.
10. Verify the E-mail page structure:
    - Page heading "E-mail" is displayed, with **Help**.
    - `Email (XXX)` list and its **Settings** control are displayed.
    - Email section is displayed with the **Send emails to** selector, the mail method options including **Sendmail**, the **Log emails** option, the DKIM signing options and a **Save** action.
    - Test your email configuration section is displayed with the **Send a test email to** field and the **Send a test email** action.
11. Open the **Import** submenu item.
12. Verify the Import page structure:
    - Page heading "Import" is displayed, with **Help**.
    - Import section is displayed with the import type selector, the file selection control, the **Choose from history / FTP** control, the language selector, the field separator and multiple value separator fields, the import options and the **Next step** action.
    - Available fields section is displayed with an information alert and the required field legend.
    - Download sample csv files section is displayed with the sample file links.
13. Open the **Team** submenu item.
14. Verify the Employees page structure:
    - Page heading "Employees" is displayed, with **Add new employee** and **Help**.
    - Sub-tabs **Employees**, **Profiles** and **Permissions** are displayed; **Employees** is selected.
    - Information block about employee profiles with a **Learn more** link and a close control is displayed.
    - `Employees (XXX)` list, its **Settings** control, pagination and table are displayed.
    - Table columns are displayed: ID, First name, Last name, Email address, Profile, Active and Actions, and a filter row is displayed.
    - Employee options section is displayed with the password regeneration field, the admin language option and a **Save** action.
15. Open the **Profiles** sub-tab.
16. Verify the Profiles page structure:
    - Page heading "Profiles" is displayed, with **Add new profile** and **Help**.
    - Sub-tabs **Employees**, **Profiles** and **Permissions** are displayed; **Profiles** is selected.
    - `Profiles (XXX)` list and its **Settings** control are displayed.
    - Table columns are displayed: ID, Name and Actions.
17. Open the **Permissions** sub-tab.
18. Verify the Permissions page structure:
    - Page heading "Permissions" is displayed, with **Help**.
    - Sub-tabs **Employees**, **Profiles** and **Permissions** are displayed; **Permissions** is selected.
    - Profile selector lists **SuperAdmin**, **Logistician**, **Translator** and **Salesman**.
    - The SuperAdmin view displays the message "Administrator permissions cannot be modified.".
    - Selecting another profile displays the Menu and Modules permission tables with their permission checkboxes.
19. Open the **Database** submenu item.
20. Verify the SQL Manager page structure:
    - Page heading "SQL Manager" is displayed, with **Add new SQL query** and **Help**.
    - Sub-tabs **SQL Manager** and **DB Backup** are displayed; **SQL Manager** is selected.
    - Alerts about creating a new SQL query and about the SELECT statement are displayed.
    - `SQL Manager (XXX)` list and its **Settings** control are displayed.
    - Settings section is displayed with the multi-statements option and a **Save** action.
21. Open the **DB Backup** sub-tab.
22. Verify the DB Backup page structure:
    - Page heading "DB Backup" is displayed, with **Help**.
    - Sub-tabs **SQL Manager** and **DB Backup** are displayed; **DB Backup** is selected.
    - "Disclaimer before creating a new backup" alert with its create-backup control is displayed.
    - "How to restore a database backup in 10 easy steps" alert is displayed.
    - `DB Backup (XXX)` list is displayed.
    - Backup options section is displayed with the **Ignore statistics tables** and **Drop existing tables during import** options and a **Save** action.
23. Open the **Logs** submenu item.
24. Verify the Logs page structure:
    - Page heading "Logs" is displayed, with **Help**.
    - Severity levels section is displayed with the severity level descriptions.
    - `Logs (XXX)` list, its **Settings** control, pagination and table are displayed.
    - Table columns are displayed: ID, Employee, Severity (1-4), Message, Object type, Object ID, Shop context, Language, Error code, Date and Actions, and a filter row is displayed.
    - Logs by email section is displayed with the minimum severity level selector, the email receivers field and a **Save** action.
25. Open the **Webservice** submenu item.
26. Verify the Webservice page structure:
    - Page heading "Webservice" is displayed, with **Add new webservice key** and **Help**.
    - Information alert about SSL is displayed.
    - `Webservice (XXX)` list and its **Settings** control are displayed.
    - Configuration section is displayed with the webservice enablement and CGI mode options and a **Save** action.
27. Open the **New & Experimental Features** submenu item.
28. Verify the New & Experimental Features page structure:
    - Page heading "New & Experimental Features" is displayed, with **Help**.
    - New features section is displayed with feature switches and a **Save** action.
    - Experimental features section is displayed with feature switches and a **Save** action.
    - Both **Save** actions are displayed as disabled until a feature is changed.
29. Open the **Security** submenu item.
30. Verify the Security page structure:
    - Page heading "Security" is displayed, with **Help**.
    - Sub-tabs **Security**, **Employee Sessions** and **Customer Sessions** are displayed; **Security** is selected.
    - General section is displayed with the back-office token protection options and a **Save** action.
    - Password policy section is displayed with the minimum length and maximum length fields and a **Save** action.
31. Open the **Employee Sessions** sub-tab.
32. Verify the Employee Sessions page structure:
    - Page heading "Employee Sessions" is displayed.
    - Sub-tabs **Security**, **Employee Sessions** and **Customer Sessions** are displayed; **Employee Sessions** is selected.
    - `Employee Sessions (XXX)` list, its **Settings** control, its **Bulk actions** control, pagination and table are displayed.
    - Table columns are displayed: ID, Employee ID, First name, Last name, Email, Last update and Actions, and a filter row is displayed.
    - Outdated sessions section is displayed with a **Clear** control.
33. Open the **Customer Sessions** sub-tab.
34. Verify the Customer Sessions page structure:
    - Page heading "Customer Sessions" is displayed.
    - Sub-tabs **Security**, **Employee Sessions** and **Customer Sessions** are displayed; **Customer Sessions** is selected.
    - `Customer Sessions (XXX)` list, its **Settings** control, its **Bulk actions** control, pagination and table are displayed.
    - Table columns are displayed: ID, Customer ID, First name, Last name, Email, Last update and Actions, and a filter row is displayed.
    - Outdated sessions section is displayed with a **Clear** control.

**Expected result**

- The Configure > Advanced Parameters submenu lists Information, Performance, Administration, E-mail, Import, Team, Database, Logs, Webservice, New & Experimental Features and Security.
- Team exposes the sub-tabs Employees, Profiles and Permissions; Database exposes the sub-tabs SQL Manager and DB Backup; Security exposes the sub-tabs Security, Employee Sessions and Customer Sessions. Each sub-tab opens its own page with its heading.
- Every visited page displays its heading and main content.
- The Information page displays configuration, server and database information, including the PrestaShop, PHP and server software version rows.
- Team, Profiles, SQL Manager and Webservice expose their add actions; Performance exposes **Clear cache**; the remaining pages and sub-tabs expose no add action.
- The settings pages expose their **Save** actions, and the Permissions page displays its profile selector and permission tables.
- Navigation between the pages and sub-tabs completes without an error.

**Viewport differences**

| Element | Desktop (1280px) | Tablet (768px) | Mobile (375px) |
|---|---|---|---|
| Information, Administration, E-mail, Import, DB Backup, Logs, New & Experimental Features, Security, Employee Sessions, Customer Sessions: **Help** | Displayed in the header | Displayed in the header | Floating **add** button is displayed |
| Performance: **Clear cache** and **Help** | Displayed in the header | Displayed in the header | Floating **add** button is displayed |
| Team Employees, Profiles, SQL Manager, Webservice: add action and **Help** | Displayed in the header | Displayed in the header | Floating **add** button is displayed |
| Permissions: **Help** | Displayed in the header | Inside the **Menu** toggle | Inside the **Menu** toggle |

**Notes**

- Structure check only: the scenario does not assert exact system version numbers, row counts, employee, profile, SQL query, log, webservice key, session or feature names or values.
- No setting is saved and no state-changing action is triggered:
  - **Clear cache**, the Performance **Disable** action and the New & Experimental Features **Save** actions are displayed but not clicked.
  - **Send a test email** is displayed but not clicked, so no email is sent.
  - No file is uploaded on the Import page and **Next step** is not clicked; the sample file links are not opened.
  - **Add new employee**, **Add new profile**, **Add new SQL query** and **Add new webservice key** are displayed but not opened.
  - Permissions checkboxes are not changed; the Permissions tab is inspected for structure only.
  - The session **Clear** controls and the DB Backup create-backup control are displayed but not clicked.
- State change: none.
- Cleanup: none required.
- Parallel execution: read-only. Advanced Parameters settings, employees, permissions, webservices and security settings are global shared state, so the scenario must not run concurrently with any scenario that changes them.
