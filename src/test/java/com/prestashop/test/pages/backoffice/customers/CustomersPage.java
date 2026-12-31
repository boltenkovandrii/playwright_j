package com.prestashop.test.pages.backoffice.customers;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.options.SelectOption;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.BasePage;
import com.prestashop.test.pages.backoffice.BaseBackofficePage;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.COLUMNHEADER;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.microsoft.playwright.options.AriaRole.TEXTBOX;
import static com.microsoft.playwright.options.WaitForSelectorState.VISIBLE;
import static com.microsoft.playwright.options.WaitForSelectorState.HIDDEN;

public class CustomersPage extends BaseBackofficePage {

    private static final String EMPTY_VALUE = "--"; // The back office grid uses this value to represent an empty field.
    private static final int REDIRECT_STATUS_MIN = 300;
    private static final int REDIRECT_STATUS_MAX = 399;
    // The grid script disables the Search button on page initialisation; slower CI runs can take longer to get there.
    private static final long GRID_SETTLE_TIMEOUT = 15000L;
    private static final DateTimeFormatter GRID_DATE = DateTimeFormatter.ofPattern("M/d/yyyy");
    private static final DateTimeFormatter FILTER_DATE = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private final Locator heading;
    private final Locator table;
    private final Locator addNewCustomerAction;
    private final Locator floatingActionsButton;
    private final Locator floatingActionsMenu;
    private final Locator helpLink;
    private final Locator administrationInfo;
    private final Locator learnMoreLink;
    private final Locator customersWidget;
    private final Locator averageAgeWidget;
    private final Locator ordersWidget;
    private final Locator newsletterRegistrationsWidget;
    private final Locator kpiRefreshButton;
    private final Locator customersListHeading;
    private final Locator settingsButton;
    private final Locator bulkActionsButton;
    private final Locator idFilter;
    private final Locator socialTitleFilter;
    private final Locator firstNameFilter;
    private final Locator lastNameFilter;
    private final Locator emailFilter;
    private final Locator groupFilter;
    private final Locator activeFilter;
    private final Locator newsletterFilter;
    private final Locator optInFilter;
    private final Locator registrationFromFilter;
    private final Locator registrationToFilter;
    private final Locator searchButton;
    private final Locator resetButton;
    private final Locator paginationBlock;
    private final Locator itemsPerPageControl;
    private final Locator itemsPerPageLabel;

