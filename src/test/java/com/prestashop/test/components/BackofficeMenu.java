package com.prestashop.test.components;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.options.WaitForSelectorState.VISIBLE;
import static com.prestashop.test.pages.BasePage.TABLET;

public class BackofficeMenu {

    private final Page page;
    private final String locale;

    public BackofficeMenu(Page page, String locale) {
        this.page = page;
        this.locale = locale == null ? "en" : locale;
    }


    // Added some additional screenshots to inspect unstable the menu opening process.  Could be removed if the menu opening is stable enough.
    public void openProducts() {
        // On narrow (mobile or tablet) profiles the sidebar is collapsed behind a hamburger button.
        // On newly opened mobile page sidebar is opened, but immediately starts collapsing. So using this overcomplicated locator.
        if (page.viewportSize() != null && page.viewportSize().width < TABLET &&
                !page.locator("nav[class='nav-bar mobile-nav expanded'][style='margin-left: 0px;']").isVisible()) {
            AllureArtifacts.screenshot(page, "Opening sidebar menu");
            Locator hamburger = page.locator(".js-mobile-menu");
            hamburger.click();
            page.locator("nav.nav-bar").waitFor(new Locator.WaitForOptions().setState(VISIBLE));
            AllureArtifacts.screenshot(page, "Sidebar menu opened");
        }

        Locator sidebar = page.locator("nav.nav-bar");
        Locator catalog = sidebar.getByText(Texts.get(locale, "catalog"));
        Locator products = sidebar.getByText(Texts.get(locale, "products"));

        if (!products.isVisible()) {
            AllureArtifacts.screenshot(page, "Opening products menu");
            catalog.click();
            products.waitFor(new Locator.WaitForOptions().setState(VISIBLE));
        }
        products.click();
    }
}
