### BO-MOD-01 - Module manager

**Purpose**

Verify that the Module Manager lists modules and supports enabling/disabling and configuration.

**Preconditions**

- Back office is available.
- The user is logged in.
- A non-critical module is available for enabling/disabling (preferred) so essential modules are not affected.

**Scenario**

1. Navigate to Improve > Modules.
2. Inspect the Module Manager page and the module list.
3. Search for a module by name.
4. Record the current enabled/disabled state of a non-critical module.
5. Enable/disable the module and observe the change.
6. Restore the module to its original enabled/disabled state.
7. Open a module's configuration page.

**Expected result**

- The "Module manager" page is displayed.
- Modules are listed with their name, category and status.
- Search filters the module list.
- A module can be enabled or disabled.
- The module's enabled/disabled state is restored to its original value.
- A configurable module opens its configuration form (different modules have different configuration pages).

**Notes**

- State change: enables/disables a module (global).
- Cleanup: restore the module to its original enabled/disabled state.
- Disabling the module triggers a confirmation modal, so we need to handle it.
- Enabling and immediately disabling the module without re-opening the screen does not trigger opening the modal window for disable action.
- Problem: the AUT leaves the module confirmation modal mounted after the action. Workaround: refresh the Module Manager after each module state change to clear a confirmation modal that remains mounted by the AUT.
- Parallel execution: module state is global and affects storefront/back office features; run with exclusive access or restore carefully.

---

### BO-DES-01 - Theme and logo management

**Purpose**

Verify that theme and logo settings can be viewed and updated.

**Preconditions**

- Back office is available.
- The user is logged in.
- The original shop logo file is available for restoration.

**Scenario**

1. Navigate to Improve > Design > Theme & Logo.
2. Inspect the current theme and available themes.
3. Record the current shop logo.
4. Update the shop logo and save; observe the confirmation.
5. Restore the original shop logo and save; observe the confirmation.
6. Inspect the page layout configuration.

**Expected result**

- The "Theme & Logo" page displays the active theme and available themes.
- The logo can be updated and saved.
- The original logo is restored after the check.
- Page layout configuration is accessible.
- Changes are reflected on the storefront.

**Notes**

- State change: updates the shop logo (global, visible on storefront). 
- Logo restoration is basically treated as an update, and 'restored' logo is treated as new file. So restoration is also a state change and corresponding step just checks that logo is changed again.
- The AUT names an uploaded logo file after the current Unix timestamp in seconds (for example `logo-1797429192.jpg`). Saving another logo within the same second reuses the same file name and leaves the logo resource missing, so the test pauses for one second before saving a logo.
- Cleanup: restore the original shop logo.
- Parallel execution: theme/logo settings are global shared state; run with exclusive access.
- Logo verification is performed by checking the logo image `src` after each upload - both for the backoffice and for the storefront.
