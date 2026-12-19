
package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Get homepage title
    public String getPageTitle() {
        return driver.getTitle();
    }

    public void clickSignIn() {

        WebElement signIn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/div[1]/div[2]/div[2]/react-partial/div/div/header/div[1]/div[2]/div/div/div[2]/div/a/span/span")
                )
        );

        signIn.click();

        wait.until(ExpectedConditions.urlContains("/login"));
    }

    // Verify GitHub logo
    public boolean isLogoDisplayed() {
        WebElement logo = driver.findElement(
                By.cssSelector("a[href='/'] svg")
        );

        return logo.isDisplayed();
    }

    // Get current URL
    public String getCurrentURL() {
        return driver.getCurrentUrl();
    }

    // Open GitHub search
    public void searchGitHub(String searchText) {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );

        driver.findElement(By.tagName("body")).sendKeys("/");

        WebElement searchField = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("input[placeholder='Search or jump to...']")
                )
        );

        searchField.sendKeys(searchText);
        searchField.sendKeys(Keys.ENTER);
    }

    public void openFirstRepository() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );

        WebElement repository = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("a[href='/SeleniumHQ/selenium']")
                )
        );

        repository.click();
    }

    public void openIssuesTab() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );

        WebElement issuesTab = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("span[data-content='Issues']")
                )
        );

        issuesTab.click();
    }

    public void openPullRequestsTab() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );

        WebElement pullRequestsTab = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//*[@id='js-repo-pjax-container']/react-partial/div/header/nav/ul/li[4]/a/span[2]")
                )
        );

        pullRequestsTab.click();

        wait.until(ExpectedConditions.urlContains("/pulls"));
    }

    public void openCodeTab() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );

        WebElement codeTab = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("a[href='/SeleniumHQ/selenium']")
                )
        );

        codeTab.click();

        wait.until(
                ExpectedConditions.urlToBe("https://github.com/SeleniumHQ/selenium")
        );
    }

    public void openReleases() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );

        WebElement releasesLink = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//*[@id='repos-split-pane-content']/div/div/div/div[2]/div[2]/div/div[2]/h2/span/a/span")
                )
        );

        Actions actions = new Actions(driver);

        actions.moveToElement(releasesLink).perform();

        wait.until(
                ExpectedConditions.elementToBeClickable(releasesLink)
        );

        releasesLink.click();

        wait.until(ExpectedConditions.urlContains("/releases"));
    }

    public void openLatestRelease() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );

        WebElement latestRelease = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//*[@id='disclosure-panel-_R_4mlm5_']/github-ui-disclosure-content/div/div/div[2]/a/span")
                )
        );

        Actions actions = new Actions(driver);
        actions.moveToElement(latestRelease).perform();

        wait.until(
                ExpectedConditions.elementToBeClickable(latestRelease)
        );

        latestRelease.click();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("release-selenium-4.55.0")
                )
        );
    }

    public void openContributors() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement contributors = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//*[@id='repos-split-pane-content']/div/div/div/div[2]/div[2]/div/div[5]/h2/span/a/span")
                )
        );

        new Actions(driver).moveToElement(contributors).perform();

        wait.until(ExpectedConditions.elementToBeClickable(contributors)).click();

        wait.until(ExpectedConditions.urlContains("/graphs/contributors"));
    }

    public void openInsightsTab() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement insights = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.cssSelector("a[data-tab-item='insights']")
                )
        );

        new Actions(driver).moveToElement(insights).perform();

        wait.until(ExpectedConditions.elementToBeClickable(insights)).click();

        wait.until(ExpectedConditions.urlContains("/insights"));
    }

    public void clickNewPullRequest() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement newPR = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[normalize-space()='New pull request']")
                )
        );

        newPR.click();
    }


    public void openCertifications() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement developers = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/div[1]/div[2]/div[2]/react-partial/div/div/header/div[1]/div[2]/div/nav/ul/li[2]/div/button")
                )
        );

        developers.click();

        System.out.println("Developers dropdown opened successfully!");
    }

    public void openAboutPage() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Scroll to the bottom using Actions
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.END).perform();

        // Wait for About link
        WebElement aboutLink = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("a[href='/about']")
                )
        );

        aboutLink.click();

        // Wait for About page
        wait.until(ExpectedConditions.urlContains("/about"));

        System.out.println("About page opened successfully!");
    }
}
