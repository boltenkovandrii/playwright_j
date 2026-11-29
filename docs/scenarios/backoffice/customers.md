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

**Notes**

- No application data is created or modified.
- Parallel-safe: the scenario is read-only filtering.

---

### BO-CUST-02 - Customer creation and editing

**Purpose**

Verify that a back office user can create a new customer and edit an existing one.

**Preconditions**

- Back office is available.
- The user is logged in.
- A dedicated test customer is available for editing (preferred) so shared customers are not affected.

**Scenario**

1. Click "Add new customer".
2. Fill in the required fields (social title, first name, last name, a unique email using the `QA_SCENARIO_` prefix, password).
3. Save the customer.
4. Observe the confirmation.
5. Delete the created test customer to clean up.
6. Open an existing test customer for editing.
7. Record the original value of the field to be changed (for example the last name).
8. Change the field and save.
9. Observe the confirmation.
10. Restore the changed field to its original value and save.

**Expected result**

- The customer creation form opens.
- Saving valid data creates the customer and shows a success message.
- The created test customer can be removed after verification.
- Required-field and format validation prevent saving invalid data.
- Editing an existing customer and saving updates the stored values.
- The edited customer's changed field is restored to its original value.

**Notes**

- State change: creates a customer and modifies an existing customer.
- Test data: use a unique email with the `QA_SCENARIO_` prefix and a randomized value.
- Cleanup: delete the created test customer; restore the edited customer's changed field to its original value.
- Parallel execution: creating/editing/deleting shared customers concurrently can conflict; use dedicated test customers or run with exclusive access.