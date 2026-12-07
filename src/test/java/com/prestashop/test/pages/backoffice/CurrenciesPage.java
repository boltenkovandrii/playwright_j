package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.CELL;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.microsoft.playwright.options.AriaRole.TABLE;
import static java.util.regex.Pattern.compile;

public class CurrenciesPage extends LocalizationAbstractPage {

    private static final String EURO_CURRENCY = "Euro";

    private final Locator heading;
    private final Locator addNewCurrency;
    private final Locator floatingAddButton;
    private final Locator table;
    private final Locator euroCurrency;

    public CurrenciesPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "currencies")).setLevel(1));
        addNewCurrency = page.getByRole(LINK, new Page.GetByRoleOptions().setName("Add new currency"));
        floatingAddButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName("add").setExact(true));
        table = page.getByRole(TABLE);
        euroCurrency = table.getByRole(CELL, new Locator.GetByRoleOptions().setName(EURO_CURRENCY).setExact(true));
    }

    @Override
    public CurrenciesPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/improve/international/currencies/.*"));
        assertThat(heading).isVisible();
        return this;
    }

    public CurrenciesPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking currencies list structure");
        assertThat(heading).isVisible();
        verifyAddNewCurrencyAction();
        assertThat(table).isVisible();
        assertThat(euroCurrency).isVisible();
        return this;
    }

    public GeolocationPage openGeolocation() {
        tabs.openTab("geolocation");
        return new GeolocationPage(page, locale).verifyLoaded();
    }

    private void verifyAddNewCurrencyAction() {
        if (addNewCurrency.isVisible()) {
            return;
        }
        AllureArtifacts.screenshot(page, "Opening floating add menu for Add new currency");
        floatingAddButton.dispatchEvent("click");
        assertThat(addNewCurrency).isVisible();
        // The AUT's floating-menu button is the close action; the menu overlay remains in the DOM after it closes.
        floatingAddButton.click();
    }
}
