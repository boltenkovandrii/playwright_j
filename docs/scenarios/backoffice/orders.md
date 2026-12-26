### BO-ORD-01 - Orders list structure and filtering

**Purpose**

Verify that the Orders list displays the predefined demo orders, supports filtering, and allows navigation to an order.

**Preconditions**

- Back office is available and the user is logged in.
- The predefined demo data is present and unmodified: orders with IDs **1, 2, 3, 4 and 5**.
- This scenario uses only orders **1, 2 and 3**. 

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
- Isolation: BO-ORD-01 reads only orders 1-3. 
- State management: reset the Orders grid filters before leaving the scenario. No application data is created or modified.
- The current demo dataset displays all five orders on one page; pagination is not asserted because a second page is not available with the required fixed data.

---

### BO-ORD-02 - Order detail structure and status update

**Purpose**

Verify that the order detail page structure is displayed and that a back-office user can update an order status and restore it.

**Preconditions**

- Back office is available and the user is logged in.
- The predefined demo data is present and unmodified: orders with IDs **1, 2, 3, 4 and 5**.
- This scenario uses only order **4**. 
- Run with exclusive access to order 4, because the scenario changes its status and adds status-history entries.

**Scenario**

1. From **Sell > Orders**, open order 4 with its row view icon.
2. Verify the order detail page structure: order reference, date, customer, products, shipping/carrier, payment and totals sections, the status selector, Messages section, Order note add control, and the **Print order** button.
3. Record the original status shown in the status selector.
4. Select an available status different from the original status and click **Update status**.
5. Verify the new status and the new entry in the status history.
6. Select the recorded original status and click **Update status**.
7. Verify that the order status is restored and that the restoration is recorded in the status history.

**Expected result**

- The order detail page identifies the selected order and displays its customer, products, shipping/carrier, payment and totals information.
- The order detail page structure includes the status selector, Messages section, Order note add control, and a visible and enabled **Print order** button.
- The status selector contains the available order statuses.
- Selecting a different status and using **Update status** changes the displayed status and adds a status-history entry.
- Restoring the original status changes the displayed status back and adds a restoration entry to the status history.
- The **Print order** PDF preview is not opened by this scenario.

**Notes**

- Test data and isolation: BO-ORD-02 modifies only predefined order 4. 
- State change: order 4's status is temporarily changed and restored; status-history entries are added and remain.
- Cleanup: verify that order 4 has its original status before finishing. Status-history entries cannot be removed; use a reset/reseeded demo instance or an exclusive test run if accumulation is unacceptable.
- Print order availability is verified as part of the order detail page structure check; the PDF preview is not opened.
- Messages and internal order notes are not sent or added by this scenario; they are covered by BO-ORD-03 and BO-ORD-04.
- Updating order status also triggers an email to the customer. This operation ends with an error for the demo data. It is expected - checking the email is outside the scope of this scenario.

---

### BO-ORD-03 - Send an order message to the customer

**Purpose**

Verify that a back-office user can send a customer-facing order message and that the message is recorded in the order.

**Preconditions**

- Back office is available and the user is logged in.
- The predefined demo data is present and unmodified: orders with IDs **1, 2, 3, 4 and 5**.
- This scenario uses only order **5**. 
- Do not run this scenario concurrently with BO-ORD-04, or run with exclusive access to order 5.

**Scenario**

1. From **Sell > Orders**, open order 5 with its row view icon.
2. In the Messages section, enter a unique `QA_SCENARIO_` message, set the **Display to customer?** control to the required value, and click **Send message**.
3. Verify that sending succeeds and the Messages count/list reflects the new message.

**Expected result**

- The order detail page identifies the selected order and displays the Messages section.
- Sending the order message succeeds and the Messages count/list reflects the new message.
- **This scenario does not check whether the message marked with “Display to customer?” is displayed to the customer in the storefront or customer account.** That is outside the scope of BO-ORD-03.

**Notes**

- State change: order 5 receives one customer order message; the message remains.
- Test data: use a unique `QA_SCENARIO_` message with a randomized value.
- Cleanup: messages remain on order 5 because removal is not verified; use a reset/reseeded demo instance or an exclusive test run if accumulation is unacceptable.
- Parallel execution: BO-ORD-03 and BO-ORD-04 both add records to order 5; do not run them concurrently, or isolate them to order 5.

---

### BO-ORD-04 - Add an internal order note

**Purpose**

Verify that a back-office user can add an internal order note and that the note is displayed in the order's internal order-note area.

**Preconditions**

- Back office is available and the user is logged in.
- The predefined demo data is present and unmodified: orders with IDs **1, 2, 3, 4 and 5**.
- This scenario uses only order **5**. 
- Do not run this scenario concurrently with BO-ORD-03, or run with exclusive access to order 5.

**Scenario**

1. From **Sell > Orders**, open order 5 with its row view icon.
2. In the order status/history section, use the **add** control for **Order note**, enter a unique `QA_SCENARIO_` internal note, and save it.
3. Verify that the note is displayed in the order's internal order-note area.

**Expected result**

- The order detail page identifies the selected order and exposes the **add** control for **Order note** in the order status/history section.
- Saving the order note succeeds and the note is displayed in the order's internal order-note area.

**Notes**

- State change: order 5 receives one internal order note; the note remains.
- Test data: use a unique `QA_SCENARIO_` internal note with a randomized value.
- Cleanup: notes remain on order 5 because removal is not verified; use a reset/reseeded demo instance or an exclusive test run if accumulation is unacceptable.
- Parallel execution: BO-ORD-04 and BO-ORD-03 both add records to order 5; do not run them concurrently, or isolate them to order 5.
