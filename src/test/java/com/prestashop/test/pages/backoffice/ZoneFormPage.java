package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.TEXTBOX;
import static java.util.regex.Pattern.compile;

public class ZoneFormPage extends BaseBackofficePage {

    private final Locator nameInput;
    private final Locator saveButton;

    public ZoneFormPage(Page page, String locale) {
        super(page, locale);
        nameInput = page.getByRole(TEXTBOX, new Page.GetByRoleOptions().setName("zone_name input").setExact(true));
        saveButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(this.locale, "save")).setExact(true));
    }

    @Override
    public ZoneFormPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/improve/international/zones/\\d+/edit.*"));
        assertThat(nameInput).isVisible();
        return this;
    }

    public String getName() {
        return nameInput.inputValue();
    }

    public ZoneFormPage setName(String name) {
        AllureArtifacts.screenshot(page, "Setting zone name to " + name);
        nameInput.fill(name);
        return this;
    }

    public ZonesPage save() {
        AllureArtifacts.screenshot(page, "Saving zone");
        saveButton.click();
        return new ZonesPage(page, locale).verifyLoaded();
    }
}
