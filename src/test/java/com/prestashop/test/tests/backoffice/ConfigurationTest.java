package com.prestashop.test.tests.backoffice;

import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.base.BaseTest;
import com.prestashop.test.pages.backoffice.AdvancedParametersEmailPage;
import com.prestashop.test.pages.backoffice.AdvancedParametersInformationPage;
import com.prestashop.test.pages.backoffice.AdvancedParametersPerformancePage;
import com.prestashop.test.pages.backoffice.ShopPreferencesPage;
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
        Throwable exception = null;
        try {
            preferences.setDisplaySuppliers(!originalState).save().verifySuccessConfirmation();
            Assertions.assertNotEquals(originalState, preferences.isDisplaySuppliersEnabled(),
                    "Display suppliers preference should change after saving");
        } catch (Throwable t) {
            exception = t;
        } finally {
            if (exception != null) {
                AllureArtifacts.attachStackTrace("Original test failure", exception);
            }
            if (preferences.isDisplaySuppliersEnabled() != originalState) {
                preferences.setDisplaySuppliers(originalState).save().verifySuccessConfirmation();
            }
            Assertions.assertEquals(originalState, preferences.isDisplaySuppliersEnabled(),
                    "Display suppliers preference should be restored");
            if (exception != null) {
                throw new RuntimeException("Test failed with exception", exception);
            }
        }
    }

    @Test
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
