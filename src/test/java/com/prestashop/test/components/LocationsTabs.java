package com.prestashop.test.components;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.LINK;

public class LocationsTabs {

    private static final String TAB_BAR = "head_tabs";
    private static final String[] EXPECTED_TAB_KEYS = {"zones", "countries", "states"};
    private final Locator tabBar;
    private final String locale;

    public LocationsTabs(Page page, String locale) {
        tabBar = page.getByTestId(TAB_BAR);
        this.locale = locale == null ? "en" : locale;
    }

    public void openTab(String textKey) {
        Locator tab = tabBar.getByRole(LINK, new Locator.GetByRoleOptions()
                .setName(Texts.get(locale, textKey))
                .setExact(true));
        AllureArtifacts.screenshot(tab, "Opening locations tab " + textKey);
        tab.click();
    }

    public void checkStructure() {
        Locator tabs = tabBar.getByRole(LINK);
        assertThat(tabs).hasCount(EXPECTED_TAB_KEYS.length);
        for (String expectedTabKey : EXPECTED_TAB_KEYS) {
            assertThat(tabBar.getByRole(LINK, new Locator.GetByRoleOptions().setName(Texts.get(locale, expectedTabKey)).setExact(true))).isVisible();
        }
    }
}
