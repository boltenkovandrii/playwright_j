### BO-CFG-01 - Shop parameters preferences

**Purpose**

Verify that shop preference parameters can be viewed and updated.

**Preconditions**

- Back office is available.
- The user is logged in.

**Scenario**

1. Navigate to Configure > Shop Parameters > Preferences.
2. Inspect the available preference sections (general, products, customer, etc.).
3. Change a preference value and save.
4. Observe the confirmation.

**Expected result**

- The "Preferences" page displays the shop preference parameters.
- Parameters can be changed and saved.
- A success confirmation is shown after saving.
- Invalid values are rejected with validation feedback.

---

### BO-ADV-01 - Advanced parameters and system information

**Purpose**

Verify that advanced parameters and system information are accessible.

**Preconditions**

- Back office is available.
- The user is logged in.

**Scenario**

1. Navigate to Configure > Advanced Parameters.
2. Open "Information" and inspect the system details (PrestaShop version, PHP version, server info).
3. Open "Performance" and inspect the caching/performance settings.
4. Open "E-mail" and inspect the mail configuration.

**Expected result**

- The Advanced Parameters section lists its sub-pages (Information, Performance, E-mail, Import, etc.).
- System information displays the application and server versions.
- Performance settings can be viewed and updated.
- E-mail configuration can be viewed and saved.