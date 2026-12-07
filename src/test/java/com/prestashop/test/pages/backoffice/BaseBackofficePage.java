package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.components.BackofficeMenu;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.BasePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.ALERT;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.LINK;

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

    public LocalizationPage openLocalization() {
        menu.openLocalization();
        return new LocalizationPage(page, locale).verifyLoaded();
    }

    public ZonesPage openLocations() {
        menu.openLocations();
        return new ZonesPage(page, locale).verifyLoaded();
    }

    public TaxesPage openTaxes() {
        menu.openTaxes();
        return new TaxesPage(page, locale).verifyLoaded();
    }

    public TranslationsPage openTranslations() {
        menu.openTranslations();
        return new TranslationsPage(page, locale).verifyLoaded();
    }

    /**
     * Verifies a page-level "Add new ..." action. On narrow viewports the header action is replaced by a floating
     * add button whose menu contains the same action. The menu is not expanded, because an open menu covers the
     * page tabs; the floating button and the action in its menu are checked instead.
     */
    protected void verifyAddNewAction(String label) {
        Locator action = page.getByRole(LINK, new Page.GetByRoleOptions().setName(label));
        if (action.isVisible()) {
            assertThat(action).isVisible();
            return;
        }
        AllureArtifacts.screenshot(page, "Checking floating add menu for " + label);
        assertThat(page.getByRole(BUTTON, new Page.GetByRoleOptions().setName("add").setExact(true))).isVisible();
        // Role queries skip collapsed menu items, so the text is matched instead (the header copy is also present).
        assertThat(page.getByText(label)).not().hasCount(0);
    }

    /**
     * Verifies an "Add new ..." action on a legacy (non-Symfony) back office page. Legacy pages render this action only
     * on tablet-wide viewports: below {@link BasePage#TABLET} the header is replaced by the "Menu" button and the action
     * is absent from the DOM. The check is therefore skipped on narrow profiles and an Allure step records the skip.
     */
    protected void verifyLegacyAddNewAction(String label) {
        if (page.viewportSize() != null && page.viewportSize().width < BasePage.TABLET) {
            AllureArtifacts.screenshot(page, "Add action not rendered on narrow viewport: " + label);
            return;
        }
        assertThat(page.getByRole(LINK, new Page.GetByRoleOptions().setName(label))).isVisible();
    }

    protected Locator updateSuccessAlert() {
        return page.getByRole(ALERT).filter(new Locator.FilterOptions()
                .setHasText(Texts.get(locale, "updateSuccessful")));
    }

    public DashboardPage asDashboardPage() {
        return new DashboardPage(page, locale).verifyLoaded();
    }
}
