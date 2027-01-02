package com.prestashop.test.components;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.TimeoutError;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.microsoft.playwright.options.WaitForSelectorState.HIDDEN;
import static com.microsoft.playwright.options.WaitForSelectorState.VISIBLE;
import static com.prestashop.test.pages.BasePage.TABLET;
import static com.prestashop.test.pages.BasePage.TIMEOUT;

public class BackofficeMenu {

    private static final String DASHBOARD_ITEM = "tab-AdminDashboard";
    private static final String SELL_MENU = "tab-SELL";
    private static final String ORDERS_MENU = "subtab-AdminParentOrders";
    private static final String ORDERS_ITEM = "subtab-AdminOrders";
    private static final String INVOICES_ITEM = "subtab-AdminInvoices";
    private static final String CREDIT_SLIPS_ITEM = "subtab-AdminSlip";
    private static final String DELIVERY_SLIPS_ITEM = "subtab-AdminDeliverySlip";
    private static final String SHOPPING_CARTS_ITEM = "subtab-AdminCarts";
    private static final String CATALOG_MENU = "subtab-AdminCatalog";
    private static final String PRODUCTS_ITEM = "subtab-AdminProducts";
    private static final String CATEGORIES_ITEM = "subtab-AdminCategories";
    private static final String MONITORING_ITEM = "subtab-AdminTracking";
    private static final String ATTRIBUTES_FEATURES_ITEM = "subtab-AdminParentAttributesGroups";
    private static final String BRANDS_SUPPLIERS_ITEM = "subtab-AdminParentManufacturers";
    private static final String FILES_ITEM = "subtab-AdminAttachments";
    private static final String DISCOUNTS_ITEM = "subtab-AdminParentCartRules";
    private static final String STOCK_ITEM = "subtab-AdminStockManagement";
    private static final String CUSTOMERS_MENU = "subtab-AdminParentCustomer";
    private static final String CUSTOMERS_ITEM = "subtab-AdminCustomers";
    private static final String ADDRESSES_ITEM = "subtab-AdminAddresses";
    private static final String CUSTOMER_SERVICE_MENU = "subtab-AdminParentCustomerThreads";
    private static final String CUSTOMER_SERVICE_ITEM = "subtab-AdminCustomerThreads";
    private static final String ORDER_MESSAGES_ITEM = "subtab-AdminOrderMessage";
    private static final String MERCHANDISE_RETURNS_ITEM = "subtab-AdminReturn";
    private static final String STATS_ITEM = "subtab-AdminStats";
    private static final String IMPROVE_MENU = "tab-IMPROVE";
    private static final String MODULES_MENU = "subtab-AdminParentModulesSf";
    private static final String MODULE_MANAGER_ITEM = "subtab-AdminModulesSf";
    private static final String DESIGN_MENU = "subtab-AdminParentThemes";
    private static final String THEME_LOGO_ITEM = "subtab-AdminThemesParent";
    private static final String EMAIL_THEME_ITEM = "subtab-AdminParentMailTheme";
    private static final String PAGES_ITEM = "subtab-AdminCmsContent";
    private static final String POSITIONS_ITEM = "subtab-AdminModulesPositions";
    private static final String IMAGE_SETTINGS_ITEM = "subtab-AdminImages";
    private static final String LINK_LIST_ITEM = "subtab-AdminLinkWidget";
    private static final String SHIPPING_MENU = "subtab-AdminParentShipping";
    private static final String CARRIERS_ITEM = "subtab-AdminCarriers";
    private static final String SHIPPING_PREFERENCES_ITEM = "subtab-AdminShipping";
    private static final String PAYMENT_MENU = "subtab-AdminParentPayment";
    private static final String PAYMENT_METHODS_ITEM = "subtab-AdminPayment";
    private static final String PAYMENT_PREFERENCES_ITEM = "subtab-AdminPaymentPreferences";
    private static final String INTERNATIONAL_MENU = "subtab-AdminInternational";
    private static final String LOCALIZATION_ITEM = "subtab-AdminParentLocalization";
    private static final String LOCATIONS_ITEM = "subtab-AdminParentCountries";
    private static final String TAXES_ITEM = "subtab-AdminParentTaxes";
    private static final String TRANSLATIONS_ITEM = "subtab-AdminTranslations";
    private static final String CONFIGURE_MENU = "tab-CONFIGURE";
    private static final String SHOP_PARAMETERS_MENU = "subtab-ShopParameters";
    private static final String GENERAL_ITEM = "subtab-AdminParentPreferences";
    private static final String ORDER_SETTINGS_ITEM = "subtab-AdminParentOrderPreferences";
    private static final String PRODUCT_SETTINGS_ITEM = "subtab-AdminPPreferences";
    private static final String CUSTOMER_SETTINGS_ITEM = "subtab-AdminParentCustomerPreferences";
    private static final String CONTACT_ITEM = "subtab-AdminParentStores";
    private static final String TRAFFIC_SEO_ITEM = "subtab-AdminParentMeta";
    private static final String SEARCH_ITEM = "subtab-AdminParentSearchConf";
    private static final String ADVANCED_PARAMETERS_MENU = "subtab-AdminAdvancedParameters";
    private static final String ADVANCED_INFORMATION_ITEM = "subtab-AdminInformation";
    private static final String ADVANCED_PERFORMANCE_ITEM = "subtab-AdminPerformance";
    private static final String ADMINISTRATION_ITEM = "subtab-AdminAdminPreferences";
    private static final String ADVANCED_EMAIL_ITEM = "subtab-AdminEmails";
    private static final String ADVANCED_IMPORT_ITEM = "subtab-AdminImport";
    private static final String TEAM_ITEM = "subtab-AdminParentEmployees";
    private static final String DATABASE_ITEM = "subtab-AdminParentRequestSql";
    private static final String LOGS_ITEM = "subtab-AdminLogs";
    private static final String WEBSERVICE_ITEM = "subtab-AdminWebservice";
    private static final String EXPERIMENTAL_FEATURES_ITEM = "subtab-AdminFeatureFlag";
    private static final String SECURITY_ITEM = "subtab-AdminParentSecurity";
    private static final String COMMUNITY_MENU = "tab-AdminPsdistributionapiclientCommunity";
    private static final String WALL_OF_FAME_ITEM = "subtab-AdminPsdistributionapiclient";

