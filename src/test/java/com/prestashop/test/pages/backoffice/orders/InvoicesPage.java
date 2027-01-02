package com.prestashop.test.pages.backoffice.orders;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.backoffice.BaseBackofficePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.COMBOBOX;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.microsoft.playwright.options.AriaRole.SPINBUTTON;
import static com.microsoft.playwright.options.AriaRole.TEXTBOX;
import static java.util.regex.Pattern.compile;

public class InvoicesPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator helpLink;
    private final Locator floatingActionsButton;
    private final Locator addNewAction;
    private final Locator byDateHeading;
    private final Locator dateFrom;
    private final Locator dateTo;
    private final Locator generateByDateButton;
    private final Locator byOrderStatusHeading;
    private final Locator orderStatuses;
    private final Locator generateByStatusButton;
    private final Locator invoiceOptionsHeading;
    private final Locator invoicePrefix;
    private final Locator invoiceNumber;
    private final Locator invoiceModel;
    private final Locator saveButton;

    public InvoicesPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "invoices")).setLevel(1));
        helpLink = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "help")).setExact(true));
        floatingActionsButton = page.locator("div.btn-floating button");
        addNewAction = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "addNewAction")));
        byDateHeading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "byDate")));
        dateFrom = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName("form_date_from input").setExact(true));
        dateTo = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName("form_date_to input").setExact(true));
        generateByDateButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "generatePdfByDate")));
        byOrderStatusHeading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "byOrderStatus")));
        orderStatuses = page.getByText(Texts.get(this.locale, "orderStatuses"), new Page.GetByTextOptions().setExact(true));
        generateByStatusButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "generatePdfByStatus")));
        invoiceOptionsHeading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "invoiceOptions")));
        invoicePrefix = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName("form_invoice_prefix_6 input").setExact(true));
        invoiceNumber = page.getByRole(SPINBUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "invoiceNumber")));
        invoiceModel = page.getByRole(COMBOBOX, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "invoiceModel")));
        saveButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "save")).setExact(true));
    }

    @Override
    public InvoicesPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/sell/orders/invoices/.*"));
        assertThat(heading).isVisible();
        return this;
    }

    public InvoicesPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking invoices page structure");
        assertThat(heading).isVisible();
        verifyResponsiveHelpAction();
        assertThat(addNewAction).hasCount(0);
        assertThat(byDateHeading).isVisible();
        assertThat(dateFrom).isVisible();
        assertThat(dateTo).isVisible();
        assertThat(generateByDateButton).isVisible();
        assertThat(byOrderStatusHeading).isVisible();
        assertThat(orderStatuses).isVisible();
        assertThat(generateByStatusButton).isVisible();
        assertThat(invoiceOptionsHeading).isVisible();
        assertThat(invoicePrefix).isVisible();
        assertThat(invoiceNumber).isVisible();
        assertThat(invoiceModel).isVisible();
        assertThat(saveButton).isVisible();
        return this;
    }

    private void verifyResponsiveHelpAction() {
        if (page.viewportSize() == null || page.viewportSize().width >= BOOTSTRAP_MD) {
            assertThat(helpLink).isVisible();
        } else {
            AllureArtifacts.screenshot(page, "Opening floating Credit Slips Help action");
            floatingActionsButton.click();
            assertThat(helpLink).isVisible();
            AllureArtifacts.screenshot(page, "Closing floating Credit Slips Help action");
            floatingActionsButton.click();
        }
    }
}
