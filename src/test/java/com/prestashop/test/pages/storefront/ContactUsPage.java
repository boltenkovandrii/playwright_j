package com.prestashop.test.pages.storefront;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.HEADING;

public class ContactUsPage extends BaseStorefrontPage {

    private final Locator heading;
    private final Locator subject;
    private final Locator email;
    private final Locator message;
    private final Locator sendButton;
    private final Locator successAlert;

    public ContactUsPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(locale, "contactUs")).setLevel(3));
        subject = page.getByTestId("id_contact");
        email = page.getByTestId("email");
        message = page.getByTestId("contactform-message");
        sendButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(locale, "send")));
        successAlert = page.locator(".alert-success").filter(new Locator.FilterOptions().setHasText(Texts.get(locale, "messageSent")));
    }

    @Override
    public ContactUsPage verifyLoaded() {
        AllureArtifacts.screenshot(page, "Contact us page");
        super.verifyLoaded();
        assertThat(heading).isVisible();
        assertThat(subject).isVisible();
        assertThat(email).isVisible();
        assertThat(message).isVisible();
        assertThat(sendButton).isVisible();
        return this;
    }

    public ContactUsPage submitCustomerServiceMessage(String emailAddress, String text) {
        AllureArtifacts.screenshot(page, "Submitting contact form");
        subject.selectOption(new SelectOption().setLabel(Texts.get(locale, "customerServiceSubject")));
        email.fill(emailAddress);
        message.fill(text);
        sendButton.click();
        return this;
    }

    public ContactUsPage verifySuccessMessage() {
        assertThat(successAlert).isVisible();
        assertThat(successAlert).containsText(Texts.get(locale, "messageSent"));
        return this;
    }
}
