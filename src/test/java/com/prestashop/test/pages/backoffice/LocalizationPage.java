package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.TEXTBOX;
import static java.util.regex.Pattern.compile;

public class LocalizationPage extends LocalizationAbstractPage {

    private static final int SAVE_ACTIONS = 3;

    private final Locator heading;
    private final Locator languageIdentifier;
    private final Locator advancedForm;
    private final Locator saveButtons;

    public LocalizationPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "localization")).setLevel(1));
        languageIdentifier = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName("form_language_identifier input").setExact(true));
        advancedForm = page.locator("form").filter(new Locator.FilterOptions().setHas(languageIdentifier));
        saveButtons = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "save")).setExact(true));
    }

    @Override
    public LocalizationPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/improve/international/localization/.*"));
        assertThat(heading).isVisible();
        return this;
    }

    @Override
    public LocalizationPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking localization settings structure");
        super.checkStructure();
        assertThat(heading).isVisible();
        assertThat(sectionHeading("Import a localization pack")).isVisible();
        assertThat(sectionHeading(Texts.get(locale, "configurationSection"))).isVisible();
        assertThat(sectionHeading(Texts.get(locale, "localUnits"))).isVisible();
        assertThat(sectionHeading(Texts.get(locale, "advancedSettings"))).isVisible();
        assertThat(fieldLabel("defaultLanguage", "form_default_language")).isVisible();
        assertThat(fieldLabel("setLanguageFromBrowser", "form_detect_language_from_browser")).isVisible();
        assertThat(fieldLabel("defaultCountry", "form_default_country")).isVisible();
        assertThat(fieldLabel("setDefaultCountryFromBrowser", "form_detect_country_from_browser")).isVisible();
        assertThat(fieldLabel("defaultCurrency", "form_default_currency")).isVisible();
        assertThat(fieldLabel("timeZone", "form_timezone")).isVisible();
        assertThat(fieldLabel("weightUnit", "form_weight_unit")).isVisible();
        assertThat(fieldLabel("distanceUnit", "form_distance_unit")).isVisible();
        assertThat(fieldLabel("volumeUnit", "form_volume_unit")).isVisible();
        assertThat(fieldLabel("dimensionUnit", "form_dimension_unit")).isVisible();
        assertThat(languageIdentifier).isVisible();
        assertThat(fieldLabel("countryIdentifier", "form_country_identifier")).isVisible();
        assertThat(saveButtons).hasCount(SAVE_ACTIONS);
        return this;
    }

    public String getLanguageIdentifier() {
        return languageIdentifier.inputValue();
    }

    public LocalizationPage setLanguageIdentifier(String identifier) {
        AllureArtifacts.screenshot(page, "Setting language identifier to " + identifier);
        languageIdentifier.fill(identifier);
        return this;
    }

    public LocalizationPage saveAdvancedSettings() {
        AllureArtifacts.screenshot(page, "Saving advanced localization settings");
        advancedForm.getByRole(BUTTON, new Locator.GetByRoleOptions().setName(Texts.get(locale, "save")).setExact(true)).click();
        return this;
    }

    public LocalizationPage verifySuccessConfirmation() {
        assertThat(updateSuccessAlert()).isVisible();
        return this;
    }

    public LocalizationPage openLocalizationTab() {
        tabs.openTab("localization");
        return verifyLoaded();
    }

    public LanguagesPage openLanguages() {
        tabs.openTab("languages");
        return new LanguagesPage(page, locale).verifyLoaded();
    }

    private Locator sectionHeading(String name) {
        return page.getByRole(HEADING, new Page.GetByRoleOptions().setName(name).setLevel(3));
    }

    private Locator fieldLabel(String key, String fieldId) {
        return page.locator("label[for='" + fieldId + "']")
                .filter(new Locator.FilterOptions().setHasText(Texts.get(locale, key)));
    }

}
