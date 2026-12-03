package com.prestashop.test.pages.storefront;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;
import com.prestashop.test.base.AllureArtifacts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.HEADING;

public class ContactUsPage extends BaseStorefrontPage {

    private static final String CUSTOMER_SERVICE_SUBJECT = "Customer service";
    private static final String SUCCESS_MESSAGE = "Your message has been successfully sent to our team.";

    private final Locator heading;
    private final Locator subject;
    private final Locator email;
    private final Locator message;
    private final Locator sendButton;
    private final Locator successAlert;

    public ContactUsPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName("Contact us").setLevel(3));
        subject = page.getByTestId("id_contact");
        email = page.getByTestId("email");
        message = page.getByTestId("contactform-message");
        sendButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName("Send"));
        successAlert = page.locator(".alert-success").filter(new Locator.FilterOptions().setHasText(SUCCESS_MESSAGE));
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
        subject.selectOption(new SelectOption().setLabel(CUSTOMER_SERVICE_SUBJECT));
        email.fill(emailAddress);
        message.fill(text);
        sendButton.click();
        return this;
    }

    public ContactUsPage verifySuccessMessage() {
        assertThat(successAlert).isVisible();
        assertThat(successAlert).containsText(SUCCESS_MESSAGE);
        return this;
    }
}
