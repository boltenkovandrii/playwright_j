package com.prestashop.test.pages.backoffice.customerservice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.backoffice.BaseBackofficePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static java.util.regex.Pattern.compile;

public class CustomerThreadPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator emailHeading;
    private final Locator replyMessage;
    private final Locator sendButton;
    private final Locator threadMessages;

    public CustomerThreadPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "view")).setLevel(1));
        emailHeading = page.getByRole(HEADING, new Page.GetByRoleOptions().setLevel(2));
        replyMessage = page.getByTestId("reply_message");
        sendButton = page.locator("button[name='submitReply']");
        threadMessages = page.locator("[data-role='thread-messages']");
    }

    @Override
    public CustomerThreadPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*viewcustomer_thread.*"));
        assertThat(heading).isVisible();
        assertThat(replyMessage).isVisible();
        return this;
    }

    public CustomerThreadPage verifyCustomerEmail(String email) {
        assertThat(emailHeading).hasText(email);
        return this;
    }

    public CustomerThreadPage reply(String message) {
        AllureArtifacts.screenshot(page, "Replying to customer thread");
        replyMessage.fill(message);
        sendButton.click();
        return this;
    }

    public CustomerThreadPage verifyReplyRecorded(String message) {
        assertThat(threadMessages.getByText(message)).isVisible();
        return this;
    }
}
