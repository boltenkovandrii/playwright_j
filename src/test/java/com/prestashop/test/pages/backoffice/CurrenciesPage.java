package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.components.BackofficeTabs;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.CELL;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.TABLE;
import static java.util.regex.Pattern.compile;

public class CurrenciesPage extends BaseBackofficePage {

    private static final String EURO_CURRENCY = "Euro";

    private final Locator heading;
    private final Locator table;
    private final Locator euroCurrency;
    private final BackofficeTabs tabs;

    public CurrenciesPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "currencies")).setLevel(1));
        table = page.getByRole(TABLE);
        euroCurrency = table.getByRole(CELL, new Locator.GetByRoleOptions().setName(EURO_CURRENCY).setExact(true));
        tabs = new BackofficeTabs(page, this.locale);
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
        verifyAddNewAction("Add new currency");
        assertThat(table).isVisible();
        assertThat(euroCurrency).isVisible();
        return this;
    }

    public GeolocationPage openGeolocation() {
        tabs.openTab("geolocation");
        return new GeolocationPage(page, locale).verifyLoaded();
    }
}
