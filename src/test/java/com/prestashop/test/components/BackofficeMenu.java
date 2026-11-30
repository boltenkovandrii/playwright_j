package com.prestashop.test.components;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.BasePage;

import static com.microsoft.playwright.options.WaitForSelectorState.VISIBLE;

public class BackofficeMenu {

    private final Page page;
    private final String locale;

    public BackofficeMenu(Page page, String locale) {
        this.page = page;
        this.locale = locale == null ? "en" : locale;
    }

    public void openProducts() {
        // On narrow (mobile) profiles the sidebar is collapsed behind a hamburger button.
        if (page.viewportSize() != null && page.viewportSize().width < BasePage.BOOTSTRAP_MD) {
            Locator hamburger = page.getByText("menu").first();
            hamburger.click();
            page.locator("nav.nav-bar")
                    .waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        }

        Locator sidebar = page.locator("nav.nav-bar");
        Locator catalog = sidebar.getByText(Texts.get(locale, "catalog")).first();
        Locator products = sidebar.getByText(Texts.get(locale, "products")).first();

        if (!products.isVisible()) {
            catalog.click();
            products.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        }
        products.click();
    }
}
