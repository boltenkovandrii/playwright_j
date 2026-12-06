package com.prestashop.test.components;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.options.AriaRole.LINK;

/**
 * Sub-section tabs of the International section. The Localization pages (Languages, Currencies) and the
 * Locations pages (Zones, Countries, States) each render their own tab bar; the tab names are unique within a page.
 */
public class InternationalTabs {

    private final Page page;
    private final String locale;

    public InternationalTabs(Page page, String locale) {
        this.page = page;
        this.locale = locale == null ? "en" : locale;
    }

    public void openLanguages() {
        openTab("languages");
    }

    public void openCurrencies() {
        openTab("currencies");
    }

    public void openCountries() {
        openTab("countries");
    }

    public void openStates() {
        openTab("states");
    }

    private void openTab(String textKey) {
        Locator tab = page.getByRole(LINK, new Page.GetByRoleOptions()
                .setName(Texts.get(locale, textKey))
                .setExact(true));
        AllureArtifacts.screenshot(page, "Opening " + textKey + " sub-section");
        tab.click();
    }
}
