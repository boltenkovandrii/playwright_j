package com.prestashop.test.tests.backoffice;

import static com.prestashop.test.data.TestData.DEMO_BACKOFFICE_EMAIL;
import static com.prestashop.test.data.TestData.DEMO_BACKOFFICE_PASSWORD;

import com.microsoft.playwright.Page;
import java.util.UUID;
import com.prestashop.test.base.BaseTest;
import com.prestashop.test.pages.backoffice.DashboardPage;
import com.prestashop.test.pages.backoffice.LoginPage;
import com.prestashop.test.pages.backoffice.ProductEditPage;
import com.prestashop.test.pages.backoffice.ProductListPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Isolated;

@Isolated("Mutates the catalog shared with storefront tests")
@Tag("regression")
@DisplayName("PrestaShop back office - Catalog")
class CatalogTest extends BaseTest {

    @Test
    @DisplayName("BO-CAT-01 - Products list structure and filtering.")
    void productsListStructureAndFiltering(Page page) {
        LoginPage login = new LoginPage(page).open();
        DashboardPage dashboard = login.login(DEMO_BACKOFFICE_EMAIL, DEMO_BACKOFFICE_PASSWORD).withLocale("en");
        dashboard.verifyLoaded();

        ProductListPage products = new ProductListPage(page, "en").open();
        products.verifyLoaded().checkStructure();

        products.filterByName("mug");

        boolean originalState = products.getProductActiveState(1);
        products.setProductActiveState(1, !originalState);
        Assertions.assertNotEquals(originalState, products.getProductActiveState(1), "Active state should change after toggle");
        products.setProductActiveState(1, originalState);
        Assertions.assertEquals(originalState, products.getProductActiveState(1), "Active state should be restored");

        products.clickEditFirstProduct();
        Assertions.assertTrue(page.url().contains("/edit"), "Expected product edit form to open");
    }

    @Test
    @DisplayName("BO-CAT-02 - Product creation and editing.")
    @SuppressWarnings("checkstyle:MagicNumber")
    void productCreationAndEditing(Page page) {
        LoginPage login = new LoginPage(page).open();
        DashboardPage dashboard = login.login(DEMO_BACKOFFICE_EMAIL, DEMO_BACKOFFICE_PASSWORD).withLocale("en");
        dashboard.verifyLoaded();

        ProductListPage products = new ProductListPage(page, "en").open();
        products.verifyLoaded();

        String uniqueName = "QA_SCENARIO_CAT02_" + UUID.randomUUID().toString().substring(0, 8);

        products.clickNewProduct();
        products.clickAddNewProduct();

        ProductEditPage editor = new ProductEditPage(page, "en");
        editor.verifyLoaded()
                .fillName(uniqueName)
                .fillPrice("12.5")
                .fillQuantity("5")
                .save();

        // reopen created product
        products = new ProductListPage(page, "en").open();
        products.verifyLoaded();
        products.filterByName(uniqueName);
        products.clickEditFirstProduct();

        editor = new ProductEditPage(page, "en");
        editor.verifyLoaded();
        String originalPrice = editor.getPrice();
        editor.fillPrice("15.0").save();

        // restore
        editor.fillPrice(originalPrice).save();

        // delete
        products = new ProductListPage(page, "en").open();
        products.verifyLoaded();
        products.filterByName(uniqueName);
        products.deleteFirstProduct();

        // verify deletion
        products = new ProductListPage(page, "en").open();
        products.verifyLoaded();
        products.verifyProductDeleted(uniqueName);
    }
}
