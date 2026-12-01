### BO-AUTH-01 - Back office login page structure

**Purpose**

Verify that the back office login page opens correctly and all key UI elements are present.

**Preconditions**

- Back office is available at `http://localhost:8090/admin-dev`.
- The user is not logged in to the back office.

**Scenario**

1. Open the back office URL.
2. Inspect the login page.

**Expected result**

- The login page is displayed.
- The PrestaShop logo/heading is visible.
- The email address input field is present.
- The password input field is present.
- The "Log in" submit button is visible.
- The "Stay logged in" checkbox is present.
- The "I forgot my password" link is present.
- The "Back to PrestaShop" link to the storefront is present.

**Notes**

- No application data is created or modified.
- Parallel-safe: the scenario is read-only and uses no shared mutable state.

---

### BO-AUTH-02 - Back office login validation

**Purpose**

Verify that the back office login form rejects invalid credentials and accepts valid demo credentials.

**Preconditions**

- Back office is available.
- The user is not logged in.
- A valid back office account exists: `demo@prestashop.com` / `prestashop_demo`.

**Scenario**

1. Open the back office login page.
2. Submit the form with an empty email and empty password.
3. Observe validation feedback.
4. Enter a non-existent email address and any password, then submit.
5. Observe the error message.
6. Enter the correct email (`demo@prestashop.com`) with an incorrect password, then submit.
7. Observe the error message.
8. Enter the valid credentials (`demo@prestashop.com` / `prestashop_demo`) and submit.
9. Observe the resulting page.

**Expected result**

- Submitting empty fields does not log in; validation feedback is shown.
- A non-existent email is rejected with an authentication error.
- The correct email with a wrong password is rejected with an authentication error.
- Valid credentials log in successfully and redirect to the Dashboard.

**Notes**

- The exact wording of validation and error messages may vary by locale and version.
- No application data is created or modified; only authentication/session state is exercised.
- Parallel-safe: each run uses its own browser context; the demo account must remain available and unlocked.

---

### BO-AUTH-03 - Back office logout

**Purpose**

Verify that an authenticated back office user can sign out and is returned to the login page.

**Preconditions**

- Back office is available.
- The user is logged in with `demo@prestashop.com` / `prestashop_demo`.

**Scenario**

1. Log in to the back office.
2. Confirm the Dashboard is displayed.
3. Open the profile menu (account icon in the header).
4. Click "Sign out".
5. Observe the resulting page.

**Expected result**

- After clicking "Sign out", the user is logged out.
- The login page is displayed again.
- Navigating directly to a protected back office URL redirects to the login page.

**Notes**

- No application data is created or modified.
- Parallel-safe: session state is isolated per browser context.