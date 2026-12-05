package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Page;
import com.prestashop.test.components.BackofficeMenu;
import com.prestashop.test.pages.BasePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BaseBackofficePage extends BasePage<BaseBackofficePage> {

    protected final String locale;
    protected final BackofficeMenu menu;

    public BaseBackofficePage(Page page, String locale) {
        super(page);
        this.locale = locale == null ? "en" : locale;
        this.menu = new BackofficeMenu(page, this.locale);
    }

    @Override
    public BaseBackofficePage verifyLoaded() {
        assertThat(page.locator("body")).isVisible();
        return this;
    }

    public BaseBackofficePage setSidebarMenuExpanded(boolean expanded) {
        menu.setSidebarMenuExpanded(expanded);
        return this;
    }

    public ProductListPage openProducts() {
        menu.openProducts();
        return new ProductListPage(page, locale).verifyLoaded();
    }

    public ShopPreferencesPage openShopPreferences() {
        menu.openShopPreferences();
        return new ShopPreferencesPage(page, locale).verifyLoaded();
    }

    public CustomersPage openCustomers() {
        menu.openCustomers();
        return new CustomersPage(page, locale).verifyLoaded();
    }

    public CustomerServicePage openCustomerService() {
        menu.openCustomerService();
        return new CustomerServicePage(page, locale).verifyLoaded();
    }

    public OrderMessagesPage openOrderMessages() {
        menu.openOrderMessages();
        return new OrderMessagesPage(page, locale).verifyLoaded();
    }

    public AdvancedParametersInformationPage openAdvancedInformation() {
        menu.openAdvancedInformation();
        return new AdvancedParametersInformationPage(page, locale).verifyLoaded();
    }

    public AdvancedParametersPerformancePage openAdvancedPerformance() {
        menu.openAdvancedPerformance();
        return new AdvancedParametersPerformancePage(page, locale).verifyLoaded();
    }

    public AdvancedParametersEmailPage openAdvancedEmail() {
        menu.openAdvancedEmail();
        return new AdvancedParametersEmailPage(page, locale).verifyLoaded();
    }

    public DashboardPage asDashboardPage() {
        return new DashboardPage(page, locale).verifyLoaded();
    }
}
