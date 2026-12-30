package com.prestashop.test.pages.backoffice.catalog;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.backoffice.BaseBackofficePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.SPINBUTTON;
import static com.microsoft.playwright.options.AriaRole.TAB;
import static com.microsoft.playwright.options.AriaRole.TEXTBOX;

public class ProductEditPage extends BaseBackofficePage {

    // Creating a product redirects through the modal iframe before the top-level
    // edit page loads; slower CI runs can exceed the default 5s assertion timeout.
    private static final long LOAD_TIMEOUT = 15000L;

    private final String locale;
    private final Locator nameInput;
    private final Locator priceInput;
    private final Locator quantityInput;
    private final Locator saveButton;

    public ProductEditPage(Page page, String locale) {
        super(page, locale);
        this.locale = locale == null ? "en" : locale;
        nameInput = page.locator("input[id^='product_header_name']:visible");
        priceInput = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "retailPriceExcl")));
        quantityInput = page.getByRole(SPINBUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "quantityAdd")));
        saveButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "save")));
    }

    @Override
    public ProductEditPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(nameInput).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(LOAD_TIMEOUT));
        return this;
    }

    public ProductEditPage fillName(String name) {
        AllureArtifacts.screenshot(page, "Filling product name: " + name);
        nameInput.fill(name);
        nameInput.blur();
        return this;
    }

    public ProductEditPage fillPrice(String price) {
        AllureArtifacts.screenshot(page, "Filling product price: " + price);
        page.getByRole(TAB, new Page.GetByRoleOptions().setName(Texts.get(locale, "pricing"))).click();
        priceInput.fill(price);
        priceInput.blur();
        return this;
    }

    public ProductEditPage fillQuantity(String quantity) {
        AllureArtifacts.screenshot(page, "Filling product quantity: " + quantity);
        page.getByRole(TAB, new Page.GetByRoleOptions().setName(Texts.get(locale, "stocks"))).click();
        quantityInput.fill(quantity);
        quantityInput.blur();
        return this;
    }

    public ProductEditPage save() {
        AllureArtifacts.screenshot(page, "Saving product");
        saveButton.click();
        return this;
    }

    public String getPrice() {
        page.getByRole(TAB, new Page.GetByRoleOptions().setName(Texts.get(locale, "pricing"))).click();
        return priceInput.inputValue();
    }
}
