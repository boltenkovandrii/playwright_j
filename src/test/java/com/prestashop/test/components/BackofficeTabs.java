package com.prestashop.test.components;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.options.AriaRole.LINK;

/**
 * Top-level tab bar rendered by back office pages that have sibling sections (for example the International pages).
 * Tabs are children of the {@code head_tabs} container, so they are not confused with sidebar links that share the
 * same name (for example the sidebar "Taxes" item and the "Taxes" tab).
 */
public class BackofficeTabs {

    private static final String TAB_BAR = "head_tabs";

    private final Page page;
    private final String locale;

    public BackofficeTabs(Page page, String locale) {
        this.page = page;
        this.locale = locale == null ? "en" : locale;
    }

    public void openTab(String textKey) {
        Locator tab = page.getByTestId(TAB_BAR).getByRole(LINK, new Locator.GetByRoleOptions()
                .setName(Texts.get(locale, textKey))
                .setExact(true));
        AllureArtifacts.screenshot(page, "Opening " + textKey + " tab");
        tab.click();
    }
}
