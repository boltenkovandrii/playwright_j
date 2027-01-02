### BO-STRUCT-ORD-01 - `Sell > Orders` menu pages structure

**Purpose**

Verify that the `Sell > Orders` menu pages (Orders, Invoices, Credit Slips, Delivery Slips and Shopping Carts) are reachable and expose their main page elements and controls.

**Profiles restrictions**

None. Viewport-specific expectations are listed in the Viewport differences section.

**Preconditions**

- Back office is available.
- The user is logged in with the demo back-office account used by BO-STRUCT-DASH-01.

**Scenario**

1. Expand the **Orders** item in the Sell section of the sidebar. On narrow viewports, open the **menu** drawer first and expand **Orders** there.
2. Verify that the submenu lists **Orders**, **Invoices**, **Credit Slips**, **Delivery Slips** and **Shopping Carts**.
3. Open the **Orders** submenu item.
4. Verify the Orders page structure:
   - Page heading "Orders" is displayed.
   - **Add new order** action is displayed.
   - KPI block is displayed: Conversion Rate, Abandoned Carts, Average Order Value, Net Profit per Visit.
   - `Orders (XXX)` list, its **Settings** control and its table are displayed.
   - **Bulk actions** control is displayed and disabled while no row is selected.
   - Table columns are displayed: ID, Reference, New client, Delivery, Customer, Total, Payment, Status, Date and Actions.
   - Filter row is displayed with search fields for ID, reference, new client, delivery, customer, total, payment, status and date range, and with **Search** and **Reset** controls.
5. Open the **Invoices** submenu item.
6. Verify the Invoices page structure:
   - Page heading "Invoices" is displayed.
   - "By date" section is displayed with From and To date fields and a **Generate PDF file by date** control.
   - "By order status" section is displayed with the order statuses and a **Generate PDF file by status** control.
   - "Invoice options" section is displayed with its settings and a **Save** action.
   - No "Add new" action is displayed.
7. Open the **Credit Slips** submenu item.
8. Verify the Credit Slips page structure:
   - Page heading "Credit Slips" is displayed.
   - `Credit Slips (XXX)` list, its **Settings** control and its table are displayed.
   - "By date" section is displayed with From and To date fields and a **Generate PDF file by date** control.
   - "Credit slip options" section is displayed with the credit slip prefix field and a **Save** action.
   - No "Add new" action is displayed.
9. Open the **Delivery Slips** submenu item.
10. Verify the Delivery Slips page structure:
    - Page heading "Delivery Slips" is displayed.
    - "Print PDF" section is displayed with From and To date fields and a **Generate PDF** control.
    - "Delivery slip options" section is displayed with the delivery prefix, delivery number and product image settings, and a **Save** action.
11. Open the **Shopping Carts** submenu item.
12. Verify the Shopping Carts page structure:
    - Page heading "Shopping Carts" is displayed.
    - **Export carts** action is displayed.
    - KPI block is displayed: Conversion Rate, Abandoned Carts, Average Order Value, Net Profit per Visitor.
    - `Shopping Carts (XXX)` list and its table are displayed, with columns ID, Order ID, Customer, Total, Carrier, Date and Online.
    - Filter row is displayed with a **Search** control.
     - Each row exposes a **View** action; abandoned cart rows also expose a selection checkbox.

**Expected result**

- The Sell > Orders submenu lists Orders, Invoices, Credit Slips, Delivery Slips and Shopping Carts.
- Every visited page displays its heading and main content.
- The Orders page exposes the **Add new order** action; the Invoices, Credit Slips, Delivery Slips and Shopping Carts pages do not expose an add action.
- The Invoices, Credit Slips and Delivery Slips pages expose their PDF generation controls and their options **Save** actions.
- The Shopping Carts page exposes the **Export carts** action.
- Navigation between the pages completes without an error.

**Viewport differences**

Grid pages are Orders, Invoices, Credit Slips and Delivery Slips. The classic page is Shopping Carts.

| Element | Desktop (1280px) | Tablet (768px) | Mobile (375px) |
|---|---|---|---|
| Page actions, grid pages | Displayed in the header | Displayed in the header | Displayed in the floating **add** menu |
| Page actions, classic page | Displayed in the header | Inside the **Menu** toggle | Inside the **Menu** toggle |

**Notes**

