package com.prestashop.test.pages.backoffice.customers;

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

public class AddressesPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator addAddressAction;
    private final Locator floatingActionsButton;
    private final Locator floatingActionsMenu;
    private final Locator helpLink;
    private final Locator addressesListHeading;
    private final Locator settingsButton;
    private final Locator bulkActionsButton;
    private final Locator table;
    private final Locator searchButton;
    private final Locator paginationBlock;
    private final Locator itemsPerPageControl;

    public AddressesPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "addresses")).setLevel(1));
        addAddressAction = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "addNewAddress")));
        floatingActionsButton = page.locator("div.btn-floating > button");
        floatingActionsMenu = page.locator("div.btn-floating-container");
        helpLink = page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "help")).setExact(true));
        addressesListHeading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "addresses")).setLevel(3));
        settingsButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "settings")));
        bulkActionsButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "bulkActions")));
        table = page.getByRole(TABLE);
        searchButton = table.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(this.locale, "backofficeSearch")));
        paginationBlock = page.locator(".pagination-block");
        itemsPerPageControl = page.locator("#paginator_select_page_limit");
    }

    @Override
    public AddressesPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(heading).isVisible();
        return this;
    }

    public AddressesPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking addresses page structure");
        assertThat(heading).isVisible();
        verifyPageActions();
        assertThat(addressesListHeading).isVisible();
        assertThat(settingsButton).isVisible();
        assertThat(bulkActionsButton).isVisible();
        assertThat(bulkActionsButton).isDisabled();
        assertThat(table).isVisible();
        verifyColumn("id");
        verifyColumn("firstName");
        verifyColumn("lastName");
        verifyColumn("address");
        verifyColumn("postalCode");
        verifyColumn("city");
        verifyColumn("country");
        verifyColumn("actions");
        assertThat(searchButton).isVisible();
        if (paginationBlock.isVisible()) {
            assertThat(itemsPerPageControl).isVisible();
        }
        return this;
    }

    public CustomerAddressFormPage openNewAddress() {
        AllureArtifacts.screenshot(page, "Opening new address form");
        if (page.viewportSize() == null || page.viewportSize().width >= BasePage.BOOTSTRAP_MD) {
            addAddressAction.click();
        } else {
            floatingActionsButton.click();
            assertThat(floatingActionsMenu).containsClass("show");
            addAddressAction.click();
        }
        return new CustomerAddressFormPage(page, locale).verifyLoaded();
    }

    private void verifyPageActions() {
        if (page.viewportSize() == null || page.viewportSize().width >= BasePage.BOOTSTRAP_MD) {
            assertThat(addAddressAction).isVisible();
            assertThat(helpLink).isVisible();
        } else {
            AllureArtifacts.screenshot(page, "Opening floating Addresses actions");
            floatingActionsButton.click();
            assertThat(floatingActionsMenu).containsClass("show");
            assertThat(addAddressAction).isVisible();
            assertThat(helpLink).isVisible();
            AllureArtifacts.screenshot(page, "Closing floating Addresses actions");
            floatingActionsButton.click();
            floatingActionsMenu.waitFor(new Locator.WaitForOptions().setState(com.microsoft.playwright.options.WaitForSelectorState.HIDDEN));
        }
    }

    private void verifyColumn(String textKey) {
        assertThat(table.getByRole(COLUMNHEADER, new Locator.GetByRoleOptions().setName(Texts.get(locale, textKey)).setExact(true))).isVisible();
    }
}
