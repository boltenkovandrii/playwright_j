### BO-CAT-01 - Products list structure and filtering

**Purpose**

Verify that the Products list displays products and supports filtering and navigation to a product.

**Preconditions**

- Back office is available.
- The user is logged in.
- At least one product exists.

**Scenario**

1. Navigate to Sell > Catalog > Products.
2. Inspect the Products list.
3. Use the filter row (by name, reference, category, price, quantity).
4. Toggle a product's active state.
5. Click the edit icon on a product row.

**Expected result**

- The "Products" page is displayed with the "Products (N)" list.
- The "New product" action is available.
- The table shows product image, name, reference, category, price, quantity and active state.
- Filtering narrows the list.
- Toggling the active state changes the product's visibility.
- Clicking edit opens the product edit form.

---

### BO-CAT-02 - Product creation and editing

**Purpose**

Verify that a back office user can create a new product and edit an existing one.

**Preconditions**

- Back office is available.
- The user is logged in.

**Scenario**

1. Click "New product".
2. Fill in the product name, price and quantity.
3. Save the product.
4. Observe the resulting page.
5. Open an existing product for editing.
6. Change a field (for example the price) and save.
7. Observe the confirmation.

**Expected result**

- The product creation form opens with tabs for details, pricing, stock, etc.
- Saving a valid product creates it and returns to the product list or edit page.
- Editing an existing product and saving updates the displayed values.
- Required-field validation prevents saving incomplete product data.