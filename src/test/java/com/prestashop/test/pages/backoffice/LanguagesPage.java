package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.microsoft.playwright.options.AriaRole.TABLE;
import static java.util.regex.Pattern.compile;

public class LanguagesPage extends LocalizationAbstractPage {

    private static final String ENGLISH_LANGUAGE = "English (English)";

    private final Locator heading;
    private final Locator addNewLanguage;
    private final Locator floatingAddButton;
    private final Locator table;
    private final Locator englishLanguage;

    public LanguagesPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "languages")).setLevel(1));
        addNewLanguage = page.getByRole(LINK, new Page.GetByRoleOptions().setName("Add new language"));
        floatingAddButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName("add").setExact(true));
        table = page.getByRole(TABLE);
        englishLanguage = table.getByRole(LINK, new Locator.GetByRoleOptions().setName(ENGLISH_LANGUAGE).setExact(true));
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
        verifyAddNewLanguageAction();
        assertThat(table).isVisible();
        assertThat(englishLanguage).isVisible();
        return this;
    }

    public CurrenciesPage openCurrencies() {
        tabs.openTab("currencies");
        return new CurrenciesPage(page, locale).verifyLoaded();
    }

    private void verifyAddNewLanguageAction() {
        if (addNewLanguage.isVisible()) {
            return;
        }
        AllureArtifacts.screenshot(page, "Opening floating add menu for Add new language");
        floatingAddButton.dispatchEvent("click");
        assertThat(addNewLanguage).isVisible();
        // The AUT's floating-menu button is the close action; the menu overlay remains in the DOM after it closes.
        floatingAddButton.click();
    }
}
