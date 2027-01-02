package com.prestashop.test.pages.backoffice.customerservice;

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
import static com.microsoft.playwright.options.AriaRole.ROW;
import static java.util.regex.Pattern.CASE_INSENSITIVE;
import static java.util.regex.Pattern.compile;

public class CustomerServicePage extends BaseBackofficePage {

    private static final String WEBMASTER = "Webmaster";
    private static final String CUSTOMER_SERVICE = "customerService";
    private static final String NO_NEW_MESSAGES = "noNewMessages";
    private static final String SETTINGS_UPDATED = "settingsUpdated";

    private final String locale;
    private final Locator heading;
    private final Locator pendingSummary;
    private final Locator totalThreadsSummary;
    private final Locator employeeMessagesSummary;
    private final Locator unreadThreadsSummary;
    private final Locator closedThreadsSummary;
    private final Locator statistics;
    private final Locator contacts;
    private final Locator threadTable;
    private final Locator threadEmptyState;
    private final Locator threadSearchButton;
    private final Locator threadFilterRow;
    private final Locator addAction;
    private final Locator contactFieldset;
    private final Locator serviceFieldset;
    private final Locator defaultMessage;
    private final Locator imapPort;
    private final Locator successAlert;

    public CustomerServicePage(Page page, String locale) {
        super(page, locale);
        this.locale = locale == null ? "en" : locale;
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, CUSTOMER_SERVICE)).setLevel(1));
        pendingSummary = page.getByText(Texts.get(this.locale, "customerServicePending"));
        totalThreadsSummary = page.getByText(Texts.get(this.locale, "customerServiceTotalThreads"));
        employeeMessagesSummary = page.getByText(Texts.get(this.locale, "customerServiceEmployeeMessages"));
        unreadThreadsSummary = page.getByText(Texts.get(this.locale, "customerServiceUnreadThreads"));
        closedThreadsSummary = page.getByText(Texts.get(this.locale, "customerServiceClosedThreads"));
        statistics = page.getByText(Texts.get(this.locale, "customerServiceStatistics"), new Page.GetByTextOptions().setExact(true));
        contacts = page.getByTestId("CustomerThreadContacts");
        threadTable = page.getByTestId("table-customer_thread");
        threadEmptyState = threadTable.locator("tbody td[colspan]");
        threadSearchButton = threadTable.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "backofficeSearch")));
        threadFilterRow = threadTable.locator("thead tr").filter(new Locator.FilterOptions().setHasText(Texts.get(this.locale, "backofficeSearch")));
        addAction = page.getByRole(LINK, new Page.GetByRoleOptions().setName(compile("^add(?:\\s.*)?$", CASE_INSENSITIVE)));
        contactFieldset = page.getByTestId("customer_thread_fieldset_contact");
        serviceFieldset = page.getByTestId("customer_thread_fieldset_general");
        defaultMessage = contactFieldset.locator("textarea:visible");
        imapPort = page.getByTestId("conf_id_PS_SAV_IMAP_PORT").locator("input");
        successAlert = page.locator(".alert-success").filter(new Locator.FilterOptions().setHasText(Texts.get(this.locale, SETTINGS_UPDATED)));
    }

    @Override
    public CustomerServicePage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*controller=AdminCustomerThreads.*"));
        assertThat(heading).isVisible();
        return this;
    }

    public CustomerServicePage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking customer service page structure");
        assertThat(heading).isVisible();
        assertThat(pendingSummary).isVisible();
        assertThat(totalThreadsSummary).isVisible();
        assertThat(employeeMessagesSummary).isVisible();
        assertThat(unreadThreadsSummary).isVisible();
        assertThat(closedThreadsSummary).isVisible();
        assertThat(statistics).isVisible();
        assertThat(contacts).isVisible();
        assertThat(group(WEBMASTER)).isVisible();
        assertThat(group(Texts.get(locale, CUSTOMER_SERVICE))).isVisible();
        assertThat(threadTable).isVisible();
        verifyThreadTableStructure();
        assertThat(contactFieldset).isVisible();
        assertThat(serviceFieldset).isVisible();
        assertThat(defaultMessage).isVisible();
        assertThat(imapPort).isVisible();
        return this;
    }

    private void verifyThreadTableStructure() {
        if (page.viewportSize() == null || page.viewportSize().width >= BasePage.BOOTSTRAP_MD) {
            verifyThreadColumn("id");
            verifyThreadColumn("customer");
            verifyThreadColumn("email");
            verifyThreadColumn("type");
            verifyThreadColumn("threadLanguage");
            verifyThreadColumn("status");
            verifyThreadColumn("employee");
            verifyThreadColumn("messages");
            verifyThreadColumn("threadPrivate");
            verifyThreadColumn("lastMessage");
        }
        if (threadEmptyState.count() > 0) {
            assertThat(threadEmptyState).isVisible();
        } else {
            // If there is more than one row, the filter row and search button should be visible.
            if (threadTable.locator("tbody tr").count() > 1) {
                assertThat(threadFilterRow).isVisible();
                assertThat(threadSearchButton).isVisible();
            }
            for (Locator row : threadTable.locator("tbody tr").all()) {
                assertThat(row.getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(locale, "view")))).isVisible();
            }
        }
        assertThat(addAction).hasCount(0);
    }

    private void verifyThreadColumn(String textKey) {
        assertThat(threadTable.getByRole(COLUMNHEADER, new Locator.GetByRoleOptions()
                .setName(compile("^" + Texts.get(locale, textKey) + ".*")))).isVisible();
    }

    public CustomerServicePage verifyNoNewMessages(String groupName) {
        assertThat(group(groupName).locator("span.message-mail")).hasText(Texts.get(locale, NO_NEW_MESSAGES));
        return this;
    }

    public CustomerServicePage verifyNewMessages(String groupName) {
        // Kind of ugly way to handle the pluralization of "message". But works for en and nl. So leave it as is so far.
        assertThat(group(groupName).getByRole(LINK, new Locator.GetByRoleOptions()
                .setName(compile("\\d+\\s*" + Texts.get(locale, "newMessages") + "s?")))).isVisible();
        return this;
    }

    public CustomerServicePage verifyThreadListed(String email, String type) {
        assertThat(threadRow(email)).isVisible();
        assertThat(threadRow(email)).containsText(type);
        return this;
    }

    public CustomerThreadPage openThread(String email) {
        AllureArtifacts.screenshot(page, "Opening customer thread for " + email);
        // Clicking the row center is unreliable on tablet widths: the responsive table header
        // overlaps the row. The row's explicit "View" action is always reachable.
        threadRow(email).getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(locale, "view"))).click();
        return new CustomerThreadPage(page, locale).verifyLoaded();
    }

    public String getDefaultMessage() {
        return defaultMessage.inputValue();
    }

    public CustomerServicePage setDefaultMessage(String value) {
        AllureArtifacts.screenshot(page, "Updating default reply message");
        defaultMessage.fill(value);
        return this;
    }

    public CustomerServicePage saveContactOptions() {
        AllureArtifacts.screenshot(page, "Saving contact options");
        saveButton(contactFieldset).click();
        return this;
    }

    public String getImapPort() {
        return imapPort.inputValue();
    }

    public CustomerServicePage setImapPort(String value) {
        AllureArtifacts.screenshot(page, "Updating IMAP port");
        imapPort.fill(value);
        return this;
    }

    public CustomerServicePage saveServiceOptions() {
        AllureArtifacts.screenshot(page, "Saving customer service options");
        saveButton(serviceFieldset).click();
        return this;
    }

    public CustomerServicePage verifySuccessConfirmation() {
        assertThat(successAlert).isVisible();
        assertThat(successAlert).containsText(Texts.get(locale, SETTINGS_UPDATED));
        return this;
    }

    private Locator group(String name) {
        return contacts.locator(".panel").filter(new Locator.FilterOptions().setHasText(name));
    }

    private Locator threadRow(String email) {
        return threadTable.getByRole(ROW).filter(new Locator.FilterOptions().setHasText(email));
    }

    private Locator saveButton(Locator fieldset) {
        return fieldset.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(locale, "save")));
    }
}
