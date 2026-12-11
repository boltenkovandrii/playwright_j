package com.prestashop.test.tests.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.BaseTest;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.backoffice.BankTransferConfigPage;
import com.prestashop.test.pages.backoffice.CarrierWizardPage;
import com.prestashop.test.pages.backoffice.CarriersPage;
import com.prestashop.test.pages.backoffice.ModuleManagerPage;
import com.prestashop.test.pages.backoffice.PaymentPreferencesPage;
import java.util.UUID;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Isolated;

import static com.prestashop.test.helpers.BackofficeSession.loginToBackoffice;

@Isolated("Mutates globally shared shipping and payment settings")
@Tag("regression")
@DisplayName("PrestaShop back office - Shipping and payment")
class ShippingPaymentTest extends BaseTest {

    private static final String LOCALE = "en";
    private static final String CARRIER_PREFIX = "QA_SCENARIO_Carrier_";
    private static final String TRANSIT_TIME = "QA 2-3 days";
    private static final String UPPER_RANGE = "100";
    private static final String ZONE = "Europe";
    private static final String FEE = "5";
    private static final String SPEED_GRADE = "5";
    private static final String ALTERNATIVE_SPEED_GRADE = "3";
    private static final String COD_MODULE = "Cash on delivery (COD)";
    private static final String CURRENCY = "Euro (EUR)";
    private static final String BANK_TRANSFER_TECHNICAL_NAME = "ps_wirepayment";
    private static final int UNIQUE_SUFFIX_LENGTH = 8;

    @Test
    @DisplayName("BO-SHIP-01 - Shipping carriers management.")
    void shippingCarriers(Page page) {
        String carrierName = CARRIER_PREFIX + uniqueSuffix();
        CarriersPage carriers = loginToBackoffice(page).openCarriers();
        carriers.checkStructure();

        CarrierWizardPage wizard = carriers.openNewCarrier()
                .submitEmptyGeneralSettings()
                .fillGeneralSettings(carrierName, TRANSIT_TIME)
                .nextToShippingLocations()
                .fillShippingLocations(UPPER_RANGE, ZONE, FEE)
                .nextToSizeAndGroups()
                .nextToSummary()
                .verifySummary(carrierName, ZONE);

        carriers = wizard.finish();
        carriers.verifySuccessAlert(Texts.get(LOCALE, "successfulCreation")).verifyCarrierVisible(carrierName);

        try {
            CarrierWizardPage editor = carriers.openCarrierForEdit(carrierName);
            String originalGrade = editor.speedGrade();
            String updatedGrade = SPEED_GRADE.equals(originalGrade) ? ALTERNATIVE_SPEED_GRADE : SPEED_GRADE;

            carriers = editor.setSpeedGrade(updatedGrade)
                    .nextToShippingLocations()
                    .nextToSizeAndGroups()
                    .nextToSummary()
                    .finish();
            carriers.verifySuccessAlert(Texts.get(LOCALE, "successfulUpdate")).verifyCarrierVisible(carrierName);

            CarrierWizardPage reopened = carriers.openCarrierForEdit(carrierName);
            Assertions.assertEquals(updatedGrade, reopened.speedGrade(), "Updated speed grade should be displayed after reopening the carrier");
            carriers = reopened.openCarriers();

            Assertions.assertTrue(carriers.deleteCarrier(carrierName), "The created carrier should be available for deletion");
            carriers.verifySuccessAlert(Texts.get(LOCALE, "successfulDeletion")).verifyCarrierNotVisible(carrierName);
        } finally {
            removeCarrierIfPresent(page, carrierName);
        }
    }

    @Test
    @DisplayName("BO-PAY-01 - Payment methods management.")
    void paymentMethods(Page page) {
        ModuleManagerPage modules = loginToBackoffice(page).openModuleManager();
        modules.checkStructure().search(COD_MODULE);
        Assertions.assertTrue(modules.isEnabled(COD_MODULE), "Cash on delivery module should be enabled before the test");

        try {
            modules.toggle(COD_MODULE, actionNotification(Texts.get(LOCALE, "disable")));
            modules.search(COD_MODULE);
            Assertions.assertFalse(modules.isEnabled(COD_MODULE), "Cash on delivery module should be disabled");

            modules.toggle(COD_MODULE, actionNotification(Texts.get(LOCALE, "enable")));
            modules.search(COD_MODULE);
            Assertions.assertTrue(modules.isEnabled(COD_MODULE), "Cash on delivery module should be enabled again");
        } finally {
            ensureModuleEnabled(page, COD_MODULE);
        }

        PaymentPreferencesPage preferences = new PaymentPreferencesPage(page, LOCALE).openPaymentPreferences();
        preferences.checkStructure();
        boolean originalRestriction = preferences.currencyRestrictionChecked(CURRENCY, BANK_TRANSFER_TECHNICAL_NAME);
        try {
            preferences.toggleCurrencyRestriction(CURRENCY, BANK_TRANSFER_TECHNICAL_NAME)
                    .saveCurrencyRestrictions()
                    .verifySuccessAlert();
            Assertions.assertNotEquals(originalRestriction, preferences.currencyRestrictionChecked(CURRENCY, BANK_TRANSFER_TECHNICAL_NAME),
                    "Changed Bank transfer currency restriction should be saved");

            preferences.reload();
            Assertions.assertNotEquals(originalRestriction, preferences.currencyRestrictionChecked(CURRENCY, BANK_TRANSFER_TECHNICAL_NAME),
                    "Changed Bank transfer currency restriction should persist after reload");
        } finally {
            restoreCurrencyRestriction(page, originalRestriction);
        }

        BankTransferConfigPage bankTransfer = new BankTransferConfigPage(page, LOCALE).openBankTransferConfiguration();
        String originalOwner = bankTransfer.accountOwner();
        String originalDetails = bankTransfer.accountDetails();
        String originalAddress = bankTransfer.bankAddress();
        assertBankTransferPrecondition(bankTransfer);
        try {
            String suffix = uniqueSuffix();
            String owner = "QA_SCENARIO_Owner_" + suffix;
            String details = "QA_SCENARIO_Details_" + suffix;
            String address = "QA_SCENARIO_Address_" + suffix;

            bankTransfer.setAccountFields(owner, details, address)
                    .save()
                    .verifySettingsUpdated();
            bankTransfer.reload();
            Assertions.assertEquals(owner, bankTransfer.accountOwner(), "Changed account owner should be displayed after reload");
            Assertions.assertEquals(details, bankTransfer.accountDetails(), "Changed account details should be displayed after reload");
            Assertions.assertEquals(address, bankTransfer.bankAddress(), "Changed bank address should be displayed after reload");
        } finally {
            restoreBankTransferFields(page, originalOwner, originalDetails, originalAddress);
        }
    }

