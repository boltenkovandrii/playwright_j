package com.prestashop.test.tests.backoffice;

import com.microsoft.playwright.Page;
import com.prestashop.test.base.BaseTest;
import com.prestashop.test.pages.backoffice.CustomerFormPage;
import com.prestashop.test.pages.backoffice.CustomersPage;
import java.util.UUID;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Isolated;

import static com.prestashop.test.helpers.BackofficeSession.loginToBackoffice;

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
        try {
            customers.checkStructure();

            CustomersPage.CustomerSummary customer = customers.readCustomerForFiltering();
            Assertions.assertFalse(customer.id().isEmpty(), "Customer ID should be available");
            Assertions.assertFalse(customer.email().isEmpty(), "Customer email should be available");

            customers.filterById(customer.id())
                    .verifyRowCount(1)
                    .verifyRowVisible(customer.email())
                    .addSocialTitleFilter(customer.socialTitle())
                    .verifyRowVisible(customer.email())
                    .addFirstNameFilter(customer.firstName())
                    .verifyRowVisible(customer.email())
                    .addLastNameFilter(customer.lastName())
                    .verifyRowVisible(customer.email())
                    .addEmailFilter(customer.email())
                    .verifyRowVisible(customer.email())
                    .addGroupFilter(customer.group())
                    .verifyRowVisible(customer.email())
                    .addEnabledFilter(customer.enabled())
                    .verifyRowVisible(customer.email())
                    .addNewsletterFilter(customer.newsletter())
                    .verifyRowVisible(customer.email())
                    .addOptInFilter(customer.optin())
                    .verifyRowVisible(customer.email())
                    .addRegistrationDateFilter(customer.registrationDate())
                    .verifyRowVisible(customer.email())
                    .verifyRowCount(1);

            CustomerFormPage editor = customers.openEditForRow(customer.email());
            Assertions.assertEquals(customer.firstName(), editor.getFirstName(), "Edit form should open the selected customer");
            Assertions.assertEquals(customer.lastName(), editor.getLastName(), "Edit form should show the selected customer last name");
        } finally {
            new CustomersPage(page, "en").openCustomers().resetFilters();
        }
    }

    @Test
    @DisplayName("BO-CUST-02 - Customer creation and editing.")
    void customerCreationAndEditing(Page page) {
        String email = "qa_scenario_cust02_" + UUID.randomUUID() + "@example.com";

        CustomersPage customers = loginToBackoffice(page).openCustomers().resetFilters();
        try {
            customers.checkStructure();

            CustomerFormPage form = customers.openNewCustomer();
            form.submitEmptyExpectingBlocked()
                    .fillRequiredFields(FIRST_NAME, LAST_NAME, INVALID_EMAIL, PASSWORD)
                    .submitInvalidEmailExpectingBlocked()
                    .setEmail(email)
                    .selectSocialTitle("Mrs.");

            customers = form.save();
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
        } finally {
            CustomersPage cleanup = new CustomersPage(page, "en").openCustomers();
            try {
                if (cleanup.deleteCustomerByEmail(email)) {
                    cleanup.verifySuccessAlert("Successful deletion").verifyCustomerDeleted(email);
                }
            } finally {
                cleanup.resetFilters();
            }
        }
    }
}
