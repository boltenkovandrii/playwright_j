package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Page;
import com.prestashop.test.components.LocationsTabs;

public abstract class LocationsAbstractPage extends BaseBackofficePage {

    protected final LocationsTabs tabs;

    protected LocationsAbstractPage(Page page, String locale) {
        super(page, locale);
        tabs = new LocationsTabs(page, this.locale);
    }

    public LocationsAbstractPage checkStructure() {
        tabs.checkStructure();
        return this;
    }
}