    private void assertBankTransferPrecondition(BankTransferConfigPage bankTransfer) {
        // The AUT rejects empty values for these required Bank transfer fields, so the recorded
        // baseline must be non-empty for the test to restore it. A previous investigation run on
        // the local demo filled these fields with QA_SCENARIO_ values.
        Assertions.assertFalse(bankTransfer.accountOwner().isBlank(), "Bank transfer account owner precondition should be non-empty");
        Assertions.assertFalse(bankTransfer.accountDetails().isBlank(), "Bank transfer account details precondition should be non-empty");
        Assertions.assertFalse(bankTransfer.bankAddress().isBlank(), "Bank transfer bank address precondition should be non-empty");
    }

    private void removeCarrierIfPresent(Page page, String carrierName) {
        Locator dialog = page.locator("#popup_container");
        if (dialog.isVisible()) {
            page.locator("#popup_cancel").click();
        }
        CarriersPage carriers = new CarriersPage(page, LOCALE).openCarriers();
        if (carriers.isCarrierVisible(carrierName) && carriers.deleteCarrier(carrierName)) {
            carriers.verifySuccessAlert(Texts.get(LOCALE, "successfulDeletion")).verifyCarrierNotVisible(carrierName);
        }
    }

    private void ensureModuleEnabled(Page page, String moduleName) {
        Locator dialog = page.locator("div[role='dialog'][aria-modal=true]");
        if (dialog.isVisible()) {
            page.reload();
        }
        ModuleManagerPage modules = new ModuleManagerPage(page, LOCALE).openModuleManager();
        modules.search(moduleName);
        if (!modules.isEnabled(moduleName)) {
            modules.toggle(moduleName);
            modules.search(moduleName);
        }
        Assertions.assertTrue(modules.isEnabled(moduleName), moduleName + " should be enabled after cleanup");
    }

    private void restoreCurrencyRestriction(Page page, boolean originalRestriction) {
        PaymentPreferencesPage preferences = new PaymentPreferencesPage(page, LOCALE).openPaymentPreferences();
        if (preferences.currencyRestrictionChecked(CURRENCY, BANK_TRANSFER_TECHNICAL_NAME) != originalRestriction) {
            preferences.toggleCurrencyRestriction(CURRENCY, BANK_TRANSFER_TECHNICAL_NAME)
                    .saveCurrencyRestrictions()
                    .verifySuccessAlert();
        }
        preferences.reload();
        Assertions.assertEquals(originalRestriction,
                preferences.currencyRestrictionChecked(CURRENCY, BANK_TRANSFER_TECHNICAL_NAME),
                "Bank transfer currency restriction should be restored to its original state");
    }

    private void restoreBankTransferFields(Page page, String owner, String details, String address) {
        BankTransferConfigPage bankTransfer = new BankTransferConfigPage(page, LOCALE).openBankTransferConfiguration();
        if (!bankTransfer.hasAccountFields(owner, details, address)) {
            bankTransfer.setAccountFields(owner, details, address)
                    .save()
                    .verifySettingsUpdated();
        }
        bankTransfer.reload();
        Assertions.assertEquals(owner, bankTransfer.accountOwner(), "Bank transfer account owner should be restored");
        Assertions.assertEquals(details, bankTransfer.accountDetails(), "Bank transfer account details should be restored");
        Assertions.assertEquals(address, bankTransfer.bankAddress(), "Bank transfer bank address should be restored");
    }

    private String actionNotification(String action) {
        return Texts.get(LOCALE, "moduleActionSucceeded").formatted(action, Texts.get(LOCALE, "codModuleTechnicalName"));
    }

    private String uniqueSuffix() {
        return UUID.randomUUID().toString().substring(0, UNIQUE_SUFFIX_LENGTH);
    }
}
