package com.prestashop.test.pages.backoffice.customerservice;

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

public class OrderMessageFormPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator orderMessagesSection;
    private final Locator nameLabel;
    private final Locator nameField;
    private final Locator messageLabel;
    private final Locator messageField;
    private final Locator cancelLink;
    private final Locator saveButton;

    public OrderMessageFormPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "addNewAction")).setLevel(1));
        orderMessagesSection = page.getByRole(HEADING).filter(new Locator.FilterOptions().setHasText(Texts.get(this.locale, "orderMessagesHeading")));
        nameLabel = page.getByText("* " + Texts.get(this.locale, "name"), new Page.GetByTextOptions().setExact(true));
        nameField = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "name")));
        messageLabel = page.getByText("* " + Texts.get(this.locale, "orderMessage"), new Page.GetByTextOptions().setExact(true));
        messageField = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "orderMessage")));
        cancelLink = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "cancel")).setExact(true));
        saveButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "save")).setExact(true));
    }

    @Override
    public OrderMessageFormPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(heading).isVisible();
        return this;
    }

    public OrderMessageFormPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking new order message form structure");
        assertThat(heading).isVisible();
        assertThat(orderMessagesSection).isVisible();
        assertThat(nameLabel).containsText("*");
        assertThat(nameField).isVisible();
        assertThat(messageLabel).containsText("*");
        assertThat(messageField).isVisible();
        assertThat(cancelLink).isVisible();
        assertThat(saveButton).isVisible();
        return this;
    }
}
