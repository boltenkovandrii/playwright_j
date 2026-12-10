### BO-ORD-01 - Orders list structure and filtering

**Purpose**

Verify that the Orders list displays the predefined demo orders, supports filtering, and allows navigation to an order.

**Preconditions**

- Back office is available and the user is logged in.
- The predefined demo data is present and unmodified: orders with IDs **1, 2, 3, 4 and 5**.
- This scenario uses only orders **1, 2 and 3**. Orders 4 and 5 are reserved for BO-ORD-02.

**Scenario**

1. Navigate to **Sell > Orders** using the back-office menu.
2. Verify that the Orders page and the `Orders (XXX)` list are displayed.
3. Inspect the rows for order IDs 1, 2 and 3 and record their displayed reference, customer, total and status.
4. In the ID filter, enter `1` and apply the filter using the row's **Search** control.
5. Verify that order 1 is displayed and orders 2 and 3 are not displayed.
6. Clear the ID filter and apply the search.
7. Use the status filter with the displayed status of order 2 and apply the search.
8. Verify that the result only contains orders matching that status, including order 2.
9. Clear the filters and apply the search again.
10. Use the view icon in the row for order 3.

**Expected result**

- The Orders page displays the `Orders (XXX)` list and the **Add new order** control.
- The order table exposes controls for ID, reference, new client, delivery, customer, total, payment, status and date filtering, together with a view action.
- The rows for orders 1, 2 and 3 show their reference, customer, total and status.
- Applying the ID filter for `1` narrows the list to order 1.
- Applying the status filter for order 2 returns orders with that status.
- Clearing the filters restores the unfiltered list.
- The view action for order 3 opens its order detail page.

**Notes**

- Test data: use the predefined demo orders with IDs 1-5; do not create or modify orders.
- Isolation: BO-ORD-01 reads only orders 1-3. BO-ORD-02 modifies only orders 4-5, so BO-ORD-02 cannot change the data asserted by this scenario.
- State management: reset the Orders grid filters before leaving the scenario. No application data is created or modified.
- Responsive execution: on mobile profiles, open the collapsed menu with the menu control, navigate to **Sell > Orders**, and use the horizontally scrollable/compact table controls. The view icon may require horizontal scrolling.
- The current demo dataset displays all five orders on one page; pagination is not asserted because a second page is not available with the required fixed data.

---

### BO-ORD-02 - Order detail, status update and order notes

**Purpose**

Verify that order details are displayed and that a back-office user can update an order status, add an order message, add an internal order note, and open the printable order.

**Preconditions**

- Back office is available and the user is logged in.
- The predefined demo data is present and unmodified: orders with IDs **1, 2, 3, 4 and 5**.
- This scenario uses only orders **4 and 5**. Orders 1-3 are reserved for BO-ORD-01.
- Run with exclusive access to orders 4 and 5, because the scenario changes their status and adds records.

**Scenario**

1. From **Sell > Orders**, open order 4 with its row view icon.
2. Record the original status shown in the status selector and inspect the order reference, date, customer, products, shipping/carrier, payment and totals sections.
3. Select an available status different from the original status and click **Update status**.
4. Verify the new status and the new entry in the status history.
5. Select the recorded original status and click **Update status**.
6. Verify that the order status is restored and that the restoration is recorded in the status history.
7. Return to the Orders list and open order 5 with its row view icon.
8. In the Messages section, enter a unique `QA_SCENARIO_` message, set the **Display to customer?** control to the required value, and click **Send message**.
9. In the order status/history section, use the **add** control for **Order note**, enter a unique `QA_SCENARIO_` internal note, and save it.
10. Verify that the **Print order** button is visible and enabled. 

**Expected result**

- The order detail page identifies the selected order and displays its customer, products, shipping/carrier, payment and totals information.
- The status selector contains the available order statuses.
- Selecting a different status and using **Update status** changes the displayed status and adds a status-history entry.
- Restoring the original status changes the displayed status back and adds the restoration entry.
- Sending the order message succeeds and the Messages count/list reflects the new message.
- Saving the order note succeeds and the note is displayed in the order's internal order-note area.
- **This scenario does not check whether the message marked with “Display to customer?” is displayed to the customer in the storefront or customer account.** That is outside the scope of BO-ORD-02.
- The **Print order** button is visible and enabled. The PDF preview is not opened by this scenario.

**Notes**

- Test data and isolation: BO-ORD-02 modifies only predefined orders 4 and 5. It must not use orders 1-3, which are the read-only data set for BO-ORD-01.
- State change: order 4's status is temporarily changed and restored; order 5 receives one message and one internal order note.
- Cleanup: verify that order 4 has its original status before finishing. Messages and notes remain on order 5 because removal is not verified; use a reset/reseeded demo instance or an exclusive test run if accumulation is unacceptable.
- Responsive execution: on mobile profiles, use the collapsed menu and compact **add** control, scroll to the status, Messages and Order note sections as needed, and verify the visible **Print order** button without activating it. If a control is hidden by the responsive layout, record it as an environment/UI defect rather than substituting a direct URL or API action.
- Updating order status also triggers an email to the customer. This operation ends with an error for the demo data. It is expected - checking the email is outside the scope of this scenario.