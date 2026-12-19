package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class IssuesPage {

    WebDriver driver;
    WebDriverWait wait;

    public IssuesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openIssuesPage() {

        driver.get("https://github.com/SeleniumHQ/selenium/issues");

        wait.until(
                org.openqa.selenium.support.ui.ExpectedConditions.urlContains("/issues")
        );

        wait.until(
                org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(
                        org.openqa.selenium.By.cssSelector("main")
                )
        );


    }

    public boolean areIssuesDisplayed() {

        return wait.until(
                org.openqa.selenium.support.ui.ExpectedConditions
                        .visibilityOfElementLocated(
                                org.openqa.selenium.By.xpath(
                                        "//*[@id='_R_6jqkqm5_-list-view-node-_R_7ujqkqm5_']/div[1]/h3/a"
                                )
                        )
        ).isDisplayed();
    }

    public String getIssueTitle() {

        return wait.until(
                org.openqa.selenium.support.ui.ExpectedConditions
                        .visibilityOfElementLocated(
                                org.openqa.selenium.By.xpath(
                                        "//*[@id='_R_6jqkqm5_-list-view-node-_R_7ujqkqm5_']/div[1]/h3/a"
                                )
                        )
        ).getText();
    }

    public void openFirstIssue() {

        WebElement issue = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//*[@id='_R_6jqkqm5_-list-view-node-_R_7ujqkqm5_']/div[1]/h3/a")
                )
        );

        issue.click();

        wait.until(ExpectedConditions.urlContains("/issues/"));
    }

    public boolean areIssueDetailsDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("main")
                )
        ).getText().length() > 0;
    }

    public boolean areIssueLabelsDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[@id='repo-content-pjax-container']/react-app/div/div/div/div/div[2]/div/div/div/div/div[8]/div/div[2]/div/div[2]/div[1]/div[2]/div[2]/div/a[1]/span/span/span")
                )
        ).isDisplayed();
    }

    public void searchIssues(String keyword) {

        WebElement searchBox = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("issues-index-filter-input")
                )
        );

        searchBox.click();
        searchBox.sendKeys(Keys.CONTROL, "a");
        searchBox.sendKeys(keyword);
        System.out.println("Search box value: " + searchBox.getAttribute("value"));
        searchBox.sendKeys(Keys.ENTER);

        System.out.println("Search box value: " +
                searchBox.getAttribute("value"));
    }
}