### BO-CUST-01 - Customers list structure and filtering

**Purpose**

Verify that the Customers list displays customers and supports filtering and navigation to a customer.

**Preconditions**

- Back office is available.
- The user is logged in.
- At least one customer exists.

**Scenario**

1. Navigate to Sell > Customers.
2. Inspect the Customers list and the summary widgets.
3. Use the filter row (by ID, social title, first/last name, email, group, status, newsletter, opt-in, date).
4. Click the edit icon on a customer row.

**Expected result**

- The "Manage your Customers" page is displayed.
- Summary widgets (customers, average age, orders per customer) are visible.
- The table shows customer rows with name, email, group, last visit and status.
- Filtering narrows the list.
- Clicking edit opens the customer edit form.

---

### BO-CUST-02 - Customer creation and editing

**Purpose**

Verify that a back office user can create a new customer and edit an existing one.

**Preconditions**

- Back office is available.
- The user is logged in.

**Scenario**

1. Click "Add new customer".
2. Fill in the required fields (social title, first name, last name, email, password).
3. Save the customer.
4. Observe the confirmation.
5. Open an existing customer for editing.
6. Change a field (for example the last name) and save.
7. Observe the confirmation.

**Expected result**

- The customer creation form opens.
- Saving valid data creates the customer and shows a success message.
- Required-field and format validation prevent saving invalid data.
- Editing an existing customer and saving updates the stored values.