    public CustomersPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "manageCustomers")).setLevel(1));
        table = page.getByTestId("customer_grid_table");
        addNewCustomerAction = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "addNewCustomer")));
        floatingActionsButton = page.locator("div.btn-floating > button");
        floatingActionsMenu = page.locator("div.btn-floating-container");
        helpLink = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "help")).setExact(true));
        administrationInfo = page.getByText(Texts.get(this.locale, "administrateYourCustomers"), new Page.GetByTextOptions().setExact(true));
        learnMoreLink = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "learnMore")).setExact(true));
        customersWidget = page.locator("#box-gender");
        averageAgeWidget = page.locator("#box-age");
        ordersWidget = page.locator("#box-orders");
        newsletterRegistrationsWidget = page.getByText(Texts.get(this.locale, "newsletterRegistrations"), new Page.GetByTextOptions().setExact(true));
        kpiRefreshButton = page.locator(".kpi-refresh button");
        customersListHeading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "manageCustomers")).setLevel(3));
        settingsButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "settings")));
        bulkActionsButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "bulkActions")));
        idFilter = page.locator("#customer_id_customer");
        socialTitleFilter = page.locator("#customer_social_title");
        firstNameFilter = page.locator("#customer_firstname");
        lastNameFilter = page.locator("#customer_lastname");
        emailFilter = page.locator("#customer_email");
        groupFilter = page.locator("#customer_default_group");
        activeFilter = page.locator("#customer_active");
        newsletterFilter = page.locator("#customer_newsletter");
        optInFilter = page.locator("#customer_optin");
        registrationFromFilter = page.locator("#customer_date_add_from");
        registrationToFilter = page.locator("#customer_date_add_to");
        searchButton = table.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "backofficeSearch")));
        resetButton = table.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "reset")));
        paginationBlock = page.locator(".pagination-block");
        itemsPerPageControl = page.locator("#paginator_select_page_limit");
        itemsPerPageLabel = page.locator("label[for='paginator_select_page_limit']");
    }

    @Override
    public CustomersPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(heading).isVisible();
        assertThat(table).isVisible();
        return this;
    }

    public CustomersPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking customers list structure");
        assertThat(heading).isVisible();
        verifyPageActions();
        assertThat(administrationInfo).isVisible();
        assertThat(learnMoreLink).isVisible();
        assertThat(customersWidget).containsText(Texts.get(locale, "customers"));
        assertThat(averageAgeWidget).containsText(Texts.get(locale, "averageAge"));
        assertThat(ordersWidget).containsText(Texts.get(locale, "ordersPerCustomer"));
        assertThat(newsletterRegistrationsWidget).isVisible();
        assertThat(kpiRefreshButton).isVisible();
        assertThat(customersListHeading).isVisible();
        assertThat(settingsButton).isVisible();
        assertThat(table).isVisible();
        assertThat(bulkActionsButton).isDisabled();
        verifyColumn(Texts.get(locale, "id"));
        verifyColumn(Texts.get(locale, "socialTitle"));
        verifyColumn(Texts.get(locale, "firstName"));
        verifyColumn(Texts.get(locale, "lastName"));
        verifyColumn(Texts.get(locale, "emailAddress"));
        verifyColumn(Texts.get(locale, "group"));
        verifyColumn(Texts.get(locale, "sales"));
        verifyColumn(Texts.get(locale, "enabled"));
        verifyColumn(Texts.get(locale, "newsletter"));
        verifyColumn(Texts.get(locale, "partnerOffers"));
        verifyColumn(Texts.get(locale, "registrationDate"));
        verifyColumn(Texts.get(locale, "lastVisit"));
        verifyColumn(Texts.get(locale, "actions"));
        assertThat(idFilter).isVisible();
        assertThat(socialTitleFilter).isVisible();
        assertThat(firstNameFilter).isVisible();
        assertThat(lastNameFilter).isVisible();
        assertThat(emailFilter).isVisible();
        assertThat(groupFilter).isVisible();
        assertThat(activeFilter).isVisible();
        assertThat(newsletterFilter).isVisible();
        assertThat(optInFilter).isVisible();
        assertThat(registrationFromFilter).isVisible();
        assertThat(registrationToFilter).isVisible();
        assertThat(searchButton).isVisible();
        if (paginationBlock.isVisible()) {
            assertThat(itemsPerPageControl).isVisible();
            assertThat(itemsPerPageLabel).containsText(Texts.get(locale, "itemsPerPage"));
        }
        return this;
    }

    private void verifyPageActions() {
        if (page.viewportSize() == null || page.viewportSize().width >= BasePage.BOOTSTRAP_MD) {
            assertThat(addNewCustomerAction).isVisible();
            assertThat(helpLink).isVisible();
        } else {
            AllureArtifacts.screenshot(page, "Opening floating Customers actions");
            floatingActionsButton.click();
            assertThat(floatingActionsMenu).containsClass("show");
            assertThat(addNewCustomerAction).isVisible();
            assertThat(helpLink).isVisible();
            AllureArtifacts.screenshot(page, "Closing floating Customers actions");
            floatingActionsButton.click();
            floatingActionsMenu.waitFor(new Locator.WaitForOptions().setState(HIDDEN));
        }
    }

    public CustomerSummary readCustomerById(String id) {
        AllureArtifacts.screenshot(page, "Reading customer with ID: " + id);
        filterById(id);
        assertThat(customerRows()).hasCount(1);
        return readRow(customerRows());
    }

    public CustomersPage filterById(String id) {
        AllureArtifacts.screenshot(page, "Filtering customers by ID: " + id);
        idFilter.fill(id);
        return applySearch();
    }

    public CustomersPage addSocialTitleFilter(String title) {
        if (EMPTY_VALUE.equals(title)) {
            return this;
        }
        AllureArtifacts.screenshot(page, "Filtering customers by social title: " + title);
        socialTitleFilter.selectOption(new SelectOption().setLabel(title));
        return applySearch();
    }

    public CustomersPage addFirstNameFilter(String firstName) {
        AllureArtifacts.screenshot(page, "Filtering customers by first name: " + firstName);
        firstNameFilter.fill(firstName);
        return applySearch();
    }

    public CustomersPage addLastNameFilter(String lastName) {
        AllureArtifacts.screenshot(page, "Filtering customers by last name: " + lastName);
        lastNameFilter.fill(lastName);
        return applySearch();
    }

    public CustomersPage addEmailFilter(String email) {
        AllureArtifacts.screenshot(page, "Filtering customers by email: " + email);
        emailFilter.fill(email);
        return applySearch();
    }

    public CustomersPage addGroupFilter(String group) {
        if (EMPTY_VALUE.equals(group)) {
            return this;
        }
        AllureArtifacts.screenshot(page, "Filtering customers by group: " + group);
        groupFilter.selectOption(new SelectOption().setLabel(group));
        return applySearch();
    }

    public CustomersPage addEnabledFilter(boolean enabled) {
        AllureArtifacts.screenshot(page, "Filtering customers by enabled state: " + enabled);
        activeFilter.selectOption(new SelectOption().setLabel(enabled ? "Yes" : "No"));
        return applySearch();
    }

    public CustomersPage addNewsletterFilter(boolean newsletter) {
        AllureArtifacts.screenshot(page, "Filtering customers by newsletter state: " + newsletter);
        newsletterFilter.selectOption(new SelectOption().setLabel(newsletter ? "Yes" : "No"));
        return applySearch();
    }

    public CustomersPage addOptInFilter(boolean optIn) {
        AllureArtifacts.screenshot(page, "Filtering customers by partner offers state: " + optIn);
        optInFilter.selectOption(new SelectOption().setLabel(optIn ? "Yes" : "No"));
        return applySearch();
    }

    public CustomersPage addRegistrationDateFilter(String isoDate) {
        AllureArtifacts.screenshot(page, "Filtering customers by registration date: " + isoDate);
        fillDate(registrationFromFilter, isoDate);
        fillDate(registrationToFilter, isoDate);
        return applySearch();
    }

    public CustomersPage filterByEmail(String email) {
        AllureArtifacts.screenshot(page, "Filtering customers by email: " + email);
        emailFilter.fill(email);
        return applySearch();
    }

    public CustomersPage resetFilters() {
        AllureArtifacts.screenshot(page, "Resetting customer filters");
        if (!resetButton.isVisible()) {
            return this;
        }
        // tooltip from 'edit' button can cover the reset button and prevent clicking it, so we hover over the search button to hide the tooltip.
        searchButton.hover();
        page.waitForResponse(this::isCustomersDocument, resetButton::click);
        page.waitForLoadState();
        table.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        awaitGridSettled();
        return this;
    }

    public CustomersPage verifyRowCount(int expected) {
        assertThat(customerRows()).hasCount(expected);
        return this;
    }

    public CustomersPage verifyRowVisible(String email) {
        assertThat(findCustomerAcrossPages(email)).isVisible();
        return this;
    }

    public CustomersPage verifyCustomerNotVisible(String email) {
        assertThat(findCustomerAcrossPages(email)).hasCount(0);
        return this;
    }

    public CustomersPage verifyCustomerDeleted(String email) {
        filterByEmail(email);
        assertThat(customerRows()).hasCount(0);
        return this;
    }

    public CustomersPage verifySuccessAlert(String message) {
        Locator alert = page.locator("div[role='alert'].alert-success").filter(new Locator.FilterOptions().setHasText(message));
        assertThat(alert).isVisible();
        assertThat(alert).containsText(message);
        return this;
    }

    public CustomerFormPage openNewCustomer() {
        AllureArtifacts.screenshot(page, "Opening new customer form");
        if (page.viewportSize() == null || page.viewportSize().width >= BasePage.BOOTSTRAP_MD) {
            addNewCustomerAction.click();
        } else {
            floatingActionsButton.click();
            assertThat(floatingActionsMenu).containsClass("show");
            addNewCustomerAction.click();
        }
        return new CustomerFormPage(page, locale).verifyLoaded();
    }

    public CustomerFormPage openEditForRow(String email) {
        AllureArtifacts.screenshot(page, "Opening customer for editing: " + email);
        resetFilters();
        filterByEmail(email);
        rowByEmail(email).getByRole(LINK, new Locator.GetByRoleOptions().setName("edit").setExact(true)).click();
        return new CustomerFormPage(page, locale).verifyLoaded();
    }

    public boolean deleteCustomerByEmail(String email) {
        resetFilters();
        filterByEmail(email);
        Locator row = rowByEmail(email);
        if (row.count() == 0) {
            return false;
        }
        AllureArtifacts.screenshot(page, "Deleting customer: " + email);
        row.locator(".dropdown-toggle").click();
        row.locator(".js-delete-customer-row-action").click();
        Locator confirmDelete = page.locator("#customer_grid_delete_customers_modal .js-submit-delete-customers");
        confirmDelete.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        confirmDelete.click();
        page.waitForLoadState();
        table.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        return true;
    }

    private CustomersPage applySearch() {
        page.waitForResponse(this::isCustomersDocument, searchButton::click);
        // The filtered grid is a new document: its scripts re-disable the search button until a filter
        // field changes. Waiting for the load state keeps the next filter action on a fully loaded page.
        page.waitForLoadState();
        table.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        awaitGridSettled();
        return this;
    }

    // Filter inputs are wired to the Search button only after the grid script has initialised. Acting on
    // filters before that (while the button is still enabled from the browser default) can produce a click
    // that the grid ignores. A disabled Search button shows that initialisation has completed.
    private void awaitGridSettled() {
        assertThat(searchButton).isDisabled(new LocatorAssertions.IsDisabledOptions().setTimeout(GRID_SETTLE_TIMEOUT));
    }

    private boolean isCustomersDocument(Response response) {
        // Submitting the filter form redirects (302) to the filtered grid, so redirects are not the
        // final document and must not complete the wait before the filtered page has been requested.
        int status = response.status();
        return "document".equals(response.request().resourceType())
                && response.url().contains("/sell/customers/")
                && (status < REDIRECT_STATUS_MIN || status > REDIRECT_STATUS_MAX);
    }

    private void fillDate(Locator input, String isoDate) {
        input.fill("");
        input.fill(isoDate);
    }

    private Locator customerRows() {
        return table.locator("tbody tr:not(.empty_row)");
    }

    private Locator rowByEmail(String email) {
        return customerRows().filter(new Locator.FilterOptions().setHasText(email));
    }

    // We don't expect a huge number of customers, so we can just navigate through the pages to find the customer with the given email.
    private Locator findCustomerAcrossPages(String email) {
        navigateToFirstPage();
        Locator row = rowByEmail(email);
        Locator nextPage = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(locale, "next")).setExact(true));
        while (row.count() == 0 && nextPage.count() > 0) {
            page.waitForResponse(this::isCustomersDocument, nextPage::click);
            page.waitForLoadState();
            table.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        }
        return row;
    }

    private void navigateToFirstPage() {
        Locator pageNumber = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName(Texts.get(locale, "enterPageNumber")).setExact(true));
        if (pageNumber.count() > 0 && !"1".equals(pageNumber.inputValue())) {
            pageNumber.fill("1");
            page.waitForResponse(this::isCustomersDocument, () -> pageNumber.press("Enter"));
            page.waitForLoadState();
            table.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        }
    }

    private void verifyColumn(String name) {
        assertThat(table.getByRole(COLUMNHEADER, new Locator.GetByRoleOptions().setName(name).setExact(true))).isVisible();
    }

    private CustomerSummary readRow(Locator row) {
        return new CustomerSummary(
                cellText(row, "column-id_customer"),
                cellText(row, "column-social_title"),
                cellText(row, "column-firstname"),
                cellText(row, "column-lastname"),
                cellText(row, "column-email"),
                cellText(row, "column-default_group"),
                isToggleOn(row, "column-active"),
                isToggleOn(row, "column-newsletter"),
                isToggleOn(row, "column-optin"),
                toFilterDate(cellText(row, "column-date_add")),
                cellText(row, "column-connect"));
    }

    private String cellText(Locator row, String columnClass) {
        return row.locator("td." + columnClass).innerText().trim();
    }

    private boolean isToggleOn(Locator row, String columnClass) {
        return row.locator("td." + columnClass + " input[value='1']").isChecked();
    }

    private String toFilterDate(String displayedDate) {
        String datePart = displayedDate.split("\\s+")[0];
        return LocalDate.parse(datePart, GRID_DATE).format(FILTER_DATE);
    }

    public record CustomerSummary(String id, String socialTitle, String firstName, String lastName, String email,
                                  String group, boolean enabled, boolean newsletter, boolean optin,
                                  String registrationDate, String lastVisit) {
    }
}
