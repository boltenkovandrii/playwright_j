package com.prestashop.test.tests.backoffice;

import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.base.BaseTest;
import com.prestashop.test.pages.backoffice.CustomerFormPage;
import com.prestashop.test.pages.backoffice.CustomersPage;
import java.time.LocalDate;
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
@Isolated("Mutates customers that are shared with storefront tests")
@Tag("regression")
@DisplayName("PrestaShop back office - Customers")
class CustomersTest extends BaseTest {

    private static final String FIRST_NAME = "QaScenario";
    private static final String LAST_NAME = "QaScenarioCust";
    private static final String EDITED_LAST_NAME = "QaScenarioCustEdited";
    private static final String PASSWORD = "QaScenario123!";
    private static final String INVALID_EMAIL = "not-an-email";

    @Test
    @DisplayName("BO-CUST-01 - Customers list structure and filtering.")
    void customersListStructureAndFiltering(Page page) {
        CustomersPage customers = loginToBackoffice(page).openCustomers().resetFilters();
        Throwable exception = null;
        try {
            customers.checkStructure();

            // Customers 1 and 2 are stable demo records. Reading them through the ID
            // filter also proves that the test does not depend on the current page.
            CustomersPage.CustomerSummary anonymous = customers.readCustomerById("1");
            CustomersPage.CustomerSummary john = customers.readCustomerById("2");

            // Each filter is tested independently: first the matching value keeps John,
            // then a different value excludes him. Resetting prevents filter criteria
            // from being accidentally combined across checks.
            customers.resetFilters().filterById(john.id()).verifyRowCount(1);
            customers.resetFilters().filterById(anonymous.id()).verifyCustomerNotVisible(john.email());

            customers.resetFilters().addSocialTitleFilter(john.socialTitle()).verifyRowVisible(john.email());
            customers.resetFilters().addSocialTitleFilter("Mrs.").verifyCustomerNotVisible(john.email());

            customers.resetFilters().addFirstNameFilter(john.firstName()).verifyRowVisible(john.email());
            customers.resetFilters().addFirstNameFilter(anonymous.firstName()).verifyCustomerNotVisible(john.email());

            customers.resetFilters().addLastNameFilter(john.lastName()).verifyRowVisible(john.email());
            customers.resetFilters().addLastNameFilter(anonymous.lastName()).verifyCustomerNotVisible(john.email());

            customers.resetFilters().addEmailFilter(john.email()).verifyRowVisible(john.email());
            customers.resetFilters().addEmailFilter(anonymous.email()).verifyCustomerNotVisible(john.email());

            customers.resetFilters().addGroupFilter(john.group()).verifyRowVisible(john.email());
            customers.resetFilters().addGroupFilter("Visitor").verifyCustomerNotVisible(john.email());

            customers.resetFilters().addEnabledFilter(john.enabled()).verifyRowVisible(john.email());
            customers.resetFilters().addEnabledFilter(anonymous.enabled()).verifyCustomerNotVisible(john.email());

            customers.resetFilters().addNewsletterFilter(john.newsletter()).verifyRowVisible(john.email());
            customers.resetFilters().addNewsletterFilter(anonymous.newsletter()).verifyCustomerNotVisible(john.email());

            customers.resetFilters().addOptInFilter(john.optin()).verifyRowVisible(john.email());
            customers.resetFilters().addOptInFilter(anonymous.optin()).verifyCustomerNotVisible(john.email());

            String nonMatchingDate = LocalDate.parse(john.registrationDate()).plusDays(1).toString();
            customers.resetFilters().addRegistrationDateFilter(john.registrationDate()).verifyRowVisible(john.email());
            customers.resetFilters().addRegistrationDateFilter(nonMatchingDate).verifyCustomerNotVisible(john.email());

            // The edit action re-applies the unique email filter, so this call remains
            // correct even when the target customer is not on the first grid page.
            CustomerFormPage editor = customers.openEditForRow(john.email());
            Assertions.assertEquals(john.firstName(), editor.getFirstName(), "Edit form should open the selected customer");
            Assertions.assertEquals(john.lastName(), editor.getLastName(), "Edit form should show the selected customer last name");
        } catch (Throwable t) {
            exception = t;
        } finally {
            if (exception != null) {
                AllureArtifacts.attachStackTrace("Original test failure", exception);
            }
            new CustomersPage(page, "en").openCustomers().resetFilters();
            if (exception != null) {
                throw new RuntimeException("Test failed with exception", exception);
            }
        }
    }

    @Test
    @DisplayName("BO-CUST-02 - Customer creation and editing.")
    void customerCreationAndEditing(Page page) {
        String email = "qa_scenario_cust02_" + UUID.randomUUID() + "@example.com";
        boolean customerCreated = false;

        CustomersPage customers = loginToBackoffice(page).openCustomers().resetFilters();
        Throwable exception = null;
        try {
            customers.checkStructure();

            customers = customers
                    .openNewCustomer()
                    .submitEmptyExpectingBlocked()
                    .fillRequiredFields(FIRST_NAME, LAST_NAME, INVALID_EMAIL, PASSWORD)
                    .submitInvalidEmailExpectingBlocked()
                    .setEmail(email)
                    .selectSocialTitle("Mrs.")
                    .save();
            customerCreated = true;
            customers.verifySuccessAlert("Successful creation")
                    .filterByEmail(email)
                    .verifyRowCount(1)
                    .verifyRowVisible(email);

            CustomerFormPage editor = customers.openEditForRow(email);
            Assertions.assertEquals(LAST_NAME, editor.getLastName(), "Created customer last name should be shown");

            customers = editor.setLastName(EDITED_LAST_NAME).save();
            customers.verifySuccessAlert("Successful update").filterByEmail(email);
            editor = customers.openEditForRow(email);
            Assertions.assertEquals(EDITED_LAST_NAME, editor.getLastName(), "Edited last name should be saved");

            customers = editor.setLastName(LAST_NAME).save();
            customers.verifySuccessAlert("Successful update").filterByEmail(email);
            editor = customers.openEditForRow(email);
            Assertions.assertEquals(LAST_NAME, editor.getLastName(), "Last name should be restored");
        } catch (Throwable t) {
            exception = t;
        } finally {
            if (exception != null) {
                AllureArtifacts.attachStackTrace("Original test failure", exception);
            }
            CustomersPage cleanup = new CustomersPage(page, "en").openCustomers();
            boolean deleted = cleanup.deleteCustomerByEmail(email);
            if (customerCreated) {
                Assertions.assertTrue(deleted, "The created customer should be available for cleanup");
            }
            if (deleted) {
                cleanup.verifySuccessAlert("Successful deletion").verifyCustomerDeleted(email);
            }
            if (exception != null) {
                throw new RuntimeException("Test failed with exception", exception);
            }
        }
    }
}
