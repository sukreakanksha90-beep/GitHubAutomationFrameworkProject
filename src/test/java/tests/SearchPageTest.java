
package tests;

import base.BaseTest;
import pages.SearchPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchPageTest extends BaseTest {

    // TC16 - Search repositories using a keyword
    @Test
    public void verifyKeywordSearch() {

        SearchPage searchPage = new SearchPage(driver);

        searchPage.searchRepository("selenium");

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/search"),
                "Keyword search failed"
        );

        System.out.println("TC16: Keyword search passed!");
    }

    // TC17 - Search repository using exact repository name
    @Test
    public void verifyExactRepositorySearch() {

        SearchPage searchPage = new SearchPage(driver);

        searchPage.searchRepository("SeleniumHQ/selenium");

        Assert.assertTrue(
                searchPage.containsSearchText("SeleniumHQ"),
                "Exact repository was not found"
        );

        System.out.println("TC17: Exact repository search passed!");
    }

    // TC18 - Search using multiple keywords
    @Test
    public void verifyMultipleKeywordSearch() {

        SearchPage searchPage = new SearchPage(driver);

        searchPage.searchRepository("selenium java automation");

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/search"),
                "Multiple keyword search failed"
        );

        System.out.println("TC18: Multiple keyword search passed!");
    }

    // TC19 - Verify search results are displayed
    @Test
    public void verifySearchResultsDisplayed() {

        SearchPage searchPage = new SearchPage(driver);

        searchPage.searchRepository("selenium");

        Assert.assertTrue(
                searchPage.areResultsDisplayed(),
                "Search results are not displayed"
        );

        System.out.println("TC19: Search results displayed!");
    }

    // TC20 - Verify repository results contain matching names
    @Test
    public void verifyMatchingRepositoryNames() {

        SearchPage searchPage = new SearchPage(driver);

        searchPage.searchRepository("SeleniumHQ/selenium");

        Assert.assertTrue(
                searchPage.containsSearchText("SeleniumHQ/selenium"),
                "Matching repository name not found"
        );

        System.out.println("TC20: Matching repository name verified!");
    }

    // TC21 - Apply programming language filter
    @Test
    public void verifyLanguageFilter() {

        SearchPage searchPage = new SearchPage(driver);

        searchPage.searchByLanguage("selenium", "Java");

        Assert.assertTrue(
                driver.getCurrentUrl().contains("language%3AJava")
                        || driver.getCurrentUrl().contains("language:Java"),
                "Language filter was not applied"
        );

        System.out.println("TC21: Language filter applied!");
    }

    // TC22 - Sort repository search results
    @Test
    public void verifySortingByStars() {

        SearchPage searchPage = new SearchPage(driver);

        searchPage.sortByStars("selenium");

        Assert.assertTrue(
                driver.getCurrentUrl().contains("sort%3Astars")
                        || driver.getCurrentUrl().contains("sort:stars"),
                "Sorting by stars was not applied"
        );

        System.out.println("TC22: Sorting by stars applied!");
    }

    // TC23 - Verify no-results search scenario
    @Test
    public void verifyNoResultsSearch() {

        SearchPage searchPage = new SearchPage(driver);

        searchPage.searchRepository(
                "xyzabc9876543210_no_such_repository"
        );

        Assert.assertTrue(
                searchPage.isNoResultsDisplayed(),
                "No-results message was not displayed"
        );

        System.out.println("TC23: No-results scenario passed!");
    }
}
