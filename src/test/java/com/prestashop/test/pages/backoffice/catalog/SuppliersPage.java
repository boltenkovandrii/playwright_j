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
import static java.util.regex.Pattern.compile;

public class SuppliersPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator addSupplierAction;
    private final Locator floatingActionsButton;
    private final Locator floatingAddSupplierAction;
    private final Locator tabBar;
    private final Locator brandsTab;
    private final Locator suppliersTab;
    private final Locator supplierDisplayAlert;
    private final Locator suppliersListHeading;
    private final Locator settingsButton;
    private final Locator bulkActionsButton;
    private final Locator table;

    public SuppliersPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "suppliers")).setLevel(1));
        addSupplierAction = page.locator("#page-header-desc-configuration-add");
        floatingActionsButton = page.locator("div.btn-floating > button");
        floatingAddSupplierAction = page.locator("#page-header-desc-floating-configuration-add");
        tabBar = page.getByTestId("head_tabs");
        brandsTab = tabBar.getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "brands")).setExact(true));
        suppliersTab = tabBar.getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "suppliers")).setExact(true));
        supplierDisplayAlert = page.getByRole(ALERT).filter(new Locator.FilterOptions().setHasText(Texts.get(this.locale, "suppliers")));
        suppliersListHeading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(compile(".*" + Texts.get(this.locale, "suppliers") + " \\(.*"))
                .setLevel(3));
        settingsButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "settings")));
        bulkActionsButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "bulkActions")));
        table = page.getByRole(TABLE);
    }

    @Override
    public SuppliersPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(heading).isVisible();
        return this;
    }

    public SuppliersPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking suppliers page structure");
        assertThat(heading).isVisible();
        verifyAddSupplierAction();
        assertThat(brandsTab).isVisible();
        assertThat(suppliersTab).containsClass("current");
        assertThat(supplierDisplayAlert).isVisible();
        assertThat(suppliersListHeading).isVisible();
        assertThat(settingsButton).isVisible();
        assertThat(bulkActionsButton).isVisible();
        assertThat(table).isVisible();
        verifyColumn("id");
        verifyColumn("logo");
        verifyColumn("name");
        verifyColumn("numberOfProducts");
        return this;
    }

    private void verifyAddSupplierAction() {
        if (page.viewportSize() == null || page.viewportSize().width >= BasePage.BOOTSTRAP_MD) {
            assertThat(addSupplierAction).isVisible();
        } else {
            AllureArtifacts.screenshot(page, "Opening floating Suppliers action");
            floatingActionsButton.click();
            assertThat(floatingAddSupplierAction).isVisible();
            AllureArtifacts.screenshot(page, "Closing floating Suppliers action");
            floatingActionsButton.click();
        }
    }

    private void verifyColumn(String textKey) {
        assertThat(table.getByRole(COLUMNHEADER, new Locator.GetByRoleOptions().setName(Texts.get(locale, textKey)).setExact(true))).isVisible();
    }
}
