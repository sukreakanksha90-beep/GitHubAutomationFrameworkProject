
package tests;

import base.BaseTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class HomePageTest extends BaseTest {

    @Test
    public void verifyHomePageTitle() {

        HomePage homePage = new HomePage(driver);

        String title = homePage.getPageTitle();

        System.out.println("GitHub Homepage Title: " + title);

        Assert.assertTrue(
                title.toLowerCase().contains("github"),
                "Homepage title does not contain GitHub"
        );
    }

    @Test
    public void verifyLoginPageNavigation() {

        HomePage homePage = new HomePage(driver);

        homePage.clickSignIn();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/login"),
                "Login page did not open successfully"
        );
    }

    @Test
    public void verifyHomePageLogo() {

        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(
                homePage.isLogoDisplayed(),
                "GitHub logo is not displayed"
        );

        System.out.println("GitHub logo is displayed successfully!");
    }

    @Test
    public void verifyHomePageURL() {

        HomePage homePage = new HomePage(driver);

        String url = homePage.getCurrentURL();

        System.out.println("Current URL: " + url);

        Assert.assertTrue(
                url.contains("github.com"),
                "Incorrect GitHub website URL"
        );
    }


    @Test
    public void verifyRepositorySearch() {

        HomePage homePage = new HomePage(driver);

        homePage.searchGitHub("selenium");

        String currentURL = driver.getCurrentUrl();

        System.out.println("Search Results URL: " + currentURL);

        Assert.assertTrue(
                currentURL.contains("github.com/search"),
                "Repository search was not successful"
        );
    }

    @Test
    public void verifyRepositorySelection() {

        HomePage homePage = new HomePage(driver);

        homePage.searchGitHub("selenium");

        homePage.openFirstRepository();

        String currentURL = driver.getCurrentUrl();

        System.out.println("Repository URL: " + currentURL);

        Assert.assertTrue(
                currentURL.contains("SeleniumHQ/selenium"),
                "Repository page did not open successfully"
        );
    }

    @Test
    public void verifyIssuesNavigation() {

        HomePage homePage = new HomePage(driver);

        homePage.searchGitHub("selenium");

        homePage.openFirstRepository();

        homePage.openIssuesTab();

        String currentURL = driver.getCurrentUrl();

        System.out.println("Issues Page URL: " + currentURL);

        Assert.assertTrue(
                currentURL.contains("/issues"),
                "Issues page did not open successfully"
        );
    }

    @Test
    public void verifyPullRequestsNavigation() {

        HomePage homePage = new HomePage(driver);

        homePage.searchGitHub("selenium");

        homePage.openFirstRepository();

        homePage.openPullRequestsTab();

        String currentURL = driver.getCurrentUrl();

        System.out.println("Pull Requests URL: " + currentURL);

        Assert.assertTrue(
                currentURL.contains("/pulls"),
                "Pull Requests page did not open successfully"
        );
    }

    @Test
    public void verifyCodeTabNavigation() {

        HomePage homePage = new HomePage(driver);

        homePage.searchGitHub("selenium");

        homePage.openFirstRepository();

        homePage.openCodeTab();

        String currentURL = driver.getCurrentUrl();

        System.out.println("Code Tab URL: " + currentURL);

        Assert.assertTrue(
                currentURL.contains("SeleniumHQ/selenium"),
                "Code tab did not open successfully"
        );
    }

    @Test
    public void verifyReleasesNavigation() {

        HomePage homePage = new HomePage(driver);

        homePage.searchGitHub("selenium");

        homePage.openFirstRepository();

        homePage.openReleases();

        String currentURL = driver.getCurrentUrl();

        System.out.println("Releases Page URL: " + currentURL);

        Assert.assertTrue(
                currentURL.contains("/releases"),
                "Releases page did not open successfully"
        );
    }

    @Test
    public void verifyLatestReleaseNavigation() {

        HomePage homePage = new HomePage(driver);

        homePage.searchGitHub("selenium");

        homePage.openFirstRepository();

        homePage.openReleases();

        homePage.openLatestRelease();

        String currentURL = driver.getCurrentUrl();

        System.out.println("Latest Release URL: " + currentURL);

        Assert.assertTrue(
                driver.getCurrentUrl().contains("#release-selenium-4.55.0"),
                "Latest release was not expanded successfully"
        );
    }

    @Test
    public void verifyContributorsNavigation() {

        HomePage homePage = new HomePage(driver);

        homePage.searchGitHub("selenium");
        homePage.openFirstRepository();
        homePage.openContributors();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/graphs/contributors"),
                "Contributors page did not open"
        );

        System.out.println("Contributors page opened successfully!");
    }

    @Test
    public void verifyInsightsNavigation() {

        HomePage homePage = new HomePage(driver);

        homePage.searchGitHub("selenium");
        homePage.openFirstRepository();
        homePage.openInsightsTab();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/insights"),
                "Insights page did not open"
        );

        System.out.println("Insights page opened successfully!");
    }

    @Test
    public void verifyNewPullRequestPage() {

        driver.get("https://github.com/SeleniumHQ/selenium/pulls");

        HomePage homePage = new HomePage(driver);

        homePage.clickNewPullRequest();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.urlContains("/compare"));

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/compare"),
                "New Pull Request page did not open"
        );

        System.out.println("New Pull Request page opened successfully!");
    }

    @Test
    public void verifyDevelopersDropdown() {

        HomePage homePage = new HomePage(driver);

        homePage.openCertifications();

        System.out.println("Developers dropdown test completed!");
    }

    @Test
    public void verifyAboutPageNavigation() {

        HomePage homePage = new HomePage(driver);

        homePage.openAboutPage();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/about"),
                "About page did not open successfully"
        );

        System.out.println("About page opened successfully!");
    }
}