- Structure check only: the scenario does not assert record counts, row contents or pagination. Counts differ between environments.
- The Orders list may open with a filter saved for the employee account, such as an ID filter pre-filled with `5`. The scenario does not change the filter and does not rely on the list contents. Filter behaviour is covered by BO-ORD-01.
- The "Orders" parent item toggles the submenu; the **Orders** submenu item opens the list.
- State change: none. The scenario does not click the PDF generation controls, does not click the **Save** actions of the options forms, and does not use **Export carts**.
- Cleanup: none required.
- Parallel execution: read-only; can run in parallel with other non-mutating scenarios.

---

### BO-STRUCT-CAT-01 - `Sell > Catalog` menu pages structure

**Purpose**

Verify that the `Sell > Catalog` menu pages (Products, Categories, Monitoring, Attributes & Features, Brands & Suppliers, Files, Discounts and Stock) are reachable and expose their main page elements, tabs and controls.

**Profiles restrictions**

None. Viewport-specific expectations are listed in the Viewport differences section.

**Preconditions**

- Back office is available.
- The user is logged in with the demo back-office account used by BO-STRUCT-DASH-01.

**Scenario**

1. Expand the **Catalog** item in the Sell section of the sidebar. On narrow viewports, open the **menu** drawer first and expand **Catalog** there.
2. Verify that the submenu lists **Products**, **Categories**, **Monitoring**, **Attributes & Features**, **Brands & Suppliers**, **Files**, **Discounts** and **Stock**.
3. Open the **Products** submenu item.
4. Verify the Products page structure:
   - Page heading "Products" is displayed.
   - **New product** action is displayed.
   - `Products (XXX)` list, its **Settings** control and its table are displayed.
   - **Filter by categories** control is displayed.
   - Table columns are displayed: ID, Image, Name, Reference, Category, Price (tax excl.), Price (tax incl.), Quantity, Status and Actions.
    - Filter row is displayed with fields for name, reference, category, price range, quantity range and status, and a **Search** control.
5. Open the **Categories** submenu item.
6. Verify the Categories page structure:
   - Page heading "Categories" is displayed.
   - **Add new category** action is displayed.
   - Introductory block "Set categories" with its **Learn more** link is displayed.
   - Category tree with the root "Home" and its **Edit** control is displayed.
   - KPI "Average number of products per category" is displayed.
   - `Categories (XXX)` list, its **Settings** control, **Bulk actions** control and its table are displayed.
   - Table columns are displayed: ID, Name, Description, Products, Position, Displayed and Actions.
   - Filter row is displayed with search fields and a **Search** control.
7. Open the **Monitoring** submenu item.
8. Verify the Monitoring page structure:
   - Page heading "Monitoring" is displayed.
   - "Focus on your catalog" information block is displayed with its **Learn more** link and its close control.
   - Four lists are displayed, each with its heading, **Settings** control and table or empty state:
     - "List of empty categories".
     - "List of products with combinations but without available quantities for sale".
     - "List of products without combinations and without available quantities for sale".
      - "List of disabled products", with **Bulk actions** when products are present.
   - No "Add new" action is displayed.
9. Open the **Attributes & Features** submenu item.
10. Verify the Attributes page structure:
    - Page heading "Attributes" is displayed.
    - **Add new attribute** and **Add new value** actions are displayed.
    - Sub-tabs **Attributes** and **Features** are displayed; **Attributes** is selected.
    - `Attributes (XXX)` list and its table are displayed, with columns ID, Name, Values, Position and Actions.
11. Open the **Features** sub-tab.
12. Verify the Features page structure:
    - Page heading "Features" is displayed.
    - **Add new feature** and **Add new feature value** actions are displayed.
    - Features list and its table are displayed, with columns ID, Name, Values, Position and Actions.
    - Filter row is displayed with a **Search** control.
    - **Bulk actions** control is displayed.
13. Open the **Brands & Suppliers** submenu item.
14. Verify the Brands page structure:
    - Page heading "Brands" is displayed.
    - **Add new brand** and **Add new brand address** actions are displayed.
    - Sub-tabs **Brands** and **Suppliers** are displayed; **Brands** is selected.
    - An alert block is displayed above the list.
    - `Brands (XXX)` list, its **Settings** control, **Bulk actions** control and its table are displayed, with columns ID, Logo, Name and Addresses.
15. Open the **Suppliers** sub-tab.
16. Verify the Suppliers page structure:
    - Page heading "Suppliers" is displayed.
    - **Add new supplier** action is displayed.
    - Alert about supplier display being disabled is displayed.
    - `Suppliers (XXX)` list, its **Settings** control, **Bulk actions** control and its table are displayed, with columns ID, Logo, Name and Number of products.
17. Open the **Files** submenu item.
18. Verify the Files page structure:
    - Page heading "Files" is displayed.
    - **Add new file** action is displayed.
    - `Files (XXX)` list and its **Settings** control are displayed.
    - Either the table with its columns or the empty state is displayed. The empty state shows the **Learn more** link and an **Add new file** link.
