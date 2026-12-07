package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.BasePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.TABLE;
import static java.util.regex.Pattern.compile;

public class CountriesPage extends LocationsAbstractPage {

    private final Locator heading;
    private final Locator table;

    public CountriesPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "countries")).setLevel(1));
        table = page.getByRole(TABLE);
    }

    @Override
    public CountriesPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*controller=AdminCountries.*"));
        assertThat(heading).isVisible();
        return this;
    }

    @Override
    public CountriesPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking countries list structure");
        super.checkStructure();
        assertThat(heading).isVisible();
        verifyLegacyAddNewCountryAction();
        assertThat(table).isVisible();
        return this;
    }

    public StatesPage openStates() {
        tabs.openTab("states");
        return new StatesPage(page, locale).verifyLoaded();
    }

    private void verifyLegacyAddNewCountryAction() {
        if (page.viewportSize() != null && page.viewportSize().width < BasePage.TABLET) {
            // The legacy AUT page does not render this action below the tablet breakpoint.
            AllureArtifacts.screenshot(page, "Add action not rendered on narrow viewport: Add new country");
        } else {
            assertThat(page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(locale, "addNewCountry")))).isVisible();
        }
    }
}
