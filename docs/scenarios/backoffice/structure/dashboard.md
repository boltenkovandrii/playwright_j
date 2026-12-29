### BO-STRUCT-DASH-01 - Back office dashboard overview

**Purpose**

Verify that the Dashboard loads for an authenticated user and exposes the main navigation and key widgets.

**Preconditions**

- Back office is available.
- The user is logged in as `demo@prestashop.com` / `prestashop_demo`.

**Scenario**

1. Log in to the back office.
2. Inspect the Dashboard page.
3. Use the left sidebar to expand or open the "Sell", "Improve", "Configure" and "Community" sections.
4. Use the header "View my store" link (the storefront eye control on mobile).

**Expected result**

- The Dashboard page is displayed with the "Dashboard" heading.
- The sidebar navigation contains Dashboard, Sell (Orders, Catalog, Customers, Customer Service, Stats), Improve (Modules, Design, Shipping, Payment, International), Configure (Shop Parameters, Advanced Parameters) and Community (Wall of Fame).
- Dashboard widgets (for example Activity overview or Dashboard widget) are visible.
- On desktop, the header shows the shop version, Quick Access menu, global search, notifications, and the profile menu. On mobile, the compact header shows the hamburger control and the sidebar provides the profile/sign-out access.
- "View my store" opens the storefront in a new context.
- On desktop, the sidebar can be collapsed/expanded using its chevron control; on mobile, the hamburger opens/closes the sidebar drawer.

**Notes**

- No application data is created or modified.
- Parallel-safe: the scenario is read-only navigation.
- Broad section captions (Sell, Improve, Configure, Community) are labels rather than controls. In the mobile drawer, expandable navigation entries expose nested links; these entries and the drawer's Sign out access are checked.
- On mobile, desktop-only header controls are omitted because the responsive header replaces them with the hamburger/logo layout. The storefront eye control is still checked.
