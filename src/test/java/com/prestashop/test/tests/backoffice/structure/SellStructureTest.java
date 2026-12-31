package com.prestashop.test.tests.backoffice.structure;

import com.microsoft.playwright.Page;
import com.prestashop.test.base.BaseTest;
import com.prestashop.test.pages.backoffice.orders.OrdersPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.prestashop.test.helpers.BackofficeSession.loginToBackoffice;

@Tag("regression")
@DisplayName("PrestaShop back office - Sell structure")
class SellStructureTest extends BaseTest {

    @Test
    @DisplayName("BO-STRUCT-ORD-01 - Sell > Orders menu pages structure.")
    void ordersListCanBeOpenedFromSubmenu(Page page) {
        OrdersPage orders = loginToBackoffice(page)
                .expandOrdersMenu()
                .checkOrdersSubmenu()
                .openOrders();
        orders.checkStructure();
        orders.openInvoices().checkStructure()
                .openCreditSlips().checkStructure()
                .openDeliverySlips().checkStructure()
                .openShoppingCarts().checkStructure();
    }

    @Test
    @DisplayName("BO-STRUCT-CAT-01 - Sell > Catalog menu pages structure.")
    void catalogMenuPagesStructure(Page page) {
        loginToBackoffice(page)
                .expandCatalogMenu()
                .checkCatalogSubmenu()
                .openProducts()
                .checkStructure()
                .openCategories()
                .checkStructure()
                .openMonitoring()
                .checkStructure()
                .openAttributesFeatures()
                .checkStructure()
                .openFeaturesTab()
                .checkStructure()
                .openBrands()
                .checkStructure()
                .openSuppliersTab()
                .checkStructure()
                .openFiles()
                .checkStructure()
                .openDiscounts()
                .checkStructure()
                .openStock()
                .checkStructure()
                .openMovementsTab()
                .checkStructure();
    }

    @Test
    @DisplayName("BO-STRUCT-CUST-01 - Sell > Customers menu pages structure.")
    void customersPagesAndFormsStructure(Page page) {
        loginToBackoffice(page)
                .expandCustomersMenu()
                .checkCustomersSubmenu()
                .openCustomers()
                .checkStructure()
                .openAddresses()
                .checkStructure()
                .openCustomers()
                .openNewCustomer()
                .checkStructure()
                .openAddresses()
                .checkStructure()
                .openNewAddress()
                .checkStructure();
    }

    @Test
    @DisplayName("BO-STRUCT-CS-01 - Sell > Customer Service menu pages structure.")
    void customerServicePageOpensFromSubmenu(Page page) {
        loginToBackoffice(page)
                .expandCustomerServiceMenu()
                .checkCustomerServiceSubmenu()
                .openCustomerService()
                .checkStructure()
                .openOrderMessages()
                .checkStructure()
                .openMerchandiseReturns()
                .checkStructure()
                .openOrderMessages()
                .openNewOrderMessage()
                .checkStructure();
    }
}
