package com.prestashop.test.tests.backoffice;

import com.microsoft.playwright.Page;
import com.prestashop.test.base.BaseTest;
import com.prestashop.test.pages.backoffice.DashboardPage;
import com.prestashop.test.pages.backoffice.OrderDetailsPage;
import com.prestashop.test.pages.backoffice.OrdersPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Isolated;

import java.util.List;
import java.util.UUID;

import static com.prestashop.test.helpers.BackofficeSession.loginToBackoffice;

@Isolated("BO-ORD-02 mutates predefined demo orders 4 and 5")
@Tag("regression")
@DisplayName("PrestaShop back office - Orders")
class OrdersTest extends BaseTest {

    private static final int DEMO_ORDER_COUNT = 5;

    @Test
    @DisplayName("BO-ORD-01 - Orders list structure and filtering.")
    void ordersListStructureAndFiltering(Page page) {
        OrdersPage orders = loginToBackoffice(page)
                .openOrders()
                .clearFilters()
                .checkStructure();
        try {
            orders.verifyDemoOrderCount(DEMO_ORDER_COUNT);
            List<OrdersPage.OrderSummary> summaries = orders.readOrdersById("1", "2", "3");
            String orderTwoStatus = summaries.get(1).status();
            Assertions.assertEquals("1", summaries.get(0).id(), "First predefined order should have ID 1");
            Assertions.assertEquals("2", summaries.get(1).id(), "Second predefined order should have ID 2");
            Assertions.assertEquals("3", summaries.get(2).id(), "Third predefined order should have ID 3");

            orders.filterById("1").verifyOnlyOrderVisible("1");
            orders.clearFilters().filterByStatus(orderTwoStatus).verifyOrderVisible("2");
            orders.clearFilters().openOrderById("3").verifyLoaded();
        } finally {
            new DashboardPage(page, "en").openOrders().clearFilters();
        }
    }

    @Test
    @DisplayName("BO-ORD-02 - Order detail, status update and order notes.")
    void orderDetailStatusUpdateAndNotes(Page page) {
        OrdersPage orders = loginToBackoffice(page).openOrders().clearFilters();
        OrderDetailsPage orderFour = orders.openOrderById("4");
        String originalStatus = orderFour.currentStatus();
        String changedStatus = orderFour.availableStatuses().stream()
                .filter(status -> !status.equals(originalStatus))
                .findFirst()
                .orElseThrow(() -> new AssertionError("Order 4 has no alternative status"));
        boolean statusCleanupRequired = false;
        try {
            orderFour.checkStructure();
            orderFour.updateStatus(changedStatus);
            statusCleanupRequired = true;
            orderFour.verifyStatusHistoryContains(changedStatus);
            orderFour.updateStatus(originalStatus);
            statusCleanupRequired = false;
            orderFour.verifyStatusHistoryContains(originalStatus);

            orders = new OrdersPage(page, "en").openOrders();
            OrderDetailsPage orderFive = orders.openOrderById("5");
            String suffix = UUID.randomUUID().toString();
            orderFive.sendMessage("QA_SCENARIO_BO_ORD_02_MESSAGE_" + suffix, true)
                    .addInternalNote("QA_SCENARIO_BO_ORD_02_NOTE_" + suffix)
                    .verifyPrintButton();
        } finally {
            if (statusCleanupRequired && !originalStatus.equals(orderFour.currentStatus())) {
                orderFour.updateStatus(originalStatus);
            }
            new DashboardPage(page, "en").openOrders();
        }
    }
}
