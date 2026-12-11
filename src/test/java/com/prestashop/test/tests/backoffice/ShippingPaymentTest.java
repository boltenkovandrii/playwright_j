package com.prestashop.test.tests.backoffice;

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
    private static final String ZONE = "Europe";
    private static final String COD_MODULE = Texts.get(LOCALE, "cashOnDelivery");
    private static final String COD_TECHNICAL_NAME = "ps_cashondelivery";
    private static final String CURRENCY = Texts.get(LOCALE, "euroCurrency");
    private static final String BANK_TRANSFER_TECHNICAL_NAME = "ps_wirepayment";

    @Test
    @DisplayName("BO-SHIP-01 - Shipping carriers management.")
    void shippingCarriers(Page page) {
        String carrierName = "QA_SCENARIO_Carrier_" + uniqueSuffix();
        CarriersPage carriers = loginToBackoffice(page).openCarriers();
        carriers.checkStructure();

        CarrierWizardPage wizard = carriers.openNewCarrier()
                .submitEmptyGeneralSettings()
                .fillGeneralSettings(carrierName, "QA 2-3 days")
                .nextToShippingLocations()
                .fillShippingLocations("100", ZONE, "5")
                .nextToSizeAndGroups()
                .nextToSummary()
                .verifySummary(carrierName, ZONE);

        carriers = wizard.finish();
        carriers.verifySuccessAlert(Texts.get(LOCALE, "successfulCreation")).verifyCarrierVisible(carrierName);

        try {
            CarrierWizardPage editor = carriers.openCarrierForEdit(carrierName);
            String originalGrade = editor.speedGrade();
            String updatedGrade = "5".equals(originalGrade) ? "3" : "5";

            carriers = editor.setSpeedGrade(updatedGrade)
                    .nextToShippingLocations()
                    .nextToSizeAndGroups()
                    .nextToSummary()
                    .finish();
            carriers.verifySuccessAlert(Texts.get(LOCALE, "successfulUpdate")).verifyCarrierVisible(carrierName);

            CarrierWizardPage reopened = carriers.openCarrierForEdit(carrierName);
            Assertions.assertEquals(updatedGrade, reopened.speedGrade(), "Updated speed grade should be displayed after reopening the carrier");

            reopened.openCarriers().deleteCarrier(carrierName);
        } finally {
            new CarriersPage(page, LOCALE).cancelDeleteDialogIfVisible().openCarriers().deleteCarrierIfPresent(carrierName);
        }
    }

    @Test
    @DisplayName("BO-PAY-01 - Payment methods management.")
    void paymentMethods(Page page) {
        ModuleManagerPage modules = loginToBackoffice(page).openModuleManager();
        modules.checkStructure().search(COD_MODULE);
        Assertions.assertTrue(modules.isEnabled(COD_MODULE), "Cash on delivery module should be enabled before the test");

        try {
            modules.toggleAndVerifyNotification(COD_MODULE, COD_TECHNICAL_NAME);
            modules.search(COD_MODULE);
            Assertions.assertFalse(modules.isEnabled(COD_MODULE), "Cash on delivery module should be disabled");

            modules.toggleAndVerifyNotification(COD_MODULE, COD_TECHNICAL_NAME);
            modules.search(COD_MODULE);
            Assertions.assertTrue(modules.isEnabled(COD_MODULE), "Cash on delivery module should be enabled again");
        } finally {
            ModuleManagerPage restored = new ModuleManagerPage(page, LOCALE)
                    .refreshIfConfirmationRemains()
                    .openModuleManager()
                    .ensureEnabled(COD_MODULE);
            Assertions.assertTrue(restored.isEnabled(COD_MODULE), "Cash on delivery module should be enabled after cleanup");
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
            PaymentPreferencesPage restored = new PaymentPreferencesPage(page, LOCALE)
                    .openPaymentPreferences()
                    .ensureCurrencyRestriction(CURRENCY, BANK_TRANSFER_TECHNICAL_NAME, originalRestriction);
            Assertions.assertEquals(originalRestriction, restored.currencyRestrictionChecked(CURRENCY, BANK_TRANSFER_TECHNICAL_NAME),
                    "Bank transfer currency restriction should be restored to its original state");
        }

        // Bank transfer account fields are updated with new unique values on every run and are NOT restored afterwards.
        // The AUT rejects empty values for these required fields, so the original (possibly empty) state cannot be reinstated.
        // The fields may be empty (clean environment) or hold values written by a previous run; both cases are handled the same way:
        // write new values, save, reload and verify that the new values are displayed.
        BankTransferConfigPage bankTransfer = new BankTransferConfigPage(page, LOCALE).openBankTransferConfiguration();
        String suffix = uniqueSuffix();
        String owner = "QA_SCENARIO_Owner_" + suffix;
        String details = "QA_SCENARIO_Details_" + suffix;
        String address = "QA_SCENARIO_Address_" + suffix;

        bankTransfer.setAccountFields(owner, details, address).save().verifySettingsUpdated();
        Assertions.assertEquals(owner, bankTransfer.accountOwner(), "Changed account owner should be displayed after reload");
        Assertions.assertEquals(details, bankTransfer.accountDetails(), "Changed account details should be displayed after reload");
        Assertions.assertEquals(address, bankTransfer.bankAddress(), "Changed bank address should be displayed after reload");
    }

    @SuppressWarnings("checkstyle:MagicNumber")
    private String uniqueSuffix() {
        return UUID.randomUUID().toString().substring(0, 8);
    }
}
