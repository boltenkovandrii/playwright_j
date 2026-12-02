package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.components.BackofficeMenu;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.COMBOBOX;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.RADIO;
import static com.microsoft.playwright.options.AriaRole.TEXTBOX;
import static java.util.regex.Pattern.compile;

public class AdvancedParametersEmailPage extends BaseBackofficePage {

    private final String locale;
    private final Locator heading;
    private final Locator sendEmailsTo;
    private final Locator mailMethod;
    private final Locator logEmails;
    private final Locator saveButton;
    private final Locator testEmailHeading;
    private final Locator testEmailInput;
    private final Locator sendTestEmailButton;

    public AdvancedParametersEmailPage(Page page, String locale) {
        super(page, locale);
        this.locale = locale == null ? "en" : locale;
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "email")).setLevel(1));
        sendEmailsTo = page.getByRole(COMBOBOX, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "sendEmailsTo")));
        mailMethod = page.getByRole(RADIO, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "mailMethodSendmail")));
        logEmails = page.getByText(Texts.get(this.locale, "logEmails"));
        saveButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "save")));
        testEmailHeading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "testEmailConfiguration")).setLevel(3));
        testEmailInput = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "sendTestEmailTo")));
        sendTestEmailButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "sendTestEmail")));
    }

    @Override
    public AdvancedParametersEmailPage open() {
        new DashboardPage(page, locale).open();
        new BackofficeMenu(page, locale).openAdvancedEmail();
        return verifyLoaded();
    }

    @Override
    public AdvancedParametersEmailPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/configure/advanced/emails/.*"));
        assertThat(heading).isVisible();
        return this;
    }

    public AdvancedParametersEmailPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking e-mail configuration");
        assertThat(sendEmailsTo).isVisible();
        assertThat(mailMethod).isVisible();
        assertThat(logEmails).isVisible();
        assertThat(saveButton).isVisible();
        assertThat(testEmailHeading).isVisible();
        assertThat(testEmailInput).isVisible();
        assertThat(sendTestEmailButton).isVisible();
        return this;
    }
}
