package com.prestashop.test.tests.backoffice;

import com.microsoft.playwright.Page;
import com.prestashop.test.base.BaseTest;
import com.prestashop.test.pages.backoffice.OrderDetailsPage;
import com.prestashop.test.pages.backoffice.OrdersPage;
import com.prestashop.test.pages.backoffice.OrdersPage.OrderSummary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static com.prestashop.test.helpers.BackofficeSession.loginToBackoffice;

@Tag("regression")
@DisplayName("PrestaShop back office - Orders")
class OrdersTest extends BaseTest {

    private static final String ORDER_TWO_STATUS = "Awaiting check payment";
    private static final String ORDER_FOUR_ORIGINAL_STATUS = "Awaiting check payment";
    private static final String ORDER_FOUR_UPDATED_STATUS = "Awaiting bank wire payment";

    private static final OrderSummary ORDER_SUMMARY_1 = new OrderSummary("1", "XKBKNABJK", "J. DOE", "€68.20", "Canceled");
    private static final OrderSummary ORDER_SUMMARY_2 = new OrderSummary("2", "OHSATSERP", "J. DOE", "€169.90", ORDER_TWO_STATUS);
    private static final OrderSummary ORDER_SUMMARY_3 = new OrderSummary("3", "UOYEVOLI", "J. DOE", "€21.30", "Payment error");


    @Test
    @DisplayName("BO-ORD-01 - Orders list structure and filtering.")
    void ordersListStructureAndFiltering(Page page) {
        OrdersPage orders = loginToBackoffice(page)
                .openOrders()
                .clearFilters()
                .checkStructure();

        // verify that the predefined demo orders are present and have the expected summary data
        List<OrdersPage.OrderSummary> summaries = List.of(
                orders.readOrderById("1"),
                orders.readOrderById("2"),
                orders.readOrderById("3"));
        Assertions.assertEquals(ORDER_SUMMARY_1, summaries.get(0), "Order 1 summary should match the predefined demo data");
        Assertions.assertEquals(ORDER_SUMMARY_2, summaries.get(1), "Order 2 summary should match the predefined demo data");
        Assertions.assertEquals(ORDER_SUMMARY_3, summaries.get(2), "Order 3 summary should match the predefined demo data");

        // verify that filtering by order ID and status works as expected
        orders.filterById("1").verifyOnlyOrderVisible("1");

        // verify that filtering by status works as expected
        orders.clearFilters()
                .sortByIdAscending()
                .filterByStatus(ORDER_TWO_STATUS)
                .verifyAllVisibleOrdersHaveStatus(ORDER_TWO_STATUS)
                .verifyOrderVisible("2");

        // verify that opening an order from the list works as expected
        orders.clearFilters()
                .openOrderById("3")
                .verifyLoaded()
                .checkStructure();
    }

    @Test
    @DisplayName("BO-ORD-02 - Order detail structure and status update.")
    void orderDetailStructureAndStatusUpdate(Page page) {
        //login, open emo order and check that it has the predefined original status.
        OrdersPage orders = loginToBackoffice(page).openOrders().clearFilters();
        OrderDetailsPage orderFour = orders.openOrderById("4");
        Assertions.assertEquals(ORDER_FOUR_ORIGINAL_STATUS, orderFour.currentStatus(), "Order 4 should have its predefined original status");

        boolean statusCleanupRequired = false;
        try {
            //check order details structure
            orderFour.checkStructure();

            //update order status and verify that the status history is updated accordingly
            int initialHistoryCount = orderFour.statusHistoryEntryCount();
            orderFour.updateStatus(ORDER_FOUR_UPDATED_STATUS);
            statusCleanupRequired = true;
            Assertions.assertEquals(ORDER_FOUR_UPDATED_STATUS, orderFour.currentStatus(), "Order 4 status should change after the update");
            Assertions.assertEquals(initialHistoryCount + 1, orderFour.statusHistoryEntryCount(),
                    "Order 4 status history should have one more entry after the update");

            // restore the original status
            orderFour.updateStatus(ORDER_FOUR_ORIGINAL_STATUS);
            statusCleanupRequired = false;
            Assertions.assertEquals(ORDER_FOUR_ORIGINAL_STATUS, orderFour.currentStatus(), "Order 4 status should be restored");
            Assertions.assertEquals(initialHistoryCount + 2, orderFour.statusHistoryEntryCount(),
                    "Order 4 status history should have one more entry after the restoration");
        } finally {
            if (statusCleanupRequired && !ORDER_FOUR_ORIGINAL_STATUS.equals(orderFour.currentStatus())) {
                orderFour.updateStatus(ORDER_FOUR_ORIGINAL_STATUS);
            }
        }
    }

    @Test
    @DisplayName("BO-ORD-03 - Send an order message to the customer.")
    void sendOrderMessage(Page page) {
        OrdersPage orders = loginToBackoffice(page).openOrders().clearFilters();
        OrderDetailsPage orderFive = orders.openOrderById("5");
        String message = "QA_SCENARIO_BO_ORD_03_MESSAGE_" + UUID.randomUUID();
        int previousMessageCount = orderFive.messageCount();
        orderFive.sendMessage(message)
                .verifyMessageSent(message, previousMessageCount + 1);
    }

    @Test
    @DisplayName("BO-ORD-04 - Add an internal order note.")
    void addInternalOrderNote(Page page) {
        OrdersPage orders = loginToBackoffice(page).openOrders().clearFilters();
        OrderDetailsPage orderFive = orders.openOrderById("5");
        String note = "QA_SCENARIO_BO_ORD_04_NOTE_" + UUID.randomUUID();
        orderFive.addInternalNote(note)
                .verifyInternalNote(note);
    }
}