19. Open the **Discounts** submenu item.
20. Verify the Discounts page structure:
    - Page heading "Cart Rules" is displayed.
    - **Add new cart rule** action is displayed.
    - Table is displayed with columns ID, Name, Priority, Code, Quantity, Expiration date, Status and Actions, or the "No records found" state.
21. Open the **Stock** submenu item.
22. Verify the Stock page structure:
    - Page heading "Stock management" is displayed.
    - Tabs **Stock** and **Movements** are displayed; **Stock** is selected.
    - On the Stock tab: table is displayed with columns ID, Product name, Reference, Supplier, Status, Physical, Reserved, Available and Edit quantity, and the **Apply new quantity** control is displayed and disabled while no row is selected.
23. Open the **Movements** tab.
24. Verify the Movements tab structure:
    - Page heading "Stock management" is displayed and the **Movements** tab is selected.
    - Table is displayed with columns ID, Product name, Reference, Type, Quantity, Date & Time and Employee.

**Expected result**

- The Sell > Catalog submenu lists Products, Categories, Monitoring, Attributes & Features, Brands & Suppliers, Files, Discounts and Stock.
- Every visited page displays its heading and main content.
- Pages with an add action expose it: Products (**New product**), Categories (**Add new category**), Attributes (**Add new attribute**, **Add new value**), Features (**Add new feature**, **Add new feature value**), Brands (**Add new brand**, **Add new brand address**), Suppliers (**Add new supplier**), Files (**Add new file**), Discounts (**Add new cart rule**).
- Monitoring, Stock and Movements expose no add action.
- Attributes & Features, Brands & Suppliers and Stock expose their sub-tabs, and each tab opens its own page with its heading.
- Navigation between the pages and tabs completes without an error.

**Viewport differences**

Grid pages are Products, Categories, Monitoring, Brands, Suppliers, Files and Stock. Classic pages are Attributes, Features and Discounts. Pages without an add action (Monitoring, Stock) have no page actions to check.

| Element | Desktop (1280px) | Tablet (768px) | Mobile (375px) |
|---|---|---|---|
| Page actions, grid pages | Displayed in the header | Displayed in the header | Displayed in the floating **add** menu |
| Page actions, classic pages | Displayed in the header | Inside the **Menu** toggle | Inside the **Menu** toggle |

**Notes**

- Structure check only: the scenario does not assert product, category, brand, supplier, file, cart rule or stock counts, row contents, or pagination. Counts differ between environments.
- The Products grid may open with a filter saved for the employee account, such as a product name filter pre-filled with a value from earlier test data. The scenario does not change the filter and does not rely on the list contents. Filtering behaviour is covered by BO-CAT-01.
- The Discounts menu item opens the page with the heading "Cart Rules". The scenario checks the heading as shown by the application.
- The Suppliers alert depends on the store configuration (supplier display). The scenario checks that the alert is displayed and does not change the setting.
- State change: none. The scenario does not create, edit or delete catalog records, does not toggle product states, does not change stock quantities and does not use export controls.
- Cleanup: none required.
- Parallel execution: read-only; can run in parallel with other non-mutating scenarios.

---

### BO-STRUCT-CUST-01 - `Sell > Customers` menu pages structure

**Purpose**

Verify that the `Sell > Customers` menu pages (Customers and Addresses) and their add forms are reachable and expose their main page elements and controls.

**Profiles restrictions**

None. Viewport-specific expectations are listed in the Viewport differences section.

**Preconditions**

- Back office is available.
- The user is logged in with the demo back-office account used by BO-STRUCT-DASH-01.

**Scenario**

1. Expand the **Customers** item in the Sell section of the sidebar. On narrow viewports, open the **menu** drawer first and expand **Customers** there.
2. Verify that the submenu lists **Customers** and **Addresses**.
3. Open the **Customers** submenu item.
4. Verify the Customers page structure:
   - Page heading "Manage your Customers" is displayed, with **Help**.
   - **Add new customer** action is displayed.
   - Information block "Administrate your customers" with its **Learn more** link is displayed.
   - KPI block is displayed with the cards Customers, Average Age, Orders per Customer and Newsletter Registrations, and its refresh control.
   - `Manage your Customers (XXX)` list, its **Settings** control and its table are displayed.
   - **Bulk actions** control is displayed and disabled while no row is selected.
   - Table columns are displayed: ID, Social title, First name, Last name, Email address, Group, Sales, Enabled, Newsletter, Partner offers, Registration, Last visit and Actions.
   - Filter row is displayed with search fields and a **Search** control.
    - When the customer list spans multiple pages, pagination is displayed with the page range, page count and **Items per page** control. It may be absent when all customers fit on one page.
