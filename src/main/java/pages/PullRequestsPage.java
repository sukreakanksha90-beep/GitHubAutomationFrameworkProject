package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class PullRequestsPage {

    WebDriver driver;
    WebDriverWait wait;

    public PullRequestsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openPullRequestsPage() {

        driver.get("https://github.com/SeleniumHQ/selenium/pulls");

        wait.until(
                ExpectedConditions.urlContains("/pulls")
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("main")
                )
        );
    }
    public boolean arePullRequestsDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("main")
                )
        ).isDisplayed();
    }

    public void openFirstPullRequest() {

        WebElement pullRequest = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//*[@id='_R_pl5m5_-list-view-node-_R_vpl5m5_']/div[1]/h3/a/span/span")
                )
        );

        pullRequest.click();

        wait.until(ExpectedConditions.urlContains("/pull/"));
    }

    public String getPullRequestTitle() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[@id='diff-comparison-viewer-container']/div/div[2]/header/div[1]/div[3]/div/div[1]/div/h1/span[1]")
                )
        ).getText();
    }
}