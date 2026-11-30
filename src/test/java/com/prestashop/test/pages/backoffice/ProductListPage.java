package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.LINK;

public class ProductListPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator newProductLink;
    private final Locator table;
    private final Locator nameFilter;

    public ProductListPage(Page page) {
        super(page);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName("Products").setExact(true).setLevel(1));
        newProductLink = page.locator("a[href*='products-v2/create']");
        table = page.getByTestId("product_grid_table");
        nameFilter = page.getByPlaceholder("Search name");
    }

    @Override
    public ProductListPage open() {
        new DashboardPage(page).open();
        new com.prestashop.test.components.BackofficeMenu(page).openProducts();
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
        return this;
    }

    public boolean getFirstProductActiveState() {
        Locator onRadio = page.getByTestId("product_grid_table").locator("tbody tr").first().locator("input[type='radio']").nth(1);
        return onRadio.isChecked();
    }

    @SuppressWarnings("checkstyle:MagicNumber")
    public ProductListPage setFirstProductActiveState(boolean active) {
        AllureArtifacts.screenshot(page, "Setting first product active state to " + active);
        Locator radios = page.getByTestId("product_grid_table").locator("tbody tr").first().locator("input[type='radio']");
        (active ? radios.nth(1) : radios.nth(0)).click();
        page.waitForTimeout(500);
        return this;
    }

    public void clickEditFirstProduct() {
        AllureArtifacts.screenshot(page, "Opening first product for editing");
        page.getByTestId("product_grid_table").locator("tbody tr").first().getByRole(LINK, new Locator.GetByRoleOptions().setName("edit")).click();
    }
}
