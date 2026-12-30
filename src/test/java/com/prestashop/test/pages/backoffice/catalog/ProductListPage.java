package com.prestashop.test.pages.backoffice.catalog;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.BasePage;
import com.prestashop.test.pages.backoffice.BaseBackofficePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.COLUMNHEADER;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.microsoft.playwright.options.AriaRole.SPINBUTTON;
import static com.microsoft.playwright.options.AriaRole.TEXTBOX;
import static com.microsoft.playwright.options.WaitForSelectorState.VISIBLE;
import static java.util.regex.Pattern.compile;

public class ProductListPage extends BaseBackofficePage {

    private final String locale;
    private final Locator heading;
    private final Locator newProductLink;
    private final Locator floatingActionsButton;
    private final Locator floatingNewProductLink;
    private final Locator productListHeading;
    private final Locator settingsButton;
    private final Locator table;
    private final Locator categoryFilterButton;
    private final Locator nameFilter;
    private final Locator referenceFilter;
    private final Locator categoryColumnFilter;
    private final Locator minimumPriceFilter;
    private final Locator maximumPriceFilter;
    private final Locator statusFilter;
    private final Locator searchButton;
    private final Locator resetButton;
    private final Locator addNewProductButton;

    public ProductListPage(Page page, String locale) {
        super(page, locale);
        this.locale = locale == null ? "en" : locale;
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "products")).setLevel(1));
        newProductLink = page.locator("#page-header-desc-configuration-add");
        floatingActionsButton = page.locator("div.btn-floating > button");
        floatingNewProductLink = page.locator("#page-header-desc-floating-configuration-add");
        productListHeading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(compile(".*" + Texts.get(this.locale, "products") + " \\(.*"))
                .setLevel(3));
        settingsButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "settings")));
        table = page.getByTestId("product_grid_table");
        categoryFilterButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "filterByCategories")));
        nameFilter = page.locator("input[placeholder='" + Texts.get(this.locale, "searchName") + "']");
        referenceFilter = page.locator("#product_reference");
        categoryColumnFilter = page.locator("#product_category");
        minimumPriceFilter = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "min")).setExact(true));
        maximumPriceFilter = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "max")).setExact(true));
        statusFilter = page.locator("#product_active");
        searchButton = table.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "backofficeSearch")));
        resetButton = table.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "reset")));
        addNewProductButton = page.frameLocator("iframe[src*='products-v2/create']").getByTestId("create_product_create");
    }

    @Override
    public ProductListPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(heading).isVisible();
        return this;
    }

    public ProductListPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking products list structure");
        assertThat(heading).isVisible();
        verifyNewProductAction();
        assertThat(productListHeading).isVisible();
        assertThat(settingsButton).isVisible();
        assertThat(table).isVisible();
        assertThat(categoryFilterButton).isVisible();
        verifyColumn("id");
        verifyColumn("image");
        verifyColumn("name");
        verifyColumn("reference");
        verifyColumn("category");
        verifyColumn("priceTaxExcl");
        verifyColumn("priceTaxIncl");
        verifyColumn("quantity");
        verifyColumn("status");
        verifyColumn("actions");
        assertThat(nameFilter).isVisible();
        assertThat(referenceFilter).isVisible();
        assertThat(categoryColumnFilter).isVisible();
        assertThat(minimumPriceFilter).isVisible();
        assertThat(maximumPriceFilter).isVisible();
        assertThat(page.getByRole(SPINBUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "min")).setExact(true))).hasCount(2);
        assertThat(page.getByRole(SPINBUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "max")).setExact(true))).hasCount(2);
        assertThat(statusFilter).isVisible();
        assertThat(searchButton).isVisible();
        assertThat(resetButton).isVisible();
        return this;
    }

    private void verifyNewProductAction() {
        if (page.viewportSize() == null || page.viewportSize().width >= BasePage.BOOTSTRAP_MD) {
            assertThat(newProductLink).isVisible();
        } else {
            AllureArtifacts.screenshot(page, "Opening floating Products action");
            floatingActionsButton.click();
            assertThat(floatingNewProductLink).isVisible();
            AllureArtifacts.screenshot(page, "Closing floating Products action");
            floatingActionsButton.click();
        }
    }

    private void verifyColumn(String textKey) {
        assertThat(table.getByRole(COLUMNHEADER,
                new Locator.GetByRoleOptions().setName(Texts.get(locale, textKey)).setExact(true))).isVisible();
    }

    public ProductListPage filterByName(String name) {
        AllureArtifacts.screenshot(page, "Filtering products by name: " + name);
        nameFilter.fill(name);
        nameFilter.press("Enter");
        // Filtering submits the grid form and reloads the list. Wait for the
        // navigation to finish before interacting with the (possibly stale) table.
        page.waitForLoadState();
        page.getByTestId("product_grid_table").waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        return this;
    }

    public boolean getProductActiveState(int row) {
        Locator onRadio = page.getByTestId("product_grid_table").locator("tbody tr").nth(row - 1).locator("input[type='radio']").nth(1);
        return onRadio.isChecked();
    }

    public ProductListPage setProductActiveState(int row, boolean active) {
        AllureArtifacts.screenshot(page, "Setting product active state to " + active);
        Locator radios = page.getByTestId("product_grid_table").locator("tbody tr").nth(row - 1).locator("input[type='radio']");
        (active ? radios.nth(1) : radios.nth(0)).click();
        return this;
    }

    public void clickEditFirstProduct() {
        AllureArtifacts.screenshot(page, "Opening first product for editing");
        page.getByTestId("product_grid_table").locator("tbody tr").first().getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(locale, "edit")))
                .click();
    }

    public void clickNewProduct() {
        AllureArtifacts.screenshot(page, "Opening new product form");
        newProductLink.click();
        addNewProductButton.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
    }

    public void clickAddNewProduct() {
        AllureArtifacts.screenshot(page, "Creating new product");
        addNewProductButton.click();
        new ProductEditPage(page, locale).verifyLoaded();
    }

    public boolean deleteProductByName(String name) {
        AllureArtifacts.screenshot(page, "Deleting product: " + name);
        filterByName(name);
        Locator row = page.getByTestId("product_grid_table").locator("tbody tr").filter(new Locator.FilterOptions().setHasText(name));
        if (row.count() == 0) {
            return false;
        }
        AllureArtifacts.screenshot(page, "Deleting product: " + name);
        deleteRow(row.first());
        return true;
    }

    private void deleteRow(Locator row) {
        row.locator(".dropdown-toggle").click();
        row.getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(locale, "delete"))).click();
        page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(locale, "delete"))).click();
        // Wait for the confirmation dialog to close and the grid to settle after
        // the (possibly asynchronous) deletion request completes.
        page.waitForLoadState();
        page.getByTestId("product_grid_table").waitFor(new Locator.WaitForOptions().setState(VISIBLE));
    }

    public ProductListPage verifyProductDeleted(String name) {
        AllureArtifacts.screenshot(page, "Verifying product is deleted: " + name);
        filterByName(name);
        assertThat(page.getByTestId("product_grid_table").locator("tbody tr").filter(new Locator.FilterOptions().setHasText(name))).hasCount(0);
        return this;
    }
}

