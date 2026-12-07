package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Page;
import com.prestashop.test.components.LocalizationTabs;

public abstract class LocalizationAbstractPage extends BaseBackofficePage {

    protected final LocalizationTabs tabs;

    protected LocalizationAbstractPage(Page page, String locale) {
        super(page, locale);
        tabs = new LocalizationTabs(page, this.locale);
    }

    public LocalizationAbstractPage checkStructure() {
        tabs.checkStructure();
        return this;
    }
}
