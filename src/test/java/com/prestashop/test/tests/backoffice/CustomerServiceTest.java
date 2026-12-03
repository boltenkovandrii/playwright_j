package com.prestashop.test.tests.backoffice;

import static com.prestashop.test.data.TestData.DEMO_BACKOFFICE_EMAIL;
import static com.prestashop.test.data.TestData.DEMO_BACKOFFICE_PASSWORD;

import com.microsoft.playwright.Page;
import com.prestashop.test.base.BaseTest;
import com.prestashop.test.pages.backoffice.CustomerServicePage;
import com.prestashop.test.pages.backoffice.CustomerThreadPage;
import com.prestashop.test.pages.backoffice.LoginPage;
import com.prestashop.test.pages.backoffice.OrderMessagesPage;
import com.prestashop.test.pages.storefront.HomePage;
import java.util.UUID;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Isolated;

@Isolated("Mutates globally shared customer service settings")
@Tag("regression")
@DisplayName("PrestaShop back office - Customer service")
class CustomerServiceTest extends BaseTest {

    @Test
    @DisplayName("BO-CS-01 - Customer service threads and configuration.")
    void customerServiceThreadsAndConfiguration(Page page) {
        String unique = UUID.randomUUID().toString();
        String email = "qa_scenario_bo_cs_01_" + unique + "@example.com";
        String message = "QA_SCENARIO_BO_CS_01 customer message " + unique;
        String reply = "QA_SCENARIO_BO_CS_01 reply " + unique;

        createThreadThroughStorefront(page, email, message);
        loginToBackOffice(page);

        CustomerServicePage service = new CustomerServicePage(page, "en").open();
        service.verifyLoaded().checkStructure()
                .verifyNoNewMessages("Webmaster")
                .verifyNewMessages("Customer service")
                .verifyThreadListed(email, "Customer service");

        CustomerThreadPage thread = service.openThread(email);
        thread.verifyLoaded().verifyCustomerEmail(email).reply(reply).verifyReplyRecorded(reply);

        verifyDefaultMessage(page, unique);
        verifyCustomerServiceOptions(page);

        new OrderMessagesPage(page, "en").open().verifyLoaded().checkStructure();
    }

    private void createThreadThroughStorefront(Page page, String email, String message) {
        new HomePage(page, "en").open()
                .openContactPage()
                .submitCustomerServiceMessage(email, message)
                .verifySuccessMessage();
    }

    private void loginToBackOffice(Page page) {
        new LoginPage(page).open()
                .login(DEMO_BACKOFFICE_EMAIL, DEMO_BACKOFFICE_PASSWORD)
                .withLocale("en")
                .verifyLoaded();
    }

    private void verifyDefaultMessage(Page page, String unique) {
        CustomerServicePage service = new CustomerServicePage(page, "en").open();
        String originalMessage = service.getDefaultMessage();
        String updatedMessage = "QA_SCENARIO_BO_CS_01 default message " + unique;
        try {
            service.setDefaultMessage(updatedMessage).saveContactOptions().verifySuccessConfirmation();
            Assertions.assertEquals(updatedMessage, service.getDefaultMessage(),
                    "Default message should be updated");
        } finally {
            service.setDefaultMessage(originalMessage).saveContactOptions().verifySuccessConfirmation();
            Assertions.assertEquals(originalMessage, service.getDefaultMessage(),
                    "Default message should be restored");
        }
    }

    private void verifyCustomerServiceOptions(Page page) {
        CustomerServicePage service = new CustomerServicePage(page, "en").open();
        String originalPort = service.getImapPort();
        String updatedPort = "143".equals(originalPort) ? "144" : "143";
        try {
            service.setImapPort(updatedPort).saveServiceOptions().verifySuccessConfirmation();
            Assertions.assertEquals(updatedPort, service.getImapPort(),
                    "IMAP port should be updated");
        } finally {
            service.setImapPort(originalPort).saveServiceOptions().verifySuccessConfirmation();
            Assertions.assertEquals(originalPort, service.getImapPort(),
                    "IMAP port should be restored");
        }
    }
}
