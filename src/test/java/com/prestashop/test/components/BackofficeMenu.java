package com.prestashop.test.components;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.WaitForSelectorState.VISIBLE;
import static com.prestashop.test.pages.BasePage.TABLET;

public class BackofficeMenu {

    private static final String SHOP_PARAMETERS_MENU = "subtab-ShopParameters";
    private static final String PREFERENCES_MENU_ITEM = "subtab-AdminParentPreferences";
    private static final String CUSTOMERS_MENU = "subtab-AdminParentCustomer";
    private static final String CUSTOMERS_ITEM = "subtab-AdminCustomers";
    private static final String CUSTOMER_SERVICE_MENU = "subtab-AdminParentCustomerThreads";
    private static final String CUSTOMER_SERVICE_ITEM = "subtab-AdminCustomerThreads";
    private static final String ORDER_MESSAGES_ITEM = "subtab-AdminOrderMessage";
    private static final String ADVANCED_PARAMETERS_MENU = "subtab-AdminAdvancedParameters";
    private static final String ADVANCED_INFORMATION_ITEM = "subtab-AdminInformation";
    private static final String ADVANCED_PERFORMANCE_ITEM = "subtab-AdminPerformance";
    private static final String ADVANCED_EMAIL_ITEM = "subtab-AdminEmails";
    private static final String ADVANCED_IMPORT_ITEM = "subtab-AdminImport";

    private final Page page;
    private final String locale;

    public BackofficeMenu(Page page, String locale) {
        this.page = page;
        this.locale = locale == null ? "en" : locale;
    }

    public void openProducts() {
        openMobileMenuIfNeeded();
        Locator sidebar = page.locator("nav.nav-bar");
        Locator catalog = sidebar.getByText(Texts.get(locale, "catalog"));
        Locator products = sidebar.getByText(Texts.get(locale, "products"));

        if (!products.isVisible()) {
            AllureArtifacts.screenshot(page, "Opening products menu");
            catalog.click();
            products.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        }
        products.click();
    }

    public void openShopPreferences() {
        openMenuItem(SHOP_PARAMETERS_MENU, PREFERENCES_MENU_ITEM);
    }

    public void openCustomers() {
        openMenuItem(CUSTOMERS_MENU, CUSTOMERS_ITEM);
    }

    public void openCustomerService() {
        openMenuItem(CUSTOMER_SERVICE_MENU, CUSTOMER_SERVICE_ITEM);
    }

    public void openOrderMessages() {
        openMenuItem(CUSTOMER_SERVICE_MENU, ORDER_MESSAGES_ITEM);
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

    public void verifyAdvancedParametersMenu() {
        openMobileMenuIfNeeded();
        Locator information = menuItem(ADVANCED_INFORMATION_ITEM);
        if (!information.isVisible()) {
            AllureArtifacts.screenshot(page, "Expanding Advanced Parameters menu");
            menuGroup(ADVANCED_PARAMETERS_MENU).click();
            information.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        }
        assertThat(information).isVisible();
        assertThat(menuItem(ADVANCED_PERFORMANCE_ITEM)).isVisible();
        assertThat(menuItem(ADVANCED_EMAIL_ITEM)).isVisible();
        assertThat(menuItem(ADVANCED_IMPORT_ITEM)).isVisible();
    }

    private void openMenuItem(String groupId, String itemId) {
        openMobileMenuIfNeeded();
        Locator item = menuItem(itemId);
        if (!item.isVisible()) {
            AllureArtifacts.screenshot(page, "Expanding " + groupId + " menu");
            menuGroup(groupId).click();
            item.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        }
        AllureArtifacts.screenshot(page, "Opening menu item " + itemId);
        item.click();
    }

    private Locator menuGroup(String groupId) {
        return page.getByTestId(groupId).locator(":scope > a.link");
    }

    private Locator menuItem(String itemId) {
        return page.getByTestId(itemId).locator("a.link");
    }

    private void openMobileMenuIfNeeded() {
        // On narrow (mobile or tablet) profiles the sidebar is collapsed behind a hamburger button
        // (class "mobile-nav", shifted off-screen with margin-left:-100%). The sidebar keeps the
        // "expanded" class after navigating through it, and then it covers the hamburger button.
        if (page.viewportSize() != null && page.viewportSize().width < TABLET && !isMobileMenuExpanded()) {
            AllureArtifacts.screenshot(page, "Opening sidebar menu");
            page.locator(".js-mobile-menu").click();
            page.locator("nav.nav-bar.mobile-nav.expanded").waitFor(new Locator.WaitForOptions().setState(VISIBLE));
            AllureArtifacts.screenshot(page, "Sidebar menu opened");
        }
    }

    private boolean isMobileMenuExpanded() {
        return page.locator("nav.nav-bar.mobile-nav.expanded").isVisible();
    }
}
