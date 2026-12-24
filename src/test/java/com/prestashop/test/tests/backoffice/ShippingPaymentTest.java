package com.prestashop.test.tests.backoffice;

import com.microsoft.playwright.Page;
import com.prestashop.test.base.BaseTest;
import com.prestashop.test.data.BackofficeModule;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.backoffice.BankTransferConfigPage;
import com.prestashop.test.pages.backoffice.CarrierWizardPage;
import com.prestashop.test.pages.backoffice.CarriersPage;
import com.prestashop.test.pages.backoffice.ModuleManagerPage;
import com.prestashop.test.pages.backoffice.PaymentPreferencesPage;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Isolated;

import static com.prestashop.test.helpers.BackofficeSession.loginToBackoffice;
import static org.assertj.core.api.Assertions.assertThat;

@Isolated("Mutates globally shared shipping and payment settings")
@Tag("regression")
@DisplayName("PrestaShop back office - Shipping and payment")
class ShippingPaymentTest extends BaseTest {

    private static final String LOCALE = "en";
    private static final String ZONE = "Europe";
    private static final String CURRENCY = Texts.get(LOCALE, "euroCurrency");

    @Test
    @DisplayName("BO-SHIP-01 - Shipping carriers management.")
    void shippingCarriers(Page page) {
        String carrierName = "QA_SCENARIO_Carrier_" + uniqueSuffix();
        CarriersPage carriers = loginToBackoffice(page).openCarriers();
        carriers.checkStructure();

        CarrierWizardPage wizard = carriers.openNewCarrier()
                .submitEmptyGeneralSettingsAndCheckErrors()
                .fillGeneralSettings(carrierName, "QA 2-3 days")
                .nextToShippingLocations()
                .fillShippingLocations("100", ZONE, "5")
                .nextToSizeAndGroups()
                .nextToSummary()
                .verifySummary(carrierName, ZONE);

        try {
            carriers = wizard.finish();
            carriers.verifySuccessAlert(Texts.get(LOCALE, "successfulCreation")).verifyCarrierVisible(carrierName);

            CarrierWizardPage editor = carriers.openCarrierForEdit(carrierName);

            carriers = editor.setSpeedGrade("3")
                    .nextToShippingLocations()
                    .nextToSizeAndGroups()
                    .nextToSummary()
                    .finish();
            carriers.verifySuccessAlert(Texts.get(LOCALE, "successfulUpdate")).verifyCarrierVisible(carrierName);

            CarrierWizardPage reopened = carriers.openCarrierForEdit(carrierName);
            assertThat(reopened.speedGrade()).as("Updated speed grade should be displayed after reopening the carrier").isEqualTo("3");

            reopened.openCarriers().deleteCarrier(carrierName);
        } finally {
            new CarriersPage(page, LOCALE).cancelDeleteDialogIfVisible().openCarriers().deleteCarrierIfPresent(carrierName);
        }
    }

    @Test
    @DisplayName("BO-PAY-01 - Payment module enable and disable.")
    void paymentModuleEnableAndDisable(Page page) {
        //checking initial state of the Cash on delivery module
        ModuleManagerPage modules = loginToBackoffice(page).openModuleManager();
        modules.checkStructure().search(BackofficeModule.CASH_ON_DELIVERY);
        assertThat(modules.isEnabled(BackofficeModule.CASH_ON_DELIVERY)).as("Cash on delivery module should be enabled before the test").isTrue();

        // toggling the module twice to verify that both enable and disable actions work and are reflected in the UI
        try {
            modules.toggleAndVerifyNotification(BackofficeModule.CASH_ON_DELIVERY);
            modules.search(BackofficeModule.CASH_ON_DELIVERY);
            assertThat(modules.isEnabled(BackofficeModule.CASH_ON_DELIVERY)).as("Cash on delivery module should be disabled").isFalse();

            modules.toggleAndVerifyNotification(BackofficeModule.CASH_ON_DELIVERY);
            modules.search(BackofficeModule.CASH_ON_DELIVERY);
            assertThat(modules.isEnabled(BackofficeModule.CASH_ON_DELIVERY)).as("Cash on delivery module should be enabled again").isTrue();
        } finally {
            ModuleManagerPage restored = new ModuleManagerPage(page, LOCALE)
                    .refreshIfConfirmationRemains()
                    .openModuleManager()
                    .ensureEnabled(BackofficeModule.CASH_ON_DELIVERY);
            assertThat(restored.isEnabled(BackofficeModule.CASH_ON_DELIVERY)).as("Cash on delivery module should be enabled after cleanup").isTrue();
        }
    }

