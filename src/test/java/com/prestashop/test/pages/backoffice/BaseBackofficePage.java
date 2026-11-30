package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Page;
import com.prestashop.test.pages.BasePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BaseBackofficePage extends BasePage<BaseBackofficePage> {

    protected final String locale;

    public BaseBackofficePage(Page page, String locale) {
        super(page);
        this.locale = locale == null ? "en" : locale;
    }

    public BaseBackofficePage open(String path) {
        page.navigate(baseUrl() + "/admin-dev/" + path);
        return verifyLoaded();
    }

    public BaseBackofficePage open() {
        return open("");
    }

    @Override
    public BaseBackofficePage verifyLoaded() {
        assertThat(page.locator("body")).isVisible();
        return this;
    }
}
