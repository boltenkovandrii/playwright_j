### BO-SHIP-01 - Shipping carriers management

**Purpose**

Verify that carriers can be listed, created and edited in the back office.

**Preconditions**

- Back office is available.
- The user is logged in.

**Scenario**

1. Navigate to Improve > Shipping.
2. Inspect the Carriers list.
3. Click "Add new carrier".
4. Fill in the carrier name, transit time, speed grade and status.
5. Save the carrier.
6. Open an existing carrier for editing and save changes.

**Expected result**

- The "Carriers" page lists existing carriers.
- A new carrier can be created with the required fields.
- Required-field validation prevents saving incomplete carrier data.
- An existing carrier can be edited and saved.

---

### BO-PAY-01 - Payment methods management

**Purpose**

Verify that payment methods can be listed and their restrictions configured.

**Preconditions**

- Back office is available.
- The user is logged in.

**Scenario**

1. Navigate to Improve > Payment.
2. Inspect the Payment Methods page.
3. Enable/disable a payment module.
4. Open a payment method's restrictions (currencies, countries, groups) and save.

**Expected result**

- The "Payment Methods" page lists the installed payment modules.
- A payment module can be enabled or disabled.
- Restrictions can be configured and saved.
- The changes are reflected in the storefront checkout.