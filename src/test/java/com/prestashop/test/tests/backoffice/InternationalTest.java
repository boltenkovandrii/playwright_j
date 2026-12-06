package com.prestashop.test.tests.backoffice;

import com.microsoft.playwright.Page;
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

@Isolated("Mutates global localization settings and a zone that is shared with the storefront")
@Tag("regression")
@DisplayName("PrestaShop back office - International")
class InternationalTest extends BaseTest {

    private static final String DEMO_ZONE = "Central America/Antilla";
    private static final String QA_ZONE_PREFIX = "QA_SCENARIO_ZONE_";
    private static final int UNIQUE_SUFFIX_LENGTH = 8;

    @Test
    @DisplayName("BO-INT-01 - International localization settings.")
    void localizationSettingsAndSubSections(Page page) {
        LocalizationPage localization = loginToBackoffice(page).openLocalization();
        localization.checkStructure();
        changeAndRestoreLanguageIdentifier(localization);

        ZonesPage zones = localization.openLanguages()
                .checkStructure()
                .openCurrencies()
                .checkStructure()
                .openTaxes()
                .checkStructure()
                .openLocations()
                .checkStructure();
        changeAndRestoreZoneName(zones);

        zones.openCountries()
                .checkStructure()
                .openStates()
                .checkStructure();
    }

    private void changeAndRestoreLanguageIdentifier(LocalizationPage localization) {
        String originalIdentifier = localization.getLanguageIdentifier();
        String changedIdentifier = "nl".equals(originalIdentifier) ? "en" : "nl";
        try {
            localization.setLanguageIdentifier(changedIdentifier).saveAdvancedSettings().verifySuccessConfirmation();
            Assertions.assertEquals(changedIdentifier, localization.getLanguageIdentifier(), "Language identifier should change after saving");
        } finally {
            if (!originalIdentifier.equals(localization.getLanguageIdentifier())) {
                localization.setLanguageIdentifier(originalIdentifier).saveAdvancedSettings().verifySuccessConfirmation();
            }
            Assertions.assertEquals(originalIdentifier, localization.getLanguageIdentifier(),  "Language identifier should be restored");
        }
    }

    private void changeAndRestoreZoneName(ZonesPage zones) {
        ZoneFormPage editor = zones.openEditForZone(DEMO_ZONE);
        String originalName = editor.getName();
        String changedName = QA_ZONE_PREFIX + UUID.randomUUID().toString().substring(0, UNIQUE_SUFFIX_LENGTH);
        String currentName = originalName;
        try {
            ZonesPage updated = editor.setName(changedName).save().verifySuccessConfirmation();
            currentName = changedName;
            Assertions.assertEquals(changedName, updated.openEditForZone(changedName).getName(), "Zone name should change after saving");
        } finally {
            if (!currentName.equals(originalName)) {
                editor.openLocations()
                        .openEditForZone(currentName)
                        .setName(originalName)
                        .save()
                        .verifySuccessConfirmation()
                        .verifyZoneVisible(originalName);
            }
        }
    }
}
