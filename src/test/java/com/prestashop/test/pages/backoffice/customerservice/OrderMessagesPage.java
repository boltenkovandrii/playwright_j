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
import static com.microsoft.playwright.options.AriaRole.TABLE;
import static java.util.regex.Pattern.compile;

public class OrderMessagesPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator listHeading;
    private final Locator addNewLink;
    private final Locator floatingMenuButton;
    private final Locator floatingActionsMenu;
    private final Locator helpLink;
    private final Locator settingsButton;
    private final Locator bulkActionsButton;
    private final Locator table;
    private final Locator searchButton;
    private final Locator filterRow;

    public OrderMessagesPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "orderMessages")).setLevel(1));
        listHeading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(compile("^" + Texts.get(this.locale, "orderMessagesHeading") + " \\(.*\\)$"))
                .setLevel(3));
        addNewLink = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "addNewOrderMessage")));
        floatingMenuButton = page.locator(".btn-floating").getByRole(BUTTON);
        floatingActionsMenu = page.locator(".btn-floating-container");
        helpLink = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "help")).setExact(true));
        settingsButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "settings")));
        bulkActionsButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "bulkActions")));
        table = page.getByRole(TABLE);
        searchButton = table.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "backofficeSearch")));
        filterRow = table.locator("thead tr").filter(new Locator.FilterOptions().setHasText(Texts.get(this.locale, "backofficeSearch")));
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
        assertThat(heading).isVisible();
        assertThat(listHeading).isVisible();
        if (page.viewportSize() == null || page.viewportSize().width >= BasePage.BOOTSTRAP_MD) {
            assertThat(addNewLink).isVisible();
            assertThat(helpLink).isVisible();
        } else {
            floatingMenuButton.click();
            assertThat(floatingActionsMenu).containsClass("show");
            assertThat(addNewLink).isVisible();
            assertThat(helpLink).isVisible();
        }
        assertThat(settingsButton).isVisible();
        assertThat(table).isVisible();
        assertThat(bulkActionsButton).isVisible();
        assertThat(bulkActionsButton).isDisabled();
        verifyColumn("id");
        verifyColumn("name");
        verifyColumn("orderMessage");
        verifyColumn("actions");
        assertThat(filterRow).isVisible();
        assertThat(searchButton).isVisible();
        return this;
    }

    public OrderMessageFormPage openNewOrderMessage() {
        AllureArtifacts.screenshot(page, "Opening new order message form");
        if (page.viewportSize() != null && page.viewportSize().width < BasePage.BOOTSTRAP_MD && !addNewLink.isVisible()) {
            floatingMenuButton.click();
            assertThat(floatingActionsMenu).containsClass("show");
        }
        addNewLink.click();
        return new OrderMessageFormPage(page, locale).verifyLoaded();
    }

    private void verifyColumn(String textKey) {
        assertThat(table.getByRole(COLUMNHEADER, new Locator.GetByRoleOptions().setName(Texts.get(locale, textKey)).setExact(true))).isVisible();
    }
}
