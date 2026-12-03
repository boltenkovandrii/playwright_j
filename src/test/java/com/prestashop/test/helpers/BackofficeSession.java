package com.prestashop.test.helpers;

import com.microsoft.playwright.Page;
import com.prestashop.test.pages.backoffice.DashboardPage;
import com.prestashop.test.pages.backoffice.LoginPage;

import static com.prestashop.test.data.TestData.DEMO_BACKOFFICE_EMAIL;
import static com.prestashop.test.data.TestData.DEMO_BACKOFFICE_PASSWORD;

/**
 * Establishes an authenticated back office session for tests that need it as a precondition.
 * Tests that verify authentication behaviour itself should drive {@link LoginPage} directly.
 */
public final class BackofficeSession {

    private static final String DEFAULT_LOCALE = "en";

    private BackofficeSession() {
    }

    public static DashboardPage loginToBackoffice(Page page) {
        return loginToBackoffice(page, DEFAULT_LOCALE);
    }

    public static DashboardPage loginToBackoffice(Page page, String locale) {
        return new LoginPage(page).open().login(DEMO_BACKOFFICE_EMAIL, DEMO_BACKOFFICE_PASSWORD, locale);
    }
}
