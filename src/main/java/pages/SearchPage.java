
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SearchPage {

    WebDriver driver;
    WebDriverWait wait;

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Search GitHub repositories
    public void searchRepository(String searchText) {

        driver.findElement(By.tagName("body")).sendKeys("/");

        WebElement searchBox = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("input[placeholder='Search or jump to...']")
                )
        );

        searchBox.sendKeys(searchText);
        searchBox.sendKeys(Keys.ENTER);

        wait.until(ExpectedConditions.urlContains("/search"));
    }

    // Get search result page title
    public String getSearchPageTitle() {
        return driver.getTitle();
    }

    // Check whether search results are displayed
    public boolean areResultsDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("main")
                )
        ).isDisplayed();
    }

    // Check whether search results contain expected text
    public boolean containsSearchText(String expectedText) {

        WebElement main = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("main")
                )
        );

        return main.getText().toLowerCase()
                .contains(expectedText.toLowerCase());
    }

    // Apply programming language filter using GitHub search syntax
    public void searchByLanguage(String keyword, String language) {

        searchRepository(keyword + " language:" + language);
    }

    // Sort repositories by stars using GitHub search syntax
    public void sortByStars(String keyword) {

        searchRepository(keyword + " sort:stars");
    }

    // Check whether search returned no results
    public boolean isNoResultsDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(),'doesn’t match any repositories')]")
                )
        ).isDisplayed();
    }
}
