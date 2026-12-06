package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.components.InternationalTabs;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.TEXTBOX;
import static java.util.regex.Pattern.compile;

public class LocalizationPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator languageIdentifier;
    private final Locator advancedForm;
    private final InternationalTabs tabs;

    public LocalizationPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "localization")).setLevel(1));
        languageIdentifier = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName("form_language_identifier input").setExact(true));
        advancedForm = page.locator("form").filter(new Locator.FilterOptions().setHas(languageIdentifier));
        tabs = new InternationalTabs(page, this.locale);
    }

    @Override
    public LocalizationPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/improve/international/localization/.*"));
        assertThat(heading).isVisible();
        return this;
    }

    public LocalizationPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking localization settings structure");
        assertThat(heading).isVisible();
        assertThat(page.getByText(compile(Texts.get(locale, "defaultLanguage")))).isVisible();
        assertThat(page.getByText(compile(Texts.get(locale, "defaultCountry")))).isVisible();
        assertThat(page.getByText(compile(Texts.get(locale, "defaultCurrency")))).isVisible();
        assertThat(page.getByText(compile(Texts.get(locale, "timeZone")))).isVisible();
        assertThat(languageIdentifier).isVisible();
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

    public LanguagesPage openLanguages() {
        tabs.openLanguages();
        return new LanguagesPage(page, locale).verifyLoaded();
    }
}
