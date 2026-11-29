### BO-CAT-01 - Products list structure and filtering

**Purpose**

Verify that the Products list displays products and supports filtering and navigation to a product.

**Preconditions**

- Back office is available.
- The user is logged in.
- At least one product exists.
- A dedicated test product is available for toggling its active state (preferred) so shared catalog products are not affected.

**Scenario**

1. Navigate to Sell > Catalog > Products.
2. Inspect the Products list.
3. Use the filter row (by name, reference, category, price, quantity).
4. Toggle a product's active state and observe the change.
5. Restore the product's original active state.
6. Click the edit icon on a product row.

**Expected result**

- The "Products" page is displayed with the "Products (N)" list.
- The "New product" action is available.
- The table shows product image, name, reference, category, price, quantity and active state.
- Filtering narrows the list.
- Toggling the active state changes the product's visibility.
- The product's active state is restored to its original value after the check.
- Clicking edit opens the product edit form.

**Notes**

- State change: toggling a product's active state changes storefront visibility.
- Cleanup: restore the toggled product's active state to its original value.
- Parallel execution: toggling the same shared product concurrently can conflict; use a dedicated test product or run this scenario with exclusive access to the catalog.

---

### BO-CAT-02 - Product creation and editing

**Purpose**

Verify that a back office user can create a new product and edit an existing one.

**Preconditions**

- Back office is available.
- The user is logged in.
- A dedicated test product is available for editing (preferred) so shared catalog products are not affected.

**Scenario**

1. Click "New product".
2. Fill in a unique product name using the `QA_SCENARIO_` prefix, a price and a quantity.
3. Save the product.
4. Observe the resulting page.
5. Delete the created test product (or mark it inactive) to clean up.
6. Open an existing test product for editing.
7. Record the original value of the field to be changed (for example the price).
8. Change the field and save.
9. Observe the confirmation.
10. Restore the changed field to its original value and save.

**Expected result**

- The product creation form opens with tabs for details, pricing, stock, etc.
- Saving a valid product creates it and returns to the product list or edit page.
- The created test product can be removed after verification.
- Editing an existing product and saving updates the displayed values.
- The edited product's changed field is restored to its original value.
- Required-field validation prevents saving incomplete product data.

**Notes**

- State change: creates a product and modifies an existing product.
- Test data: use a unique name with the `QA_SCENARIO_` prefix and a randomized value.
- Cleanup: delete the created test product; restore the edited product's changed field to its original value.
- Parallel execution: editing or deleting shared products concurrently can conflict; use dedicated test products or run with exclusive access to the catalog.