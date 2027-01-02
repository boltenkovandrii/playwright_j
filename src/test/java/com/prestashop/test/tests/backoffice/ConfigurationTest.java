package com.prestashop.test.tests.backoffice;

import com.microsoft.playwright.Page;
import com.prestashop.test.base.BaseTest;
import com.prestashop.test.pages.backoffice.AdvancedParametersEmailPage;
import com.prestashop.test.pages.backoffice.AdvancedParametersInformationPage;
import com.prestashop.test.pages.backoffice.AdvancedParametersPerformancePage;
import com.prestashop.test.pages.backoffice.ShopPreferencesPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Isolated;

import static com.prestashop.test.helpers.BackofficeSession.loginToBackoffice;

@Isolated("Mutates globally shared shop preferences")
@Tag("regression")
@DisplayName("PrestaShop back office - Configuration")
class ConfigurationTest extends BaseTest {

    @Test
    @DisplayName("BO-CFG-01 - Shop parameters preferences.")
    void shopParametersPreferences(Page page) {
        ShopPreferencesPage preferences = loginToBackoffice(page).openShopPreferences();
        preferences.checkStructure();
        preferences.openMaintenance().checkMaintenanceStructure().openGeneral();

        boolean originalState = preferences.isDisplaySuppliersEnabled();
        try {
            preferences.setDisplaySuppliers(!originalState).save().verifySuccessConfirmation();
            Assertions.assertNotEquals(originalState, preferences.isDisplaySuppliersEnabled(),
                    "Display suppliers preference should change after saving");
        } finally {
            if (preferences.isDisplaySuppliersEnabled() != originalState) {
                preferences.setDisplaySuppliers(originalState).save().verifySuccessConfirmation();
            }
            Assertions.assertEquals(originalState, preferences.isDisplaySuppliersEnabled(),
                    "Display suppliers preference should be restored");
        }
    }

    @Test
    @Disabled("will be moved to check structure tests")
    @DisplayName("BO-ADV-01 - Advanced parameters and system information.")
    void advancedParametersAndSystemInformation(Page page) {
        AdvancedParametersInformationPage information = loginToBackoffice(page).openAdvancedInformation();
        information.checkStructure();

        AdvancedParametersPerformancePage performance = information.openAdvancedPerformance();
        performance.checkStructure();

        AdvancedParametersEmailPage email = performance.openAdvancedEmail();
        email.checkStructure();
    }
}
