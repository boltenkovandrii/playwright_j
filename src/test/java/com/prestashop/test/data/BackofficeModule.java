package com.prestashop.test.data;

/**
 * Back office modules used by the tests.
 *
 * <p>The technical name identifies the module independently of the back office language: it is exposed in the
 * {@code data-tech-name} attribute of the module card. The readable name is what the user sees, and it is localized
 * (for example, "Cash on delivery (COD)" is shown as "Onder rembours" and "Bank transfer" as "Bankoverschrijving"
 * in Dutch), so it is resolved from the texts resources for the current locale.
 */
public enum BackofficeModule {

    CASH_ON_DELIVERY("ps_cashondelivery", "cashOnDelivery"),
    BANK_TRANSFER("ps_wirepayment", "bankTransfer"),
    THEME_CUSTOMIZATION("ps_themecusto", "themeCustomization"),
    BRAND_LIST("ps_brandlist", "brandList");

    private final String name;
    private final String readableName;

    BackofficeModule(String name, String readableName) {
        this.name = name;
        this.readableName = readableName;
    }

    /**
     * Technical module name, for example {@code ps_wirepayment}.
     */
    public String technicalName() {
        return name;
    }

    /**
     * Human-readable module name in the given back office language, for example "Bank transfer".
     */
    public String localizedName(String locale) {
        return Texts.get(locale, readableName);
    }
}
