package com.prestashop.test.pages.backoffice.orders;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.backoffice.BaseBackofficePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.microsoft.playwright.options.AriaRole.TEXTBOX;
import static java.util.regex.Pattern.compile;

public class DeliverySlipsPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator helpLink;
    private final Locator floatingActionsButton;
    private final Locator addNewAction;
    private final Locator printPdfHeading;
    private final Locator dateFrom;
    private final Locator dateTo;
    private final Locator generatePdfButton;
    private final Locator deliverySlipOptionsHeading;
    private final Locator deliveryPrefix;
    private final Locator deliveryNumber;
    private final Locator productImageSetting;
    private final Locator saveButton;

    public DeliverySlipsPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "deliverySlips")).setLevel(1));
        helpLink = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "help")).setExact(true));
        floatingActionsButton = page.locator("div.btn-floating button");
        addNewAction = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "addNewAction")));
        printPdfHeading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "printPdf")));
        dateFrom = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "from")));
        dateTo = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "to")));
        generatePdfButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "generatePdf")));
        deliverySlipOptionsHeading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "deliverySlipOptions")));
        deliveryPrefix = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName("form_prefix_6 input").setExact(true));
        deliveryNumber = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "deliveryNumber")));
        productImageSetting = page.getByText(Texts.get(this.locale, "enableProductImage"));
        saveButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "save")).setExact(true));
    }

    @Override
    public DeliverySlipsPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/sell/orders/delivery-slips/.*"));
        assertThat(heading).isVisible();
        return this;
    }

    public DeliverySlipsPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking delivery slips page structure");
        assertThat(heading).isVisible();
        verifyResponsiveHelpAction();
        assertThat(addNewAction).hasCount(0);
        assertThat(printPdfHeading).isVisible();
        assertThat(dateFrom).isVisible();
        assertThat(dateTo).isVisible();
        assertThat(generatePdfButton).isVisible();
        assertThat(deliverySlipOptionsHeading).isVisible();
        assertThat(deliveryPrefix).isVisible();
        assertThat(deliveryNumber).isVisible();
        assertThat(productImageSetting).isVisible();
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
