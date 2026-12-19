package tests;

import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.PullRequestsPage;

import java.time.Duration;


public class PullRequestsTest extends BaseTest {
    WebDriverWait wait;
    public void openPullRequestsPage() {

        driver.get("https://github.com/SeleniumHQ/selenium/pulls");

        wait.until(
                org.openqa.selenium.support.ui.ExpectedConditions.urlContains("/pulls")
        );

        wait.until(
                org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(
                        org.openqa.selenium.By.cssSelector("main")
                )
        );
    }
    @Test
    public void verifyPullRequestsPage() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        PullRequestsPage page = new PullRequestsPage(driver);

        page.openPullRequestsPage();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/pulls"),
                "Pull Requests page did not open!"
        );
    }
    @Test
    public void verifyPullRequestsDisplayed() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        PullRequestsPage page = new PullRequestsPage(driver);

        page.openPullRequestsPage();

        Assert.assertTrue(page.arePullRequestsDisplayed());
    }

    @Test
    public void verifyOpenPullRequest() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        PullRequestsPage page = new PullRequestsPage(driver);

        page.openPullRequestsPage();
        page.openFirstPullRequest();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/pull/"),
                "Pull Request did not open!"
        );
    }
    @Test
    public void verifyPullRequestDetails() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        PullRequestsPage page = new PullRequestsPage(driver);

        page.openPullRequestsPage();
        page.openFirstPullRequest();

        String title = page.getPullRequestTitle();

        Assert.assertNotNull(title, "Pull Request title is missing!");
        Assert.assertFalse(title.trim().isEmpty(), "Pull Request title is empty!");
    }

    @Test
    public void verifyFailureScreenshot() {

        Assert.fail("Intentional failure to test screenshot capture");
    }
}
