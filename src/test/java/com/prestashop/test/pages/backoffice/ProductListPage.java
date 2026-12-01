package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.components.BackofficeMenu;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;

import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.microsoft.playwright.options.WaitForSelectorState.VISIBLE;

public class ProductListPage extends BaseBackofficePage {

    private final String locale;
    private final Locator heading;
    private final Locator newProductLink;
    private final Locator table;
    private final Locator nameFilter;

    public ProductListPage(Page page, String locale) {
        super(page, locale);
        this.locale = locale == null ? "en" : locale;
        heading = page.locator("h1.title");
        newProductLink = page.locator("a[href*='products-v2/create']");
        table = page.getByTestId("product_grid_table");
        nameFilter = page.locator("input[placeholder='" + Texts.get(this.locale, "searchName") + "']");
    }

    @Override
    public ProductListPage open() {
        new DashboardPage(page, locale).open();
        new BackofficeMenu(page, locale).openProducts();
        return verifyLoaded();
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
        org.junit.jupiter.api.Assertions.assertTrue(newProductLink.count() > 0, "New product action should be available");
        assertThat(table).isVisible();
        assertThat(nameFilter).isVisible();
        return this;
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
        page.getByTestId("product_grid_table").locator("tbody tr").first().getByRole(LINK, new Locator.GetByRoleOptions().setName("edit")).click();
    }

    public void clickNewProduct() {
        AllureArtifacts.screenshot(page, "Opening new product form");
        String href = page.locator(".title-row a[href*='products-v2/create']").getAttribute("href");
        if (href != null && !href.startsWith("http")) {
            href = com.prestashop.test.pages.BasePage.baseUrl() + href;
        }
        page.navigate(href);
        page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(locale, "addNewProduct"))).waitFor(new Locator.WaitForOptions().setState(VISIBLE));
    }

    public void clickAddNewProduct() {
        AllureArtifacts.screenshot(page, "Creating new product");
        page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(locale, "addNewProduct"))).click();
        new ProductEditPage(page, locale).verifyLoaded();
    }

    public void deleteFirstProduct() {
        AllureArtifacts.screenshot(page, "Deleting first product");
        // Operate on the first row explicitly so the action is not affected by
        // other rows that may still be present while/after filtering.
        Locator firstRow = page.getByTestId("product_grid_table").locator("tbody tr").first();
        firstRow.locator(".dropdown-toggle").click();
        firstRow.getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(locale, "delete"))).click();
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

