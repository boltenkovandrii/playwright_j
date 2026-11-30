package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import static com.microsoft.playwright.options.AriaRole.LINK;
import static java.util.regex.Pattern.compile;

public class DashboardPage extends BaseBackofficePage {

    private final String locale;
    private final Locator profileMenuToggle;
    private final Locator signOutLink;

    public DashboardPage(Page page, String locale) {
        super(page, locale);
        this.locale = locale == null ? "en" : locale;
        profileMenuToggle = page.getByRole(LINK, new Page.GetByRoleOptions().setName("account_circle").setExact(true));
        signOutLink = page.getByTestId("employee_links")
                .getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "signOut")));
    }

    public DashboardPage withLocale(String locale) {
        return new DashboardPage(page, locale).verifyLoaded();
    }

    @Override
    public DashboardPage open(String path) {
        super.open(path);
        return this;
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

    public LoginPage signOut() {
        AllureArtifacts.screenshot(page, "Signing out of back office");
        openProfileMenu();
        signOutLink.click();
        page.waitForURL("**/admin-dev/index.php?controller=AdminLogin*");
        return new LoginPage(page).verifyLoaded();
    }
}
