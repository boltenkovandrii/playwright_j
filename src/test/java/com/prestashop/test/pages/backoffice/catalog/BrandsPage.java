package com.prestashop.test.pages.backoffice.catalog;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.BasePage;
import com.prestashop.test.pages.backoffice.BaseBackofficePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.ALERT;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.COLUMNHEADER;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.microsoft.playwright.options.AriaRole.TABLE;
import static com.microsoft.playwright.options.WaitForSelectorState.HIDDEN;
import static java.util.regex.Pattern.compile;

public class BrandsPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator headerAddBrandAction;
    private final Locator headerAddBrandAddressAction;
    private final Locator floatingAddBrandAction;
    private final Locator floatingAddBrandAddressAction;
    private final Locator floatingActionsButton;
    private final Locator floatingActionsMenu;
    private final Locator tabBar;
    private final Locator brandsTab;
    private final Locator suppliersTab;
    private final Locator alert;
    private final Locator brandsListHeading;
    private final Locator brandsGrid;
    private final Locator settingsButton;
    private final Locator bulkActionsButton;
    private final Locator table;

    public BrandsPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "brands")).setLevel(1));
        headerAddBrandAction = page.locator("#page-header-desc-configuration-add_manufacturer");
        headerAddBrandAddressAction = page.locator("#page-header-desc-configuration-add_manufacturer_address");
        floatingAddBrandAction = page.locator("#page-header-desc-floating-configuration-add_manufacturer");
        floatingAddBrandAddressAction = page.locator("#page-header-desc-floating-configuration-add_manufacturer_address");
        floatingActionsButton = page.locator("div.btn-floating > button");
        floatingActionsMenu = page.locator("div.btn-floating-container");
        tabBar = page.getByTestId("head_tabs");
        brandsTab = tabBar.getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "brands")).setExact(true));
        suppliersTab = tabBar.getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "suppliers")).setExact(true));
        alert = page.getByRole(ALERT);
        brandsListHeading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(compile(".*" + Texts.get(this.locale, "brands") + " \\(.*"))
                .setLevel(3));
        brandsGrid = page.locator(".js-grid-panel").filter(new Locator.FilterOptions().setHas(brandsListHeading));
        settingsButton = brandsGrid.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "settings")));
        bulkActionsButton = brandsGrid.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "bulkActions")));
        table = brandsGrid.getByRole(TABLE);
    }

    @Override
    public BrandsPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(heading).isVisible();
        return this;
    }

    public BrandsPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking brands page structure");
        assertThat(heading).isVisible();
        verifyPageActions();
        assertThat(brandsTab).isVisible();
        assertThat(brandsTab).containsClass("current");
        assertThat(suppliersTab).isVisible();
        assertThat(alert).isVisible();
        assertThat(brandsListHeading).isVisible();
        assertThat(settingsButton).isVisible();
        assertThat(bulkActionsButton).isVisible();
        assertThat(table).isVisible();
        verifyColumn("id");
        verifyColumn("logo");
        verifyColumn("name");
        verifyColumn("addresses");
        return this;
    }

    public SuppliersPage openSuppliersTab() {
        suppliersTab.click();
        return new SuppliersPage(page, locale).verifyLoaded();
    }

    private void verifyPageActions() {
        if (page.viewportSize() == null || page.viewportSize().width >= BasePage.BOOTSTRAP_MD) {
            assertThat(headerAddBrandAction).isVisible();
            assertThat(headerAddBrandAddressAction).isVisible();
        } else {
            AllureArtifacts.screenshot(page, "Opening floating Brands actions");
            floatingActionsButton.click();
            assertThat(floatingAddBrandAction).isVisible();
            assertThat(floatingAddBrandAddressAction).isVisible();
            assertThat(floatingActionsMenu).containsClass("show");
            AllureArtifacts.screenshot(page, "Closing floating Brands actions");
            floatingActionsButton.click();
            floatingActionsMenu.waitFor(new Locator.WaitForOptions().setState(HIDDEN));
        }
    }

    private void verifyColumn(String textKey) {
        assertThat(table.getByRole(COLUMNHEADER, new Locator.GetByRoleOptions().setName(Texts.get(locale, textKey)).setExact(true))).isVisible();
    }
}
