package com.prestashop.test.components;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

@SuppressWarnings("checkstyle:MagicNumber")
public class BackofficeMenu {

    private final Page page;

    public BackofficeMenu(Page page) {
        this.page = page;
    }

    public void openProducts() {
        // On narrow (mobile) profiles the sidebar is collapsed behind a hamburger button.
        if (page.viewportSize() != null && page.viewportSize().width < 768) {
            Locator hamburger = page.getByText("menu").first();
            hamburger.click();
            page.waitForTimeout(300);
        }

        Locator sidebar = page.locator("nav").filter(new Locator.FilterOptions().setHasText("Sell")).first();
        Locator catalog = sidebar.getByText("Catalog").first();
        Locator products = sidebar.getByText("Products").first();

        if (!products.isVisible()) {
            catalog.click();
            page.waitForTimeout(300);
        }
        products.click();
        page.waitForTimeout(500);
    }
}