5. Open the **Addresses** submenu item.
6. Verify the Addresses page structure:
   - Page heading "Addresses" is displayed, with **Help**.
   - **Add new address** action is displayed.
   - `Addresses (XXX)` list, its **Settings** control and its table are displayed.
   - **Bulk actions** control is displayed and disabled while no row is selected.
   - Table columns are displayed: ID, First name, Last name, Address, Zip/Postal code, City, Country and Actions.
   - Filter row is displayed with a **Search** control.
    - When the address list spans multiple pages, pagination is displayed with the page range, page count and **Items per page** control. It may be absent when all addresses fit on one page.
7. Open the **Add new customer** form from the Customers page without saving it.
8. Verify the customer form structure:
   - Page heading "Creating a new Customer" is displayed, with **Help**.
   - Section "Customer" is displayed with the Social title options Mr. and Mrs., the required First name, Last name, Email and Password fields, and the Birthday field.
   - Enabled options Yes and No are displayed, with Yes selected; Partner offers options Yes and No are displayed, with No selected.
   - The default group field is displayed.
   - **Cancel** link and **Save** button are displayed.
9. Open the **Add new address** form from the Addresses page without saving it.
10. Verify the address form structure:
    - Page heading "Addresses" is displayed, with **Help** and the "Addresses" section.
    - Required fields are displayed: Customer email, Address alias, First name, Last name, Address, Zip/Postal code, City and Country.
    - Optional fields are displayed: Identification number, VAT number and Address (2).
    - **Cancel** link and **Save** button are displayed.

**Expected result**

- The Sell > Customers submenu lists Customers and Addresses.
- The Customers and Addresses pages display their headings, lists and tables.
- The Customers page exposes the **Add new customer** action; the Addresses page exposes the **Add new address** action.
- The customer and address add forms display their sections, fields and actions without saving any record.
- Navigation between the pages and forms completes without an error.

**Viewport differences**

All pages in this scenario use the same layout family.

| Element | Desktop (1280px) | Tablet (768px) | Mobile (375px) |
|---|---|---|---|
| Page actions, list pages | Displayed in the header | Displayed in the header | Displayed in the floating **add** menu |
| **Help**, list pages and add forms | Displayed in the header | Displayed in the header | Inside the floating **add** menu |

**Notes**

- Structure check only: the scenario does not assert customer or address counts, row contents, KPI values or pagination ranges. Counts differ between environments.
- The Customers list may contain customers created by other tests. The scenario does not rely on the list contents.
- The add forms are opened only to check their structure. The scenario does not submit them, so no customer or address is created.
- State change: none. The scenario does not create, edit or delete customers or addresses and does not change customer filters that affect other tests.
- Cleanup: none required.
- Parallel execution: read-only; can run in parallel with other non-mutating scenarios.

---

### BO-STRUCT-CS-01 - `Sell > Customer Service` menu pages structure

**Purpose**

Verify that the `Sell > Customer Service` menu pages (Customer Service, Order Messages and Merchandise Returns) are reachable and expose their main page elements, controls and forms.

**Profiles restrictions**

None. Viewport-specific action placement is listed in the Viewport differences section.

**Preconditions**

- Back office is available.
- The user is logged in with the demo back-office account used by BO-STRUCT-DASH-01.

**Scenario**

1. Expand the **Customer Service** item in the Sell section of the sidebar. On narrow viewports, open the **menu** drawer first and expand **Customer Service** there.
2. Verify that the submenu lists **Customer Service**, **Order Messages** and **Merchandise Returns**.
3. Open the **Customer Service** submenu item.
4. Verify the Customer Service page structure:
   - Page heading **Customer Service** is displayed.
   - The status summary is displayed, including Pending, Total threads, Total number of employee messages, Unread threads and Closed threads.
   - The Statistics block is displayed.
    - The customer-thread table is displayed with columns ID, Customer, Email, Type, Language, Status, Employee, Messages, Private, Last message and Actions. Column headings are hidden on narrow mobile viewports.
    - When customer threads are present, the filter row displays the customer-thread filters and a **Search** control (requires at least two rows), and each thread row exposes a **View** action.
    - When there are no customer threads, the table displays its empty state instead of the filter row.
   - No add action is displayed.
