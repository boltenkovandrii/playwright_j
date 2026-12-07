package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.components.BackofficeTabs;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.TABLE;
import static java.util.regex.Pattern.compile;

public class CountriesPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator table;
    private final BackofficeTabs tabs;

    public CountriesPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "countries")).setLevel(1));
        table = page.getByRole(TABLE);
        tabs = new BackofficeTabs(page, this.locale);
    }

    @Override
    public CountriesPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*controller=AdminCountries.*"));
        assertThat(heading).isVisible();
        return this;
    }

    public CountriesPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking countries list structure");
        assertThat(heading).isVisible();
        // Legacy page: the add action is only rendered on tablet-wide viewports (see verifyLegacyAddNewAction).
        verifyLegacyAddNewAction("Add new country");
        assertThat(table).isVisible();
        return this;
    }

    public StatesPage openStates() {
        tabs.openTab("states");
        return new StatesPage(page, locale).verifyLoaded();
    }
}