    @Test
    @DisplayName("BO-PAY-02 - Payment restrictions configuration.")
    void paymentRestrictions(Page page) {
        // checking the Bank transfer module currency restriction toggle
        PaymentPreferencesPage preferences = loginToBackoffice(page).openPaymentPreferences();
        preferences.checkStructure();
        boolean originalRestriction = preferences.currencyRestrictionChecked(CURRENCY, BackofficeModule.BANK_TRANSFER);
        try {
            preferences.toggleCurrencyRestriction(CURRENCY, BackofficeModule.BANK_TRANSFER)
                    .saveCurrencyRestrictions()
                    .verifySuccessAlert();
            assertThat(preferences.currencyRestrictionChecked(CURRENCY, BackofficeModule.BANK_TRANSFER))
                    .as("Changed Bank transfer currency restriction should be saved")
                    .isNotEqualTo(originalRestriction);

            assertThat(preferences.currencyRestrictionChecked(CURRENCY, BackofficeModule.BANK_TRANSFER))
                    .as("Changed Bank transfer currency restriction should persist after reload")
                    .isNotEqualTo(originalRestriction);
        } finally {
            PaymentPreferencesPage prefRestoration = new PaymentPreferencesPage(page, LOCALE).openPaymentPreferences();
            if (prefRestoration.currencyRestrictionChecked(CURRENCY, BackofficeModule.BANK_TRANSFER) != originalRestriction) {
                prefRestoration.toggleCurrencyRestriction(CURRENCY, BackofficeModule.BANK_TRANSFER)
                        .saveCurrencyRestrictions()
                        .verifySuccessAlert();
            }
            assertThat(prefRestoration.currencyRestrictionChecked(CURRENCY, BackofficeModule.BANK_TRANSFER))
                    .as("Bank transfer currency restriction should be restored to its original state")
                    .isEqualTo(originalRestriction);
        }
    }

    @Test
    @DisplayName("BO-PAY-03 - Bank transfer configuration.")
    void bankTransferConfiguration(Page page) {
        // Bank transfer account fields are updated with new unique values on every run and are NOT restored afterwards.
        // The AUT rejects empty values for these required fields, so the original (possibly empty) state cannot be reinstated.
        // The fields may be empty (clean environment) or hold values written by a previous run; both cases are handled the same way:
        // write new values, save, reload and verify that the new values are displayed.
        BankTransferConfigPage bankTransfer = loginToBackoffice(page).openBankTransferConfiguration();
        String suffix = uniqueSuffix();
        String owner = "QA_SCENARIO_Owner_" + suffix;
        String details = "QA_SCENARIO_Details_" + suffix;
        String address = "QA_SCENARIO_Address_" + suffix;

        bankTransfer.setAccountFields(owner, details, address).save().verifySettingsUpdated();
        assertThat(bankTransfer.accountOwner()).as("Changed account owner should be displayed after reload").isEqualTo(owner);
        assertThat(bankTransfer.accountDetails()).as("Changed account details should be displayed after reload").isEqualTo(details);
        assertThat(bankTransfer.bankAddress()).as("Changed bank address should be displayed after reload").isEqualTo(address);
    }

    @SuppressWarnings("checkstyle:MagicNumber")
    private String uniqueSuffix() {
        return UUID.randomUUID().toString().substring(0, 8);
    }
}