    private final Page page;
    private final String locale;
    private final Locator mobileMenuButton;
    private final Locator desktopMenuButton;
    private final Locator mobileSignOutLink;

    public BackofficeMenu(Page page, String locale) {
        this.page = page;
        this.locale = locale == null ? "en" : locale;
        this.mobileMenuButton = page.locator(".js-mobile-menu");
        this.desktopMenuButton = page.locator("nav.nav-bar .menu-collapse");
        this.mobileSignOutLink = page.locator("nav.nav-bar.mobile-nav.expanded")
                .getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "signOut")));
    }

    public void checkStructure() {
        setSidebarMenuExpanded(true);
        if (isMobileViewport()) {
            assertThat(mobileSignOutLink).isVisible();
        }
        assertSidebarLink(DASHBOARD_ITEM, "dashboard");
        assertSidebarGroup(SELL_MENU, "sell");
        assertExpandableMenu(ORDERS_MENU, "orders",
                new MenuEntry(ORDERS_ITEM, "orders"),
                new MenuEntry(INVOICES_ITEM, "invoices"),
                new MenuEntry(CREDIT_SLIPS_ITEM, "creditSlips"),
                new MenuEntry(DELIVERY_SLIPS_ITEM, "deliverySlips"),
                new MenuEntry(SHOPPING_CARTS_ITEM, "shoppingCarts"));
        assertExpandableMenu(CATALOG_MENU, "catalog",
                new MenuEntry(PRODUCTS_ITEM, "products"),
                new MenuEntry(CATEGORIES_ITEM, "categories"),
                new MenuEntry(MONITORING_ITEM, "monitoring"),
                new MenuEntry(ATTRIBUTES_FEATURES_ITEM, "attributesFeatures"),
                new MenuEntry(BRANDS_SUPPLIERS_ITEM, "brandsSuppliers"),
                new MenuEntry(FILES_ITEM, "files"),
                new MenuEntry(DISCOUNTS_ITEM, "discounts"),
                new MenuEntry(STOCK_ITEM, "stock"));
        assertExpandableMenu(CUSTOMERS_MENU, "customers",
                new MenuEntry(CUSTOMERS_ITEM, "customers"),
                new MenuEntry(ADDRESSES_ITEM, "addresses"));
        assertExpandableMenu(CUSTOMER_SERVICE_MENU, "customerService",
                new MenuEntry(CUSTOMER_SERVICE_ITEM, "customerService"),
                new MenuEntry(ORDER_MESSAGES_ITEM, "orderMessages"),
                new MenuEntry(MERCHANDISE_RETURNS_ITEM, "merchandiseReturns"));
        assertSidebarLink(STATS_ITEM, "stats");
        assertSidebarGroup(IMPROVE_MENU, "improve");
        assertExpandableMenu(MODULES_MENU, "modules", new MenuEntry(MODULE_MANAGER_ITEM, "moduleManager"));
        assertExpandableMenu(DESIGN_MENU, "design",
                new MenuEntry(THEME_LOGO_ITEM, "themeLogo"),
                new MenuEntry(EMAIL_THEME_ITEM, "emailTheme"),
                new MenuEntry(PAGES_ITEM, "pages"),
                new MenuEntry(POSITIONS_ITEM, "positions"),
                new MenuEntry(IMAGE_SETTINGS_ITEM, "imageSettings"),
                new MenuEntry(LINK_LIST_ITEM, "linkList"));
        assertExpandableMenu(SHIPPING_MENU, "shipping",
                new MenuEntry(CARRIERS_ITEM, "carriers"),
                new MenuEntry(SHIPPING_PREFERENCES_ITEM, "preferences"));
        assertExpandableMenu(PAYMENT_MENU, "payment",
                new MenuEntry(PAYMENT_METHODS_ITEM, "paymentMethods"),
                new MenuEntry(PAYMENT_PREFERENCES_ITEM, "preferences"));
        assertExpandableMenu(INTERNATIONAL_MENU, "international",
                new MenuEntry(LOCALIZATION_ITEM, "localization"),
                new MenuEntry(LOCATIONS_ITEM, "locations"),
                new MenuEntry(TAXES_ITEM, "taxes"),
                new MenuEntry(TRANSLATIONS_ITEM, "translations"));
        assertSidebarGroup(CONFIGURE_MENU, "configure");
        assertExpandableMenu(SHOP_PARAMETERS_MENU, "shopParameters",
                new MenuEntry(GENERAL_ITEM, "general"),
                new MenuEntry(ORDER_SETTINGS_ITEM, "orderSettings"),
                new MenuEntry(PRODUCT_SETTINGS_ITEM, "productSettings"),
                new MenuEntry(CUSTOMER_SETTINGS_ITEM, "customerSettings"),
                new MenuEntry(CONTACT_ITEM, "contact"),
                new MenuEntry(TRAFFIC_SEO_ITEM, "trafficSeo"),
                new MenuEntry(SEARCH_ITEM, "searchMenu"));
        assertExpandableMenu(ADVANCED_PARAMETERS_MENU, "advancedParameters",
                new MenuEntry(ADVANCED_INFORMATION_ITEM, "information"),
                new MenuEntry(ADVANCED_PERFORMANCE_ITEM, "performance"),
                new MenuEntry(ADMINISTRATION_ITEM, "administration"),
                new MenuEntry(ADVANCED_EMAIL_ITEM, "e-mail"),
                new MenuEntry(ADVANCED_IMPORT_ITEM, "import"),
                new MenuEntry(TEAM_ITEM, "team"),
                new MenuEntry(DATABASE_ITEM, "database"),
                new MenuEntry(LOGS_ITEM, "logs"),
                new MenuEntry(WEBSERVICE_ITEM, "webservice"),
                new MenuEntry(EXPERIMENTAL_FEATURES_ITEM, "experimentalFeatures"),
                new MenuEntry(SECURITY_ITEM, "security"));
        assertSidebarGroup(COMMUNITY_MENU, "community");
        assertSidebarLink(WALL_OF_FAME_ITEM, "wallOfFame");
    }

    public void verifyAdvancedParametersMenu() {
        setSidebarMenuExpanded(true);
        expandMenuIfNeeded(ADVANCED_PARAMETERS_MENU, ADVANCED_INFORMATION_ITEM);
        Locator information = menuItem(ADVANCED_INFORMATION_ITEM);
        assertThat(information).isVisible();
        assertThat(menuItem(ADVANCED_PERFORMANCE_ITEM)).isVisible();
        assertThat(menuItem(ADVANCED_EMAIL_ITEM)).isVisible();
        assertThat(menuItem(ADVANCED_IMPORT_ITEM)).isVisible();
    }

    public void openProducts() {
        openMenuItem(CATALOG_MENU, PRODUCTS_ITEM);
    }

    public void openCategories() {
        openMenuItem(CATALOG_MENU, CATEGORIES_ITEM);
    }

    public void openMonitoring() {
        openMenuItem(CATALOG_MENU, MONITORING_ITEM);
    }

    public void openAttributesFeatures() {
        openMenuItem(CATALOG_MENU, ATTRIBUTES_FEATURES_ITEM);
    }

    public void openBrands() {
        openMenuItem(CATALOG_MENU, BRANDS_SUPPLIERS_ITEM);
    }

    public void openFiles() {
        openMenuItem(CATALOG_MENU, FILES_ITEM);
    }

    public void openDiscounts() {
        openMenuItem(CATALOG_MENU, DISCOUNTS_ITEM);
    }

    public void openStock() {
        openMenuItem(CATALOG_MENU, STOCK_ITEM);
    }

    public void expandCatalogMenu() {
        setSidebarMenuExpanded(true);
        assertSidebarLink(CATALOG_MENU, "catalog");
        expandMenuIfNeeded(CATALOG_MENU, PRODUCTS_ITEM);
    }

    public void checkCatalogSubmenu() {
        assertSidebarLink(PRODUCTS_ITEM, "products");
        assertSidebarLink(CATEGORIES_ITEM, "categories");
        assertSidebarLink(MONITORING_ITEM, "monitoring");
        assertSidebarLink(ATTRIBUTES_FEATURES_ITEM, "attributesFeatures");
        assertSidebarLink(BRANDS_SUPPLIERS_ITEM, "brandsSuppliers");
        assertSidebarLink(FILES_ITEM, "files");
        assertSidebarLink(DISCOUNTS_ITEM, "discounts");
        assertSidebarLink(STOCK_ITEM, "stock");
    }

    public void openOrders() {
        openMenuItem(ORDERS_MENU, ORDERS_ITEM);
    }

    public void openInvoices() {
        openMenuItem(ORDERS_MENU, INVOICES_ITEM);
    }

    public void openCreditSlips() {
        openMenuItem(ORDERS_MENU, CREDIT_SLIPS_ITEM);
    }

    public void openDeliverySlips() {
        openMenuItem(ORDERS_MENU, DELIVERY_SLIPS_ITEM);
    }

    public void openShoppingCarts() {
        openMenuItem(ORDERS_MENU, SHOPPING_CARTS_ITEM);
    }

    public void expandOrdersMenu() {
        setSidebarMenuExpanded(true);
        assertSidebarLink(ORDERS_MENU, "orders");
        expandMenuIfNeeded(ORDERS_MENU, ORDERS_ITEM);
    }

    public void checkOrdersSubmenu() {
        assertSidebarLink(ORDERS_ITEM, "orders");
        assertSidebarLink(INVOICES_ITEM, "invoices");
        assertSidebarLink(CREDIT_SLIPS_ITEM, "creditSlips");
        assertSidebarLink(DELIVERY_SLIPS_ITEM, "deliverySlips");
        assertSidebarLink(SHOPPING_CARTS_ITEM, "shoppingCarts");
    }

    public void expandCustomersMenu() {
        setSidebarMenuExpanded(true);
        assertSidebarLink(CUSTOMERS_MENU, "customers");
        expandMenuIfNeeded(CUSTOMERS_MENU, CUSTOMERS_ITEM);
    }

    public void checkCustomersSubmenu() {
        assertSidebarLink(CUSTOMERS_ITEM, "customers");
        assertSidebarLink(ADDRESSES_ITEM, "addresses");
    }

    public void expandCustomerServiceMenu() {
        setSidebarMenuExpanded(true);
        assertSidebarLink(CUSTOMER_SERVICE_MENU, "customerService");
        expandMenuIfNeeded(CUSTOMER_SERVICE_MENU, CUSTOMER_SERVICE_ITEM);
    }

    public void checkCustomerServiceSubmenu() {
        assertSidebarLink(CUSTOMER_SERVICE_ITEM, "customerService");
        assertSidebarLink(ORDER_MESSAGES_ITEM, "orderMessages");
        assertSidebarLink(MERCHANDISE_RETURNS_ITEM, "merchandiseReturns");
    }

    public void openShopPreferences() {
        openMenuItem(SHOP_PARAMETERS_MENU, GENERAL_ITEM);
    }

    public void openLocalization() {
        openMenuItem(INTERNATIONAL_MENU, LOCALIZATION_ITEM);
    }

    public void openLocations() {
        openMenuItem(INTERNATIONAL_MENU, LOCATIONS_ITEM);
    }

    public void openTaxes() {
        openMenuItem(INTERNATIONAL_MENU, TAXES_ITEM);
    }

    public void openTranslations() {
        openMenuItem(INTERNATIONAL_MENU, TRANSLATIONS_ITEM);
    }

    public void openCustomers() {
        openMenuItem(CUSTOMERS_MENU, CUSTOMERS_ITEM);
    }

    public void openAddresses() {
        openMenuItem(CUSTOMERS_MENU, ADDRESSES_ITEM);
    }

    public void openCustomerService() {
        openMenuItem(CUSTOMER_SERVICE_MENU, CUSTOMER_SERVICE_ITEM);
    }

    public void openOrderMessages() {
        openMenuItem(CUSTOMER_SERVICE_MENU, ORDER_MESSAGES_ITEM);
    }

    public void openMerchandiseReturns() {
        openMenuItem(CUSTOMER_SERVICE_MENU, MERCHANDISE_RETURNS_ITEM);
    }

    public void openAdvancedInformation() {
        openMenuItem(ADVANCED_PARAMETERS_MENU, ADVANCED_INFORMATION_ITEM);
    }

    public void openAdvancedPerformance() {
        openMenuItem(ADVANCED_PARAMETERS_MENU, ADVANCED_PERFORMANCE_ITEM);
    }

    public void openAdvancedEmail() {
        openMenuItem(ADVANCED_PARAMETERS_MENU, ADVANCED_EMAIL_ITEM);
    }

    public void expandModulesMenu() {
        setSidebarMenuExpanded(true);
        assertSidebarLink(MODULES_MENU, "modules");
        expandMenuIfNeeded(MODULES_MENU, MODULE_MANAGER_ITEM);
    }

    public void checkModulesSubmenu() {
        assertSidebarLink(MODULE_MANAGER_ITEM, "moduleManager");
    }

    public void openModuleManager() {
        openMenuItem(MODULES_MENU, MODULE_MANAGER_ITEM);
    }

    public void openCarriers() {
        openMenuItem(SHIPPING_MENU, CARRIERS_ITEM);
    }

    public void openPaymentPreferences() {
        openMenuItem(PAYMENT_MENU, PAYMENT_PREFERENCES_ITEM);
    }

    public void openThemeLogo() {
        openMenuItem(DESIGN_MENU, THEME_LOGO_ITEM);
    }

    private void openMenuItem(String groupId, String itemId) {
        setSidebarMenuExpanded(true);
        expandMenuIfNeeded(groupId, itemId);
        Locator item = menuItem(itemId);
        AllureArtifacts.screenshot(page, "Opening menu item " + itemId);
        item.click();
    }

    private void assertExpandableMenu(String menuId, String textKey, MenuEntry... entries) {
        assertSidebarLink(menuId, textKey);
        if (entries.length > 0) {
            expandMenuIfNeeded(menuId, entries[0].itemId());
            for (MenuEntry entry : entries) {
                assertSidebarLink(entry.itemId(), entry.textKey());
            }
        }
    }

    private void expandMenuIfNeeded(String menuId, String firstItemId) {
        Locator firstItem = menuItem(firstItemId);
        if (!firstItem.isVisible()) {
            AllureArtifacts.screenshot(page, "Expanding " + menuId + " menu");
            menuItem(menuId).click();
            firstItem.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        }
    }

    private void assertSidebarGroup(String groupId, String textKey) {
        Locator groupLabel = page.getByTestId(groupId).getByText(Texts.get(locale, textKey), new Locator.GetByTextOptions().setExact(true));
        assertThat(groupLabel).isVisible();
    }

    private void assertSidebarLink(String itemId, String textKey) {
        Locator item = menuItem(itemId);
        assertThat(item).isVisible();
        assertThat(item).containsText(Texts.get(locale, textKey));
    }

    public void setSidebarMenuExpanded(boolean expanded) {
        if (isMobileViewport()) {
            Locator mobileSidebar = page.locator("nav.nav-bar.mobile-nav.expanded");
            if (mobileSidebar.isVisible() != expanded) {
                AllureArtifacts.screenshot(page, expanded ? "Opening sidebar menu" : "Closing sidebar menu");
                mobileMenuButton.click();
            }
            try {
                // In rare cases the menu may not expand/collapse in time, so we catch the timeout error and make another try to expand/collapse the menu
                mobileSidebar.waitFor(new Locator.WaitForOptions().setState(expanded ? VISIBLE : HIDDEN).setTimeout(TIMEOUT));
            } catch (TimeoutError e) {
                if (mobileSidebar.isVisible() != expanded) {
                    AllureArtifacts.screenshot(page, expanded ? "Opening sidebar menu" : "Closing sidebar menu");
                    mobileMenuButton.click();
                }
            }
        } else {
            Locator sellLabel = page.getByTestId(SELL_MENU).getByText(Texts.get(locale, "sell"), new Locator.GetByTextOptions().setExact(true));
            if (sellLabel.isVisible() != expanded) {
                desktopMenuButton.click();
            }
            sellLabel.waitFor(new Locator.WaitForOptions().setState(expanded ? VISIBLE : HIDDEN));
        }
    }

    private boolean isMobileViewport() {
        return page.viewportSize() != null && page.viewportSize().width < TABLET;
    }

    private Locator menuItem(String itemId) {
        return page.getByTestId(itemId).locator(":scope > a.link");
    }

    private record MenuEntry(String itemId, String textKey) {
    }
}
