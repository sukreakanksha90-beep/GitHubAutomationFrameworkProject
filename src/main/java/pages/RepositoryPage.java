
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class RepositoryPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public RepositoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Open Selenium repository
    public void openRepository() {

        driver.get("https://github.com/SeleniumHQ/selenium");

        wait.until(ExpectedConditions.urlContains(
                "github.com/SeleniumHQ/selenium"
        ));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("main")
        ));
    }

    // Get repository name
    public String getRepositoryName() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("a[data-testid='repo-name-link']")
                )
        ).getText();
    }

    // Get repository description
    public String getDescription() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[@id='repos-split-pane-content']/div/div/div/div[2]/div[2]/div/div[1]/p")
                )
        ).getText();
    }

    // Get repository owner
    public String getOwnerName() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[@id='js-repo-pjax-container']/react-partial/div/header/div[1]/div[1]/nav/ol/li[1]/a/span")
                )
        ).getText();
    }

    // Get star count
    public String getStarCount() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[@id='repos-split-pane-content']/div/div/header/div[1]/div[1]/div/div[2]/ul/li[4]/a/span")
                )
        ).getText();
    }

    // Get fork count
    public String getForkCount() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[@id='repos-split-pane-content']/div/div/header/div[1]/div[1]/div/div[2]/ul/li[3]/a/span/span[2]")
                )
        ).getText();
    }

    // Open Code tab
    public void openCodeTab() {
        WebElement codeTab = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[data-tab-item='code']")));
        codeTab.click();

        wait.until(ExpectedConditions.urlContains("/SeleniumHQ/selenium"));
    }

    // Check repository files
    public boolean areFilesDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[@id='folder-row-5']/td[2]/div/div/div/div/a")
                )
        ).isDisplayed();
    }

    // Open a folder
    public void openFolder() {

        WebElement folder = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//*[@id='folder-row-4']/td[2]/div/div/div/div/a")
                )
        );

        folder.click();

        wait.until(ExpectedConditions.urlContains("/tree/"));
    }

    // Open a file
    public void openFile() {

        WebElement file = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//*[@id='folder-row-38']/td[2]/div/div/div/div/a")
                )
        );

        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].scrollIntoView({block: 'center'});",
                        file
                );

        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", file);

        wait.until(ExpectedConditions.urlContains("/blob/"));


    }

    // Open Insights
    public void openInsights() {
        WebElement insights = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[data-tab-item='insights']")));
        insights.click();

        wait.until(ExpectedConditions.urlContains("/insights"));
    }

    // Open Contributors
    public void openContributors() {
        driver.get("https://github.com/SeleniumHQ/selenium/graphs/contributors");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("main")));
    }

    // Get contributor heading
    public String getContributorHeading() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[normalize-space()='Contributors']")
                )
        ).getText();
    }
}
