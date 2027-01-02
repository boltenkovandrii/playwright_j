package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.storefront.HomePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.microsoft.playwright.options.AriaRole.TEXTBOX;
import static java.util.regex.Pattern.compile;

public class DashboardPage extends BaseBackofficePage {

    private final String locale;
    private final Locator profileMenuToggle;
    private final Locator signOutLink;
    private final Locator mobileMenuButton;
    private final Locator viewStoreLink;
    private final Locator shopVersion;
    private final Locator quickAccessButton;
    private final Locator notifications;
    private final Locator searchInput;

    public DashboardPage(Page page, String locale) {
        super(page, locale);
        this.locale = locale == null ? "en" : locale;
        profileMenuToggle = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "accountCircle")).setExact(true));
        signOutLink = page.getByTestId("employee_links").getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "signOut")));
        mobileMenuButton = page.locator(".js-mobile-menu");
        viewStoreLink = page.locator("a[href='" + baseUrl() + "/']");
        shopVersion = page.getByTestId("shop_version");
        quickAccessButton = page.getByTestId("quick_select");
        searchInput = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "backofficeSearch")));
        notifications = page.getByTestId("notification");
    }

    public DashboardPage withLocale(String locale) {
        return new DashboardPage(page, locale).verifyLoaded();
    }

    public DashboardPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking back office dashboard overview");
        assertThat(page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(locale, "dashboard")).setLevel(1))).isVisible();
        assertThat(page.locator("#dashactivity")).isVisible();
        assertThat(page.locator("#dashtrends")).isVisible();
        menu.checkStructure();
        checkHeaderControls();
        return this;
    }

    private void checkHeaderControls() {
        if (page.viewportSize() == null || page.viewportSize().width >= TABLET) {
            assertThat(shopVersion).isVisible();
            assertThat(quickAccessButton).isVisible();
            assertThat(searchInput).isVisible();
            assertThat(notifications).isVisible();
            assertThat(profileMenuToggle).isVisible();
        } else {
            // Mobile replaces the version, Quick Access, global search, notifications,
            // and profile controls with a compact header and the sidebar drawer.
            assertThat(mobileMenuButton).isVisible();
        }
    }

    @Override
    public DashboardPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*AdminDashboard.*"));
        return this;
    }

    public DashboardPage openProfileMenu() {
        AllureArtifacts.screenshot(page, "Opening back office profile menu");
        profileMenuToggle.click();
        assertThat(signOutLink).isVisible();
        return this;
    }

    public DashboardPage expandOrdersMenu() {
        menu.expandOrdersMenu();
        return this;
    }

    public DashboardPage checkOrdersSubmenu() {
        menu.checkOrdersSubmenu();
        return this;
    }

    public DashboardPage expandCatalogMenu() {
        menu.expandCatalogMenu();
        return this;
    }

    public DashboardPage checkCatalogSubmenu() {
        menu.checkCatalogSubmenu();
        return this;
    }

    public DashboardPage expandCustomersMenu() {
        menu.expandCustomersMenu();
        return this;
    }

    public DashboardPage checkCustomersSubmenu() {
        menu.checkCustomersSubmenu();
        return this;
    }

    public DashboardPage expandCustomerServiceMenu() {
        menu.expandCustomerServiceMenu();
        return this;
    }

    public DashboardPage checkCustomerServiceSubmenu() {
        menu.checkCustomerServiceSubmenu();
        return this;
    }

    public DashboardPage expandModulesMenu() {
        menu.expandModulesMenu();
        return this;
    }

    public DashboardPage checkModulesSubmenu() {
        menu.checkModulesSubmenu();
        return this;
    }

    public DashboardPage openStorefrontInNewContext() {
        AllureArtifacts.screenshot(page, "Opening storefront from back office header");
        try (Page storefront = page.waitForPopup(() -> viewStoreLink.click())) {
            new HomePage(storefront, locale).verifyLoaded().checkStructure();
        }
        return this;
    }

    public LoginPage signOut() {
        AllureArtifacts.screenshot(page, "Signing out of back office");
        openProfileMenu();
        signOutLink.click();
        page.waitForURL("**/admin-dev/index.php?controller=AdminLogin*");
        return new LoginPage(page).verifyLoaded();
    }
}
