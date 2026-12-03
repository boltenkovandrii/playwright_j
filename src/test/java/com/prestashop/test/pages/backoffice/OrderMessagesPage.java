package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.components.BackofficeMenu;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static java.util.regex.Pattern.compile;

public class OrderMessagesPage extends BaseBackofficePage {

    private final String locale;
    private final Locator heading;
    private final Locator listHeading;
    private final Locator addNewLink;
    private final Locator floatingMenuButton;

    public OrderMessagesPage(Page page, String locale) {
        super(page, locale);
        this.locale = locale == null ? "en" : locale;
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName("Order Messages").setLevel(1));
        listHeading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(compile("Order messages.*")).setLevel(3));
        addNewLink = page.getByRole(LINK, new Page.GetByRoleOptions().setName("Add new order message"));
        floatingMenuButton = page.locator(".btn-floating").getByRole(BUTTON);
    }

    @Override
    public OrderMessagesPage open() {
        new DashboardPage(page, locale).open();
        new BackofficeMenu(page, locale).openOrderMessages();
        return verifyLoaded();
    }

    @Override
    public OrderMessagesPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/sell/customer-service/order-messages/.*"));
        assertThat(heading).isVisible();
        return this;
    }

    public OrderMessagesPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking order messages page structure");
        assertThat(listHeading).isVisible();
        // On narrow profiles the toolbar action is collapsed into a floating action menu.
        if (!addNewLink.isVisible()) {
            floatingMenuButton.click();
        }
        assertThat(addNewLink).isVisible();
        return this;
    }
}
