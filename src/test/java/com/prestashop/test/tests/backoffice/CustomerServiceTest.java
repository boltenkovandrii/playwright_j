package com.prestashop.test.tests.backoffice;

import com.microsoft.playwright.Page;
import com.prestashop.test.base.BaseTest;
import com.prestashop.test.pages.backoffice.customerservice.CustomerServicePage;
import com.prestashop.test.pages.backoffice.customerservice.CustomerThreadPage;
import com.prestashop.test.pages.storefront.HomePage;
import com.prestashop.test.runner.DisabledOnProfiles;
import java.util.UUID;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Isolated;

import static com.prestashop.test.helpers.BackofficeSession.loginToBackoffice;

@Isolated("Mutates globally shared customer service settings")
@Tag("regression")
@DisplayName("PrestaShop back office - Customer service")
class CustomerServiceTest extends BaseTest {

    @Test
    // The legacy Customer Service page keeps its thread table at a fixed width. At 1194x834 the
    // emulated tablet shrinks the page to fit, and pointer clicks on the thread "View" action are
    // intercepted by surrounding layout elements. See docs/scenarios/backoffice/customer-service.md.
    @DisabledOnProfiles("iPad Pro 11 landscape Chromium")
    @DisplayName("BO-CS-01 - Customer service threads.")
    void customerServiceThreads(Page page) {
        String unique = UUID.randomUUID().toString();
        String email = "qa_scenario_bo_cs_01_" + unique + "@example.com";
        String message = "QA_SCENARIO_BO_CS_01 customer message " + unique;
        String reply = "QA_SCENARIO_BO_CS_01 reply " + unique;

        new HomePage(page, "en").open()
                .openContactPage()
                .submitCustomerServiceMessage(email, message)
                .verifySuccessMessage();

        CustomerServicePage service = loginToBackoffice(page).openCustomerService();
        service.checkStructure()
                .verifyNoNewMessages("Webmaster")
                .verifyNewMessages("Customer service")
                .verifyThreadListed(email, "Customer service");

        CustomerThreadPage thread = service.openThread(email);
        thread.verifyLoaded().verifyCustomerEmail(email).reply(reply).verifyReplyRecorded(reply);
    }

    @Test
    @DisplayName("BO-CS-02 - Customer service default reply message configuration.")
    void customerServiceDefaultReplyMessage(Page page) {
        String unique = UUID.randomUUID().toString();

        CustomerServicePage service = loginToBackoffice(page).openCustomerService();
        String originalMessage = service.getDefaultMessage();
        String updatedMessage = "QA_SCENARIO_BO_CS_02 default message " + unique;
        try {
            service.setDefaultMessage(updatedMessage).saveContactOptions().verifySuccessConfirmation();
            Assertions.assertEquals(updatedMessage, service.getDefaultMessage(), "Default message should be updated");
        } finally {
            service.setDefaultMessage(originalMessage).saveContactOptions().verifySuccessConfirmation();
            Assertions.assertEquals(originalMessage, service.getDefaultMessage(), "Default message should be restored");
        }
    }

    @Test
    // The legacy Customer Service page keeps its thread table at a fixed width. At 1194x834 the
    // emulated tablet shrinks the page to fit, and pointer clicks on the customer service options
    // "Save" button are intercepted by surrounding layout elements. See
    // docs/scenarios/backoffice/customer-service.md.
    @DisabledOnProfiles("iPad Pro 11 landscape Chromium")
    @DisplayName("BO-CS-03 - Customer service options and order messages list.")
    void customerServiceOptionsAndOrderMessages(Page page) {
        CustomerServicePage service = loginToBackoffice(page).openCustomerService();

        String originalPort = service.getImapPort();
        String updatedPort = "143".equals(originalPort) ? "144" : "143";
        try {
            service.setImapPort(updatedPort).saveServiceOptions().verifySuccessConfirmation();
            Assertions.assertEquals(updatedPort, service.getImapPort(), "IMAP port should be updated");
        } finally {
            service.setImapPort(originalPort).saveServiceOptions().verifySuccessConfirmation();
            Assertions.assertEquals(originalPort, service.getImapPort(), "IMAP port should be restored");
        }

        service.openOrderMessages().checkStructure();
    }

}
