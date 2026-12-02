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
- Test only checks product list controls. Actual effect of toggling a product's active state should be checked in separate tests that verify storefront visibility.
- Test only checks product list controls. Actual effect of toggling a product's active state should be checked in separate tests that verify storefront visibility.

---

### BO-CAT-02 - Product creation and editing

**Purpose**

Verify that a back office user can create a new product and edit an existing one.

**Profiles restrictions**
- Mobile profiles (iPhone 13, iPhone 13 landscape) are disabled for this scenario due to the product creation form being inaccessible in mobile viewports.

**Preconditions**

- Back office is available.
- The user is logged in.

**Scenario**

1. Click "New product".
2. Fill in a unique product name using the `QA_SCENARIO_` prefix, a price and a quantity.
3. Save the product.
4. Observe the resulting page.
5. Open the created product for editing.
6. Record the original value of the field to be changed (for example the price).
7. Change the field and save.
8. Observe the confirmation.
9. Restore the changed field to its original value and save.
10. Delete the created test product to clean up.
11. Verify that the deleted product no longer appears in the product list.

**Expected result**

- The product creation form opens with tabs for details, pricing, stock, etc.
- Saving a valid product creates it and returns to the product list or edit page.
- The created test product can be removed after verification.
- Editing an existing product and saving updates the displayed values.
- The edited product's changed field is restored to its original value.
- Required-field validation prevents saving incomplete product data.
- The deleted product is no longer present in the product list after deletion.

**Notes**

- State change: creates a product and modifies only that created product.
- Test data: use a unique name with the `QA_SCENARIO_` prefix and a randomized value.
- Cleanup: delete the created test product.
- Parallel execution: creating and deleting products concurrently can conflict; use unique names and run with exclusive access to the catalog when needed.