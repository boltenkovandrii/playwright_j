package com.prestashop.test.tests.backoffice;

import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.base.BaseTest;
import com.prestashop.test.pages.backoffice.CustomerServicePage;
import com.prestashop.test.pages.backoffice.CustomerThreadPage;
import com.prestashop.test.pages.storefront.HomePage;
import com.prestashop.test.runner.DisabledOnProfiles;
import java.util.UUID;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Isolated;

import static com.prestashop.test.helpers.BackofficeSession.loginToBackoffice;

// Catch Throwable and rethrow in finally to preserve the original failure after cleanup.
@SuppressWarnings({
        "PMD.AvoidCatchingGenericException",
        "PMD.DoNotThrowExceptionInFinally"
})
@Isolated("Mutates globally shared customer service settings")
@Tag("regression")
@DisplayName("PrestaShop back office - Customer service")
class CustomerServiceTest extends BaseTest {

    @Test
    // Layout is malformed for tablets. Actually a bug candidate. Don't bother with workarounds so far.
    // The legacy Customer Service page keeps its thread table at a fixed width. At 1194x834 the
    // emulated tablet shrinks the page to fit (layout viewport 1569x1096, visual viewport 1194x834),
    // so the thread "View" action and the "Customer service options" save button end up outside the
    // area where pointer clicks can be dispatched. See docs/scenarios/backoffice/customer-service.md.
    @DisabledOnProfiles("iPad Pro 11 landscape Chromium")
    @DisplayName("BO-CS-01 - Customer service threads and configuration.")
    void customerServiceThreadsAndConfiguration(Page page) {
        String unique = UUID.randomUUID().toString();
        String email = "qa_scenario_bo_cs_01_" + unique + "@example.com";
        String message = "QA_SCENARIO_BO_CS_01 customer message " + unique;
        String reply = "QA_SCENARIO_BO_CS_01 reply " + unique;

        createThreadThroughStorefront(page, email, message);

        CustomerServicePage service = loginToBackoffice(page).openCustomerService();
        service.checkStructure()
                .verifyNoNewMessages("Webmaster")
                .verifyNewMessages("Customer service")
                .verifyThreadListed(email, "Customer service");

        CustomerThreadPage thread = service.openThread(email);
        thread.verifyLoaded().verifyCustomerEmail(email).reply(reply).verifyReplyRecorded(reply);

        service = thread.openCustomerService();
        verifyDefaultMessage(service, unique);
        verifyCustomerServiceOptions(service);

        service.openOrderMessages().checkStructure();
    }

    private void createThreadThroughStorefront(Page page, String email, String message) {
        new HomePage(page, "en").open()
                .openContactPage()
                .submitCustomerServiceMessage(email, message)
                .verifySuccessMessage();
    }

    private void verifyDefaultMessage(CustomerServicePage service, String unique) {
        String originalMessage = service.getDefaultMessage();
        String updatedMessage = "QA_SCENARIO_BO_CS_01 default message " + unique;
        Throwable exception = null;
        try {
            service.setDefaultMessage(updatedMessage).saveContactOptions().verifySuccessConfirmation();
            Assertions.assertEquals(updatedMessage, service.getDefaultMessage(), "Default message should be updated");
        } catch (Throwable t) {
            exception = t;
        } finally {
            if (exception != null) {
                AllureArtifacts.attachStackTrace("Original test failure", exception);
            }
            service.setDefaultMessage(originalMessage).saveContactOptions().verifySuccessConfirmation();
            Assertions.assertEquals(originalMessage, service.getDefaultMessage(), "Default message should be restored");
            if (exception != null) {
                throw new RuntimeException("Test failed with exception", exception);
            }
        }
    }

    private void verifyCustomerServiceOptions(CustomerServicePage service) {
        String originalPort = service.getImapPort();
        String updatedPort = "143".equals(originalPort) ? "144" : "143";
        Throwable exception = null;
        try {
            service.setImapPort(updatedPort).saveServiceOptions().verifySuccessConfirmation();
            Assertions.assertEquals(updatedPort, service.getImapPort(), "IMAP port should be updated");
        } catch (Throwable t) {
            exception = t;
        } finally {
            if (exception != null) {
                AllureArtifacts.attachStackTrace("Original test failure", exception);
            }
            service.setImapPort(originalPort).saveServiceOptions().verifySuccessConfirmation();
            Assertions.assertEquals(originalPort, service.getImapPort(), "IMAP port should be restored");
            if (exception != null) {
                throw new RuntimeException("Test failed with exception", exception);
            }
        }
    }
}
