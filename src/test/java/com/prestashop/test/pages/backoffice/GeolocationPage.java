package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.COMBOBOX;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.RADIO;
import static com.microsoft.playwright.options.AriaRole.TABLE;
import static com.microsoft.playwright.options.AriaRole.TEXTBOX;
import static java.util.regex.Pattern.compile;

public class GeolocationPage extends LocalizationAbstractPage {

    private static final int SAVE_ACTIONS = 3;

    private final Locator heading;
    private final Locator geolocationToggle;
    private final Locator restrictedCountriesBehavior;
    private final Locator otherCountriesBehavior;
    private final Locator countriesTable;
    private final Locator whitelist;
    private final Locator saveButtons;

    public GeolocationPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "geolocation")).setLevel(1));
        geolocationToggle = page.getByRole(RADIO, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "yes")).setExact(true));
        restrictedCountriesBehavior = page.getByRole(COMBOBOX, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "geolocationRestrictedCountries")));
        otherCountriesBehavior = page.getByRole(COMBOBOX, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "geolocationOtherCountries")));
        countriesTable = page.getByRole(TABLE);
        whitelist = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "whitelistedIpAddresses")).setExact(true));
        saveButtons = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "save")).setExact(true));
    }

    @Override
    public GeolocationPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/improve/international/geolocation/.*"));
        assertThat(heading).isVisible();
        return this;
    }

    @Override
    public GeolocationPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking geolocation structure");
        super.checkStructure();
        assertThat(heading).isVisible();
        assertThat(sectionHeading(Texts.get(locale, "geolocationByIp"))).isVisible();
        assertThat(sectionHeading(Texts.get(locale, "options"))).isVisible();
        assertThat(sectionHeading(Texts.get(locale, "ipAddressWhitelist"))).isVisible();
        assertThat(geolocationToggle).isVisible();
        assertThat(restrictedCountriesBehavior).isVisible();
        assertThat(otherCountriesBehavior).isVisible();
        assertThat(countriesTable).isVisible();
        assertThat(whitelist).isVisible();
        assertThat(saveButtons).hasCount(SAVE_ACTIONS);
        return this;
    }

    private Locator sectionHeading(String name) {
        return page.getByRole(HEADING, new Page.GetByRoleOptions().setName(name).setLevel(3));
    }
}
