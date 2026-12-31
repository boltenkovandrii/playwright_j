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
import static com.microsoft.playwright.options.AriaRole.RADIO;
import static com.microsoft.playwright.options.AriaRole.TABLE;
import static java.util.regex.Pattern.CASE_INSENSITIVE;
import static java.util.regex.Pattern.compile;

public class MerchandiseReturnsPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator table;
    private final Locator emptyState;
    private final Locator optionsHeading;
    private final Locator enableReturnsLabel;
    private final Locator enableReturnsYes;
    private final Locator enableReturnsNo;
    private final Locator timeLimitLabel;
    private final Locator timeLimit;
    private final Locator returnsPrefixLabel;
    private final Locator returnsPrefix;
    private final Locator saveButton;
    private final Locator addAction;

    public MerchandiseReturnsPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "merchandiseReturns")).setLevel(1));
        table = page.getByRole(TABLE);
        emptyState = table.locator("tbody td[colspan]");
        optionsHeading = page.getByText(Texts.get(this.locale, "merchandiseReturnOptions"), new Page.GetByTextOptions().setExact(true));
        enableReturnsLabel = page.getByText(Texts.get(this.locale, "enableReturns"), new Page.GetByTextOptions().setExact(true));
        enableReturnsYes = page.getByRole(RADIO, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "yes")).setExact(true));
        enableReturnsNo = page.getByRole(RADIO, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "no")).setExact(true));
        timeLimitLabel = page.getByText(Texts.get(this.locale, "timeLimitOfValidity"), new Page.GetByTextOptions().setExact(true));
        timeLimit = page.locator("input[name='PS_ORDER_RETURN_NB_DAYS']");
        returnsPrefixLabel = page.getByText(Texts.get(this.locale, "returnsPrefix"), new Page.GetByTextOptions().setExact(true));
        returnsPrefix = page.locator("input[name^='PS_RETURN_PREFIX_']:visible");
        saveButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "save")).setExact(true));
        addAction = page.getByRole(LINK, new Page.GetByRoleOptions().setName(compile("^add(?:\\s.*)?$", CASE_INSENSITIVE)));
    }

    @Override
    public MerchandiseReturnsPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(heading).isVisible();
        return this;
    }

    public MerchandiseReturnsPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking merchandise returns page structure");
        assertThat(heading).isVisible();
        assertThat(table).isVisible();
        if (page.viewportSize() == null || page.viewportSize().width >= BasePage.BOOTSTRAP_MD) {
            verifyColumn("id");
            verifyColumn("orderId");
            verifyColumn("status");
            verifyColumn("dateIssued");
        }
        if (table.locator("tbody tr").count() == 0 || emptyState.count() > 0) {
            assertThat(emptyState).isVisible();
        }
        assertThat(optionsHeading).isVisible();
        assertThat(enableReturnsLabel).isVisible();
        assertThat(enableReturnsYes).isVisible();
        assertThat(enableReturnsNo).isVisible();
        assertThat(timeLimitLabel).isVisible();
        assertThat(timeLimit).isVisible();
        assertThat(returnsPrefixLabel).isVisible();
        assertThat(returnsPrefix).isVisible();
        assertThat(saveButton).isVisible();
        assertThat(addAction).hasCount(0);
        return this;
    }

    private void verifyColumn(String textKey) {
        assertThat(table.getByRole(COLUMNHEADER, new Locator.GetByRoleOptions().setName(Texts.get(locale, textKey)).setExact(true))).isVisible();
    }
}
