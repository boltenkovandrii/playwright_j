package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Page;
import com.prestashop.test.components.TaxesTabs;

public abstract class TaxesAbstractPage extends BaseBackofficePage {

    protected final TaxesTabs tabs;

    protected TaxesAbstractPage(Page page, String locale) {
        super(page, locale);
        tabs = new TaxesTabs(page, this.locale);
    }

    public TaxesAbstractPage checkStructure() {
        tabs.checkStructure();
        return this;
    }
}
