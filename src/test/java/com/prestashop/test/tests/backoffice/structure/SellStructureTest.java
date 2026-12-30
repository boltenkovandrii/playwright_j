package com.prestashop.test.tests.backoffice.structure;

import com.microsoft.playwright.Page;
import com.prestashop.test.base.BaseTest;
import com.prestashop.test.pages.backoffice.sell.OrdersPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.prestashop.test.helpers.BackofficeSession.loginToBackoffice;

@Tag("regression")
@DisplayName("PrestaShop back office - Orders structure")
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
}
