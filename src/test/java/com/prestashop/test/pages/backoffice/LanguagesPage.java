package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.BasePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static com.microsoft.playwright.options.AriaRole.TABLE;
import static java.util.regex.Pattern.compile;

public class LanguagesPage extends LocalizationAbstractPage {

    private static final String ENGLISH_LANGUAGE = "English (English)";

    private final Locator heading;
    private final Locator addNewLanguage;
    private final Locator floatingAddButton;
    private final Locator openedFloatingMenu;
    private final Locator table;
    private final Locator englishLanguage;

    public LanguagesPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "languages")).setLevel(1));
        addNewLanguage = page.getByRole(LINK, new Page.GetByRoleOptions().setName("Add new language"));
        floatingAddButton = page.locator("div.btn-floating button");
        openedFloatingMenu = page.locator("div.btn-floating-container.collapse.show");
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

    @Override
    public LanguagesPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking languages list structure");
        super.checkStructure();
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
        if (page.viewportSize() == null || page.viewportSize().width >= BasePage.TABLET) {
            assertThat(addNewLanguage).isVisible();
        } else {
            AllureArtifacts.screenshot(page, "Opening floating add menu for Add new language");
            floatingAddButton.click();
            assertThat(addNewLanguage).isVisible();
            AllureArtifacts.screenshot(page, "Closing floating add menu for Add new language");
            floatingAddButton.click();
            assertThat(openedFloatingMenu).hasCount(0); // Wait till the floating menu is closed after clicking the button again

        }
    }
}
