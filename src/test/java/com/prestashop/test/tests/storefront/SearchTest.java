package com.prestashop.test.tests.storefront;

import com.microsoft.playwright.Page;
import com.prestashop.test.base.BaseTest;
import com.prestashop.test.pages.storefront.HomePage;
import com.prestashop.test.pages.storefront.SearchResultsPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.prestashop.test.data.TestData.PRODUCT_T_SHIRT;

@Tag("regression")
@DisplayName("PrestaShop storefront - Search")
class SearchTest extends BaseTest {

    @Test
    @DisplayName("SRCH-01 - Search by full product name.")
    void searchByFullProductName(Page page) {
        new HomePage(page, "en")
                .open()
                .search(PRODUCT_T_SHIRT)
                .checkStructure()
                .verifyProductsMatch(PRODUCT_T_SHIRT)
                .checkResultCount(1);
    }

    @Test
    @DisplayName("SRCH-02 - Search by partial product name.")
    @SuppressWarnings("checkstyle:MagicNumber")
    void searchByPartialProductName(Page page) {
        new HomePage(page, "en")
                .open()
                .search("Hummingbird")
                .checkStructure()
                .verifyProductsMatch("Hummingbird")
                .checkResultCount(5);
    }

    @Test
    @DisplayName("SRCH-03 - Search with no matching results.")
    @SuppressWarnings("checkstyle:MagicNumber")
    void searchWithNoMatchingResults(Page page) {
        new HomePage(page, "en")
                .open()
                .search("zzzz-no-match-12345")
                .checkStructure()
                .checkResultCount(0)
                .checkNoMatches()
                .search("Hummingbird")
                .checkResultCount(5);
    }

    @Test
    @DisplayName("SRCH-04 - Search from catalog page.")
    @SuppressWarnings("checkstyle:MagicNumber")
    void searchFromCatalogPage(Page page) {
        new HomePage(page, "en")
                .open()
                .openCategory("Clothes")
                .search("Hummingbird")
                .checkStructure()
                .verifyProductsMatch("Hummingbird")
                .checkResultCount(5);
    }

    @Test
    @DisplayName("SRCH-05 - Navigate through search pagination.")
    @SuppressWarnings("checkstyle:MagicNumber")
    void navigateSearchPagination( Page page) {
        // don't have enough products, so using workaround to check pagination
        HomePage home = new HomePage(page, "en").open();
        SearchResultsPage searchResults = home.openSearchResults("home", null, null);
        searchResults.checkPaginationVisible(false);

        searchResults = home.openSearchResults("home", 8, null);
        searchResults.checkResultCount(8).checkPaginationVisible(true);

        searchResults.goToPage(2).checkResultCount(3).checkPaginationVisible(true);
    }

}
