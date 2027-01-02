package com.prestashop.test.pages.backoffice;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.prestashop.test.components.BackofficeMenu;
import com.prestashop.test.data.BackofficeModule;
import com.prestashop.test.data.Texts;
import com.prestashop.test.pages.BasePage;
import com.prestashop.test.pages.backoffice.catalog.AttributesPage;
import com.prestashop.test.pages.backoffice.catalog.BrandsPage;
import com.prestashop.test.pages.backoffice.catalog.CategoriesPage;
import com.prestashop.test.pages.backoffice.catalog.DiscountsPage;
import com.prestashop.test.pages.backoffice.catalog.FilesPage;
import com.prestashop.test.pages.backoffice.catalog.MonitoringPage;
import com.prestashop.test.pages.backoffice.catalog.ProductListPage;
import com.prestashop.test.pages.backoffice.catalog.StockPage;
import com.prestashop.test.pages.backoffice.customers.AddressesPage;
import com.prestashop.test.pages.backoffice.customers.CustomersPage;
import com.prestashop.test.pages.backoffice.customerservice.CustomerServicePage;
import com.prestashop.test.pages.backoffice.customerservice.MerchandiseReturnsPage;
import com.prestashop.test.pages.backoffice.customerservice.OrderMessagesPage;
import com.prestashop.test.pages.backoffice.modules.ModuleManagerPage;
import com.prestashop.test.pages.backoffice.orders.CreditSlipsPage;
import com.prestashop.test.pages.backoffice.orders.DeliverySlipsPage;
import com.prestashop.test.pages.backoffice.orders.InvoicesPage;
import com.prestashop.test.pages.backoffice.orders.OrdersPage;
import com.prestashop.test.pages.backoffice.orders.ShoppingCartsPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.ALERT;

public class BaseBackofficePage extends BasePage<BaseBackofficePage> {

    protected final String locale;
    protected final BackofficeMenu menu;

    public BaseBackofficePage(Page page, String locale) {
        super(page);
        this.locale = locale == null ? "en" : locale;
        this.menu = new BackofficeMenu(page, this.locale);
    }

    @Override
    public BaseBackofficePage verifyLoaded() {
        assertThat(page.locator("body")).isVisible();
        return this;
    }

    public BaseBackofficePage setSidebarMenuExpanded(boolean expanded) {
        menu.setSidebarMenuExpanded(expanded);
        return this;
    }

    public ProductListPage openProducts() {
        menu.openProducts();
        return new ProductListPage(page, locale).verifyLoaded();
    }

    public CategoriesPage openCategories() {
        menu.openCategories();
        return new CategoriesPage(page, locale).verifyLoaded();
    }

    public MonitoringPage openMonitoring() {
        menu.openMonitoring();
        return new MonitoringPage(page, locale).verifyLoaded();
    }

    public AttributesPage openAttributesFeatures() {
        menu.openAttributesFeatures();
        return new AttributesPage(page, locale).verifyLoaded();
    }

    public BrandsPage openBrands() {
        menu.openBrands();
        return new BrandsPage(page, locale).verifyLoaded();
    }

    public FilesPage openFiles() {
        menu.openFiles();
        return new FilesPage(page, locale).verifyLoaded();
    }

    public DiscountsPage openDiscounts() {
        menu.openDiscounts();
        return new DiscountsPage(page, locale).verifyLoaded();
    }

    public StockPage openStock() {
        menu.openStock();
        return new StockPage(page, locale).verifyLoaded();
    }

    public OrdersPage openOrders() {
        menu.openOrders();
        return new OrdersPage(page, locale).verifyLoaded();
    }

    public InvoicesPage openInvoices() {
        menu.openInvoices();
        return new InvoicesPage(page, locale).verifyLoaded();
    }

    public CreditSlipsPage openCreditSlips() {
        menu.openCreditSlips();
        return new CreditSlipsPage(page, locale).verifyLoaded();
    }

    public DeliverySlipsPage openDeliverySlips() {
        menu.openDeliverySlips();
        return new DeliverySlipsPage(page, locale).verifyLoaded();
    }

    public ShoppingCartsPage openShoppingCarts() {
        menu.openShoppingCarts();
        return new ShoppingCartsPage(page, locale).verifyLoaded();
    }

    public ShopPreferencesPage openShopPreferences() {
        menu.openShopPreferences();
        return new ShopPreferencesPage(page, locale).verifyLoaded();
    }

    public CustomersPage openCustomers() {
        menu.openCustomers();
        return new CustomersPage(page, locale).verifyLoaded();
    }

    public AddressesPage openAddresses() {
        menu.openAddresses();
        return new AddressesPage(page, locale).verifyLoaded();
    }

    public CustomerServicePage openCustomerService() {
        menu.openCustomerService();
        return new CustomerServicePage(page, locale).verifyLoaded();
    }

    public OrderMessagesPage openOrderMessages() {
        menu.openOrderMessages();
        return new OrderMessagesPage(page, locale).verifyLoaded();
    }

    public MerchandiseReturnsPage openMerchandiseReturns() {
        menu.openMerchandiseReturns();
        return new MerchandiseReturnsPage(page, locale).verifyLoaded();
    }

    public AdvancedParametersInformationPage openAdvancedInformation() {
        menu.openAdvancedInformation();
        return new AdvancedParametersInformationPage(page, locale).verifyLoaded();
    }

    public AdvancedParametersPerformancePage openAdvancedPerformance() {
        menu.openAdvancedPerformance();
        return new AdvancedParametersPerformancePage(page, locale).verifyLoaded();
    }

    public AdvancedParametersEmailPage openAdvancedEmail() {
        menu.openAdvancedEmail();
        return new AdvancedParametersEmailPage(page, locale).verifyLoaded();
    }

    public ModuleManagerPage openModuleManager() {
        menu.openModuleManager();
        return new ModuleManagerPage(page, locale).verifyLoaded();
    }

    public CarriersPage openCarriers() {
        menu.openCarriers();
        return new CarriersPage(page, locale).verifyLoaded();
    }

    public PaymentPreferencesPage openPaymentPreferences() {
        menu.openPaymentPreferences();
        return new PaymentPreferencesPage(page, locale).verifyLoaded();
    }

    public BankTransferConfigPage openBankTransferConfiguration() {
        openModuleManager()
                .search(BackofficeModule.BANK_TRANSFER)
                .openConfiguration(BackofficeModule.BANK_TRANSFER);
        return new BankTransferConfigPage(page, locale).verifyLoaded();
    }

    public ThemeLogoPage openThemeLogo() {
        menu.openThemeLogo();
        return new ThemeLogoPage(page, locale).verifyLoaded();
    }

    public LocalizationPage openLocalization() {
        menu.openLocalization();
        return new LocalizationPage(page, locale).verifyLoaded();
    }

    public ZonesPage openLocations() {
        menu.openLocations();
        return new ZonesPage(page, locale).verifyLoaded();
    }

    public TaxesPage openTaxes() {
        menu.openTaxes();
        return new TaxesPage(page, locale).verifyLoaded();
    }

    public TranslationsPage openTranslations() {
        menu.openTranslations();
        return new TranslationsPage(page, locale).verifyLoaded();
    }

    protected Locator updateSuccessAlert() {
        return page.getByRole(ALERT).filter(new Locator.FilterOptions()
                .setHasText(Texts.get(locale, "updateSuccessful")));
    }

    public DashboardPage asDashboardPage() {
        return new DashboardPage(page, locale).verifyLoaded();
    }
}
