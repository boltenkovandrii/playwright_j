### BO-CUST-01 - Customers list structure and filtering

**Purpose**

Verify that the Customers list displays customers and supports filtering and navigation to a customer.

**Preconditions**

- Back office is available.
- The user is logged in.
- At least one customer exists (the default demo customers are sufficient).

**Scenario**

1. Navigate to Sell > Customers.
2. Inspect the Customers list and the summary widgets.
3. Apply each filter independently using the selected customer's value where that value is selectable, then use a value that does not match that customer and verify that the customer is excluded. For blank fields without a selectable filter option, verify exclusion using an available filter value.
4. Click the edit icon on a customer row.

**Expected result**

- The "Manage your Customers" page is displayed.
- Summary widgets (customers, average age, orders per customer) are visible.
- The table shows customer rows with name, email, group, last visit and status.
- Each filter returns the selected customer for a matching selectable value and excludes that customer for a non-matching value; the filters are exercised independently rather than after narrowing the list by ID. Blank fields without selectable options are checked with a non-matching available value.
- Clicking edit opens the customer edit form.

**Notes**

- No application data is created or modified.
- The test uses the default demo customers with IDs 1 and 2; these records are assumed to be present and unmodified in the test environment.
- Saved grid filters are reset before and after filtering so repeated runs start from the full list.
- Parallel execution: the test runs isolated because the back office grid keeps filter state per employee.

---

### BO-CUST-02 - Customer creation and editing

**Purpose**

Verify that a back office user can create a new customer, validate the creation form, edit the created customer, and remove it again.

**Preconditions**

- Back office is available.
- The user is logged in.
- The test creates its own dedicated `QA_SCENARIO_` customer; shared default customers are not modified.

**Scenario**

1. Navigate to Sell > Customers.
2. Click "Add new customer".
3. Submit the empty form and observe that validation prevents saving.
4. Fill in the required fields with an invalid email and observe that validation prevents saving.
5. Fill in the social title, first name, last name, a unique email using the `QA_SCENARIO_` prefix, and password, then save.
6. Observe the confirmation and locate the created customer.
7. Open the created customer for editing.
8. Record the original value of the last name, change it, and save.
9. Observe the confirmation and verify the stored value.
10. Restore the last name to its original value and save.
11. Delete the created customer and observe the confirmation.

**Expected result**

- The customer creation form opens.
- Empty required fields and an invalid email prevent saving invalid data.
- Saving valid data creates the customer and shows a success message.
- Editing the created customer and saving updates the stored values.
- The edited customer's changed field is restored to its original value.
- The created customer is deleted, shows a success message, and is absent from the full list after filters are reset.

**Notes**

- State change: creates, edits, and deletes one dedicated customer.
- Test data: use a unique email with the `QA_SCENARIO_` prefix and a randomized value; the first and last names contain letters only.
- Cleanup: the created customer is deleted even when the test fails; shared customers are not modified.
- Parallel execution: the test runs isolated because it mutates the customer data used by other tests.
