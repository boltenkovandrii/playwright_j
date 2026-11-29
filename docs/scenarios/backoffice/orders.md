### BO-ORD-01 - Orders list structure and filtering

**Purpose**

Verify that the Orders list displays existing orders and supports filtering and navigation to an order.

**Preconditions**

- Back office is available.
- The user is logged in.
- At least one order exists.

**Scenario**

1. Navigate to Sell > Orders.
2. Inspect the Orders list.
3. Use the filter row (by ID, customer, status, date, etc.).
4. Click the view icon on an order row.

**Expected result**

- The "Orders" page is displayed with the "Orders (N)" list.
- The "Add new order" action is available.
- The table shows order rows with date, reference, customer, total and status.
- Filtering by the available columns narrows the list.
- Clicking the view icon opens the order detail page.
- Pagination is available when more than one page of orders exists.

---

### BO-ORD-02 - Order detail and status update

**Purpose**

Verify that an order detail page shows order data and allows updating the order status and adding messages/notes.

**Preconditions**

- Back office is available.
- The user is logged in.
- At least one order exists.

**Scenario**

1. Open an order detail page.
2. Inspect the displayed sections (customer, products, shipping, payment, totals).
3. Change the order status using the status selector and click "Update status".
4. Add an order message / predefined message.
5. Add an order note.
6. Use the "Print order" action.

**Expected result**

- The order detail page shows the order reference, date, customer, products, shipping and payment information and totals.
- The status selector lists the available order statuses.
- Updating the status changes the displayed status and records a new entry in the status history.
- A message can be sent to the customer (with the "Display to customer?" option).
- An internal order note can be added.
- "Print order" opens the printable version of the order.