5. Open the **Order Messages** submenu item.
6. Verify the Order Messages page structure:
   - Page heading **Order Messages** is displayed.
   - **Add new order message** action is displayed.
   - `Order messages (XXX)` list, its **Settings** control and its table are displayed.
   - **Bulk actions** control is displayed and disabled while no row is selected.
   - Table columns are displayed: ID, Name, Message and Actions.
   - The filter row and its **Search** control are displayed.
7. Open the **Add new order message** form without saving it.
8. Verify the Order Messages form structure:
   - Page heading **Add new** is displayed.
   - The **Order messages** section is displayed.
   - Required **Name** and **Message** fields are displayed.
   - **Cancel** link and **Save** button are displayed.
9. Open the **Merchandise Returns** submenu item.
10. Verify the Merchandise Returns page structure:
    - Page heading **Merchandise Returns** is displayed.
    - The returns table is displayed with columns ID, Order ID, Status and Date issued.
    - The empty state is displayed when there are no return records.
    - The **Merchandise return (RMA) options** section is displayed with Enable returns, Time limit of validity, Returns prefix and a **Save** action.
    - No add action is displayed.

**Expected result**

- The Sell > Customer Service submenu lists Customer Service, Order Messages and Merchandise Returns.
- Every visited page displays its heading and main content.
- Customer Service exposes the thread statistics and table, with filters and View actions when threads are present.
- Order Messages exposes its list structure and **Add new order message** action.
- The Order Messages add form displays its fields and actions without saving a message.
- Merchandise Returns exposes its return list and RMA options form.
- Navigation between the pages and the form completes without an error.

**Viewport differences**

| Element | Desktop (1280px) | Tablet (768px) | Mobile (375px) |
|---|---|---|---|
| Order Messages page actions | **Add new order message** and **Help** in the header | **Add new order message** and **Help** in the header | Floating **add** menu contains **Add new order message** and **Help** |
| Merchandise Returns table headers | Visible | Visible | Hidden; the table and empty state remain visible |
| Customer Service sidebar | Sidebar | Sidebar | Drawer opened with the **menu** control |

**Notes**

- Structure check only: the scenario does not assert thread, order-message or return counts, row contents or pagination.
- The Customer Service and Merchandise Returns pages are read-only in this scenario. The RMA options are inspected but not changed or saved.
- The Order Messages add form is opened only to check its structure and is not submitted, so no order message is created.
- State change: none.
- Cleanup: none required.
- Parallel execution: read-only; can run in parallel with other non-mutating scenarios.

---

### BO-STRUCT-STATS-01 - `Sell > Stats` pages structure

**Purpose**

Verify that the `Sell > Stats` page exposes the available statistics modules and that the main statistics dashboard and module pages are reachable.

**Profiles restrictions**

None. Viewport-specific action placement is listed in the Viewport differences section.

**Preconditions**

- Back office is available.
- The user is logged in with the demo back-office account used by BO-STRUCT-DASH-01.

**Scenario**

1. Open **Sell > Stats**. On narrow viewports, open the **menu** drawer first.
2. Verify the Stats page heading, **Help** action and the statistics navigation.
3. Verify that the statistics navigation lists these modules:
   - Available quantities
   - Best brands
   - Best categories
   - Best customers
   - Best suppliers
   - Best vouchers
   - Best-selling products
   - Carrier distribution
   - Catalog evaluation
   - Catalog statistics
   - Customer accounts
   - Newsletter
   - Pages not found
   - Product details
   - Registered customer information
   - Sales and orders
   - Shop search
   - Stats Dashboard
4. On **Stats Dashboard**, verify the dashboard title and the main controls:
   - Day, Month, Year, Day-1, Month-1 and Year-1 period shortcuts.
   - Time frame selector with Daily, Weekly and Monthly options.
   - The statistics panels and their zone filters.
5. Open each statistics module from the navigation.
6. Verify that every module opens its page, displays a page heading or module title, and exposes its primary statistics content or table without an application error.

**Expected result**

- Sell > Stats opens successfully.
- All listed statistics modules are available in the Stats navigation.
- Stats Dashboard displays its period controls, time-frame selector, filters and statistics content.
- Each statistics module opens its own statistics page with primary content.
- No application data is created or modified.

**Viewport differences**

| Element | Desktop (1280px) | Tablet (768px) | Mobile (375px) |
|---|---|---|---|
| Sell sidebar | Sidebar | Sidebar | Drawer opened with the **menu** control |

**Notes**

- Structure check only: the scenario does not assert statistics values, chart values, record counts or business calculations.
- The scenario only reads statistics pages and does not change filters or settings.
- State change: none.
- Cleanup: none required.
- Parallel execution: read-only.
