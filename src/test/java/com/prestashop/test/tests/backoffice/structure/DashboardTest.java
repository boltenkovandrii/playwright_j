package com.prestashop.test.tests.backoffice.structure;

import com.microsoft.playwright.Page;
import com.prestashop.test.base.BaseTest;
import com.prestashop.test.pages.backoffice.DashboardPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.prestashop.test.helpers.BackofficeSession.loginToBackoffice;

@Tag("regression")
@DisplayName("PrestaShop back office - Dashboard")
class DashboardTest extends BaseTest {

    @Test
    @DisplayName("BO-STRUCT-DASH-01 - Back office dashboard overview.")
    void dashboardOverview(Page page) {
        DashboardPage dashboard = loginToBackoffice(page);

        dashboard.checkStructure()
                .setSidebarMenuExpanded(false)
                .setSidebarMenuExpanded(true)
                .asDashboardPage()
                .openStorefrontInNewContext();
    }
}
