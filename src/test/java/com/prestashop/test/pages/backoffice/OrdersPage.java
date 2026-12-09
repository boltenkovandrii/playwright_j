package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.SelectOption;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.microsoft.playwright.options.WaitForSelectorState.VISIBLE;
import static java.util.regex.Pattern.compile;

public class OrdersPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator ordersHeading;
    private final Locator table;
    private final Locator idFilter;
    private final Locator statusFilter;
    private final Locator searchButton;
    private final Locator resetButton;

    public OrdersPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "orders")).setLevel(1));
        ordersHeading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(compile(".*" + Texts.get(locale, "orders") + " \\(.*")).setLevel(3));
        table = page.getByTestId("order_grid_table");
        idFilter = page.locator("#order_id_order");
        statusFilter = page.locator("#order_osname");
        searchButton = table.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "backofficeSearch")));
        resetButton = table.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "reset")));
    }

    @Override
    public OrdersPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/sell/orders/.*"));
        assertThat(heading).isVisible();
        assertThat(table).isVisible();
        return this;
    }

    public OrdersPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking orders list structure");
        assertThat(heading).isVisible();
        Locator addNewOrder = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(locale, "addNewOrder")));
        if (addNewOrder.isVisible()) {
            assertThat(addNewOrder).isVisible();
        } else {
            assertThat(page.getByRole(BUTTON, new Page.GetByRoleOptions().setName("add").setExact(true))).isVisible();
        }
        assertThat(ordersHeading).isVisible();
        assertThat(table).containsText(Texts.get(locale, "id"));
        assertThat(table).containsText(Texts.get(locale, "reference"));
        assertThat(table).containsText(Texts.get(locale, "customer"));
        assertThat(table).containsText(Texts.get(locale, "total"));
        assertThat(table).containsText(Texts.get(locale, "status"));
        return this;
    }

    public List<OrderSummary> readOrdersById(String... ids) {
        return List.of(ids).stream().map(this::readOrderById).toList();
    }

    public OrderSummary readOrderById(String id) {
        filterById(id);
        Locator row = rowById(id);
        assertThat(row).isVisible();
        return new OrderSummary(
                cellText(row, "column-id_order"),
                cellText(row, "column-reference"),
                cellText(row, "column-customer"),
                cellText(row, "column-total_paid_tax_incl"),
                cellText(row, "column-osname"));
    }

    public OrdersPage filterById(String id) {
        AllureArtifacts.screenshot(page, "Filtering orders by ID: " + id);
        idFilter.fill(id);
        applySearch();
        return this;
    }

    public OrdersPage filterByStatus(String status) {
        AllureArtifacts.screenshot(page, "Filtering orders by status: " + status);
        statusFilter.selectOption(new SelectOption().setLabel(status));
        applySearch();
        return this;
    }

    public OrdersPage clearFilters() {
        AllureArtifacts.screenshot(page, "Resetting order filters");
        if (resetButton.count() == 0 || !resetButton.isVisible()) {
            return this;
        }
        page.waitForResponse(this::isOrdersDocument, resetButton::click);
        table.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        return this;
    }

    public OrdersPage verifyOnlyOrderVisible(String id) {
        assertThat(orderRows()).hasCount(1);
        assertThat(rowById(id)).isVisible();
        return this;
    }

    public OrdersPage verifyOrderVisible(String id) {
        assertThat(rowById(id)).isVisible();
        return this;
    }

    public OrderDetailsPage openOrderById(String id) {
        filterById(id);
        Locator row = rowById(id);
        assertThat(row).isVisible();
        row.locator("a[href*='/sell/orders/" + id + "/view']").click();
        return new OrderDetailsPage(page, locale).verifyLoaded();
    }

    public OrdersPage verifyDemoOrderCount(int expectedCount) {
        assertThat(orderRows()).hasCount(expectedCount);
        return this;
    }

    private void applySearch() {
        page.waitForResponse(this::isOrdersDocument, searchButton::click);
        table.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
    }

    private boolean isOrdersDocument(Response response) {
        return "document".equals(response.request().resourceType()) && response.url().matches(".*/sell/orders/.*");
    }


    private Locator orderRows() {
        return table.locator("tbody tr:not(.empty_row)");
    }

    private Locator rowById(String id) {
        for (Locator row : orderRows().all()) {
            if (id.equals(row.locator("td.column-id_order").innerText().trim())) {
                return row;
            }
        }
        throw new AssertionError("Order with ID " + id + " is not displayed");
    }

    private String cellText(Locator row, String columnClass) {
        return row.locator("td." + columnClass).innerText().trim();
    }

    public record OrderSummary(String id, String reference, String customer, String total, String status) {
    }
}
