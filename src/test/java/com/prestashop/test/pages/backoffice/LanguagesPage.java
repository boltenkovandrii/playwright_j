package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.components.BackofficeTabs;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.microsoft.playwright.options.AriaRole.TABLE;
import static java.util.regex.Pattern.compile;

public class LanguagesPage extends BaseBackofficePage {

    private static final String ENGLISH_LANGUAGE = "English (English)";

    private final Locator heading;
    private final Locator table;
    private final Locator englishLanguage;
    private final BackofficeTabs tabs;

    public LanguagesPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "languages")).setLevel(1));
        table = page.getByRole(TABLE);
        englishLanguage = table.getByRole(LINK, new Locator.GetByRoleOptions().setName(ENGLISH_LANGUAGE).setExact(true));
        tabs = new BackofficeTabs(page, this.locale);
    }

    @Override
    public LanguagesPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/improve/international/languages/.*"));
        assertThat(heading).isVisible();
        return this;
    }

    public LanguagesPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking languages list structure");
        assertThat(heading).isVisible();
        verifyAddNewAction("Add new language");
        assertThat(table).isVisible();
        assertThat(englishLanguage).isVisible();
        return this;
    }

    public CurrenciesPage openCurrencies() {
        tabs.openTab("currencies");
        return new CurrenciesPage(page, locale).verifyLoaded();
    }
}
