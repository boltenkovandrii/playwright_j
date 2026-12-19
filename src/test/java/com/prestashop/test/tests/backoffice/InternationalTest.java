package com.prestashop.test.tests.backoffice;

import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.base.BaseTest;
import com.prestashop.test.pages.backoffice.LocalizationPage;
import com.prestashop.test.pages.backoffice.ZoneFormPage;
import com.prestashop.test.pages.backoffice.ZonesPage;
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
@Isolated("Mutates global localization settings and a zone that is shared with the storefront")
@Tag("regression")
@DisplayName("PrestaShop back office - International settings")
class InternationalTest extends BaseTest {

    private static final String DEMO_ZONE = "Central America/Antilla";
    private static final String QA_ZONE_PREFIX = "QA_SCENARIO_ZONE_";
    private static final int UNIQUE_SUFFIX_LENGTH = 8;

    @Test
    @DisplayName("BO-INT-01 - Change and restore the language identifier.")
    void changeAndRestoreLanguageIdentifier(Page page) {
        LocalizationPage localization = loginToBackoffice(page).openLocalization();
        String originalIdentifier = localization.getLanguageIdentifier();
        String changedIdentifier = "nl".equals(originalIdentifier) ? "en" : "nl";
        Throwable exception = null;
        try {
            localization.setLanguageIdentifier(changedIdentifier).saveAdvancedSettings().verifySuccessConfirmation();
            Assertions.assertEquals(changedIdentifier, localization.getLanguageIdentifier(),
                    "Language identifier should change after saving");
        } catch (Throwable t) {
            exception = t;
        } finally {
            if (exception != null) {
                AllureArtifacts.attachStackTrace("Original test failure", exception);
            }
            if (!originalIdentifier.equals(localization.getLanguageIdentifier())) {
                localization.setLanguageIdentifier(originalIdentifier).saveAdvancedSettings().verifySuccessConfirmation();
            }
            Assertions.assertEquals(originalIdentifier, localization.getLanguageIdentifier(), "Language identifier should be restored");
            if (exception != null) {
                throw new RuntimeException("Test failed with exception", exception);
            }
        }
    }

    @Test
    @DisplayName("BO-INT-02 - Change and restore a location setting.")
    void changeAndRestoreZoneName(Page page) {
        ZonesPage zones = loginToBackoffice(page).openLocations();
        ZoneFormPage editor = zones.openEditForZone(DEMO_ZONE);
        String originalName = editor.getName();
        String changedName = QA_ZONE_PREFIX + UUID.randomUUID().toString().substring(0, UNIQUE_SUFFIX_LENGTH);
        Throwable exception = null;
        try {
            ZonesPage updated = editor.setName(changedName).save().verifySuccessConfirmation();
            Assertions.assertEquals(changedName, updated.openEditForZone(changedName).getName(), "Zone name should change after saving");
        } catch (Throwable t) {
            exception = t;
        } finally {
            if (exception != null) {
                AllureArtifacts.attachStackTrace("Original test failure", exception);
            }
            zones = editor.openLocations();
            // Restore the original name if it was changed
            if (zones.isZoneVisible(changedName)) {
                zones.openEditForZone(changedName)
                        .setName(originalName)
                        .save()
                        .verifySuccessConfirmation()
                        .verifyZoneVisible(originalName);
            }
            if (exception != null) {
                throw new RuntimeException("Test failed with exception", exception);
            }
        }
    }
}
