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
import static com.microsoft.playwright.options.AriaRole.TABLE;
import static com.microsoft.playwright.options.AriaRole.TEXTBOX;
import static java.util.regex.Pattern.compile;

public class CreditSlipsPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator helpLink;
    private final Locator floatingActionsButton;
    private final Locator addNewAction;
    private final Locator listHeading;
    private final Locator settingsButton;
    private final Locator table;
    private final Locator byDateHeading;
    private final Locator dateFrom;
    private final Locator dateTo;
    private final Locator generateByDateButton;
    private final Locator creditSlipOptionsHeading;
    private final Locator creditSlipPrefix;
    private final Locator saveButton;

    public CreditSlipsPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "creditSlips")).setLevel(1));
        helpLink = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "help")).setExact(true));
        floatingActionsButton = page.locator("div.btn-floating button");
        addNewAction = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "addNewAction")));
        listHeading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(compile(".*" + Texts.get(this.locale, "creditSlips") + " \\(.*"))
                .setLevel(3));
        settingsButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "settings")));
        table = page.getByRole(TABLE);
        byDateHeading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "byDate")));
        dateFrom = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "from")));
        dateTo = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "to")));
        generateByDateButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "generatePdfByDate")));
        creditSlipOptionsHeading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "creditSlipOptions")));
        creditSlipPrefix = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName("form_slip_prefix_6 input").setExact(true));
        saveButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "save")).setExact(true));
    }

    @Override
    public CreditSlipsPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/sell/orders/credit-slips/.*"));
        assertThat(heading).isVisible();
        return this;
    }

    public CreditSlipsPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking credit slips page structure");
        assertThat(heading).isVisible();
        verifyResponsiveHelpAction();
        assertThat(addNewAction).hasCount(0);
        assertThat(listHeading).isVisible();
        assertThat(settingsButton).isVisible();
        assertThat(table).isVisible();
        assertThat(byDateHeading).isVisible();
        assertThat(dateFrom).isVisible();
        assertThat(dateTo).isVisible();
        assertThat(generateByDateButton).isVisible();
        assertThat(creditSlipOptionsHeading).isVisible();
        assertThat(creditSlipPrefix).isVisible();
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
