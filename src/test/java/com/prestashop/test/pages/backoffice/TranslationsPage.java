package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static java.util.regex.Pattern.compile;

public class TranslationsPage extends BaseBackofficePage {

    private final Locator heading;
    private final Locator enabledLanguagesCard;
    private final Locator mainCountryCard;
    private final Locator frontOfficeTranslationsCard;

    public TranslationsPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "translations")).setLevel(1));
        enabledLanguagesCard = page.getByText(compile(Texts.get(this.locale, "enabledLanguages")));
        mainCountryCard = page.getByText(compile(Texts.get(this.locale, "mainCountry")));
        frontOfficeTranslationsCard = page.getByTestId("box-translations");
    }

    @Override
    public TranslationsPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/improve/international/translations/.*"));
        assertThat(heading).isVisible();
        return this;
    }

    public TranslationsPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking translations structure");
        assertThat(heading).isVisible();
        assertThat(enabledLanguagesCard).isVisible();
        assertThat(mainCountryCard).isVisible();
        assertThat(frontOfficeTranslationsCard).isVisible();
        assertThat(frontOfficeTranslationsCard).containsText(Texts.get(locale, "frontOfficeTranslations"));
        assertThat(sectionHeading(Texts.get(locale, "modifyTranslations"))).isVisible();
        assertThat(sectionHeading(Texts.get(locale, "addUpdateLanguage"))).isVisible();
        assertThat(sectionHeading(Texts.get(locale, "exportLanguage"))).isVisible();
        assertThat(sectionHeading(Texts.get(locale, "copy"))).isVisible();
        return this;
    }

    private Locator sectionHeading(String name) {
        return page.getByRole(HEADING, new Page.GetByRoleOptions().setName(name).setLevel(3));
    }
}
