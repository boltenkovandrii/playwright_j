package com.prestashop.test.tests.backoffice;

import com.microsoft.playwright.Page;
import com.prestashop.test.base.BaseTest;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.prestashop.test.helpers.BackofficeSession.loginToBackoffice;

/**
 * Read-only structure checks, so this class does not need exclusive access and can run alongside other tests.
 */
@Tag("regression")
@DisplayName("PrestaShop back office - International pages")
class InternationalStructureTest extends BaseTest {

    @Test
    @Disabled ("will be moved to check structure tests")
    @DisplayName("BO-INT-03 - International pages and tab structure.")
    void internationalPagesAndTabStructure(Page page) {
        loginToBackoffice(page).openLocalization()
                .openLocalizationTab().checkStructure()
                .openLanguages().checkStructure()
                .openCurrencies().checkStructure()
                .openGeolocation().checkStructure()
                .openLocations()
                .openZonesTab().checkStructure()
                .openCountries().checkStructure()
                .openStates().checkStructure()
                .openTaxes()
                .openTaxesTab().checkStructure()
                .openTaxRules().checkStructure()
                .openTranslations().checkStructure();
    }
}
