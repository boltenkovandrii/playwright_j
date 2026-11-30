package com.prestashop.test.tests.backoffice;

import static com.prestashop.test.data.TestData.DEMO_BACKOFFICE_EMAIL;
import static com.prestashop.test.data.TestData.DEMO_BACKOFFICE_PASSWORD;

import com.microsoft.playwright.Page;
import com.prestashop.test.base.BaseTest;
import com.prestashop.test.pages.backoffice.DashboardPage;
import com.prestashop.test.pages.backoffice.LoginPage;
import com.prestashop.test.pages.backoffice.ProductListPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("regression")
@DisplayName("PrestaShop back office - Catalog")
class CatalogTest extends BaseTest {

    @Test
    @DisplayName("BO-CAT-01 - Products list structure and filtering.")
    void productsListStructureAndFiltering(Page page) {
        LoginPage login = new LoginPage(page).open();
        DashboardPage dashboard = login.login(DEMO_BACKOFFICE_EMAIL, DEMO_BACKOFFICE_PASSWORD);
        dashboard.verifyLoaded();

        ProductListPage products = new ProductListPage(page).open();
        products.verifyLoaded().checkStructure();

        products.filterByName("mug");

        boolean originalState = products.getFirstProductActiveState();
        products.setFirstProductActiveState(!originalState);
        Assertions.assertNotEquals(originalState, products.getFirstProductActiveState(), "Active state should change after toggle");
        products.setFirstProductActiveState(originalState);
        Assertions.assertEquals(originalState, products.getFirstProductActiveState(), "Active state should be restored");

        products.clickEditFirstProduct();
        Assertions.assertTrue(page.url().contains("/edit"), "Expected product edit form to open");
    }
}
