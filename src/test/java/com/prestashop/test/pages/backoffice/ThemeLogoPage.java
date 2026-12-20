package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.base.AllureArtifacts;
import com.prestashop.test.data.Texts;

import java.nio.file.Path;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.ALERT;
import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static com.microsoft.playwright.options.AriaRole.HEADING;
import static com.microsoft.playwright.options.AriaRole.IMG;
import static com.microsoft.playwright.options.AriaRole.LINK;
import static java.util.regex.Pattern.compile;

public class ThemeLogoPage extends BaseBackofficePage {

    private static final long LOGO_RESOURCE_SECOND_MILLIS = 1000L;

    private final Locator heading;
    private final Locator headerLogo;
    private final Locator logoFileInput;
    private final Locator saveButton;
    private final Locator successAlert;

    public ThemeLogoPage(Page page, String locale) {
        super(page, locale);
        heading = page.getByRole(HEADING, new Page.GetByRoleOptions().setName(Texts.get(locale, "themeLogoHeading")).setLevel(1));
        headerLogo = page.getByRole(IMG, new Page.GetByRoleOptions().setName(Texts.get(locale, "headerLogo")));
        logoFileInput = page.locator("input[type='file']").first();
        saveButton = page.getByRole(BUTTON, new Page.GetByRoleOptions().setName(Texts.get(locale, "save"))).nth(1);
        successAlert = page.getByRole(ALERT).filter(new Locator.FilterOptions().setHasText(Texts.get(locale, "successful")));
    }

    @Override
    public ThemeLogoPage verifyLoaded() {
        super.verifyLoaded();
        assertThat(page).hasURL(compile(".*/improve/design/themes.*"));
        assertThat(heading).isVisible();
        return this;
    }

    public ThemeLogoPage checkStructure() {
        AllureArtifacts.screenshot(page, "Checking Theme and Logo structure");
        assertThat(headerLogo).isVisible();
        assertThat(page.getByText(Texts.get(locale, "myTheme"), new Page.GetByTextOptions().setExact(true))).isVisible();
        assertThat(page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(locale, "chooseLayouts")))).isVisible();
        return this;
    }

    public String headerLogoSource() {
        return headerLogo.getAttribute("src");
    }

    public ThemeLogoPage uploadHeaderLogo(Path logo) {
        AllureArtifacts.screenshot(page, "Uploading shop logo " + logo.getFileName());
        logoFileInput.setInputFiles(logo);
        return this;
    }

    public ThemeLogoPage saveLogo() {
        String previousLogoSource = headerLogoSource();
        // The AUT names an uploaded logo file after the current Unix second (e.g. logo-1797429192.jpg).
        // Saving another logo within the same second reuses the file name and leaves the logo resource missing.
        page.waitForTimeout(LOGO_RESOURCE_SECOND_MILLIS);
        saveButton.click();
        assertThat(headerLogo).not().hasAttribute("src", previousLogoSource);
        assertThat(successAlert).isVisible();
        return this;
    }

    public ThemeLogoPage verifyLayoutConfiguration() {
        assertThat(page.getByRole(LINK, new Page.GetByRoleOptions().setName(Texts.get(locale, "chooseLayouts")))).isVisible();
        return this;
    }
}
