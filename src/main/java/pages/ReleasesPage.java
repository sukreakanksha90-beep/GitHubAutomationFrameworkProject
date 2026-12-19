package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ReleasesPage {

    WebDriver driver;
    WebDriverWait wait;

    public ReleasesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openReleasesPage() {

        driver.get("https://github.com/SeleniumHQ/selenium/releases");

        wait.until(
                ExpectedConditions.urlContains("/releases")
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("main")
                )
        );
    }

    public boolean isLatestReleaseDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[@id='disclosure-panel-_R_4mlm5_']/github-ui-disclosure-content/div/div/div[2]/a/span")
                )
        ).isDisplayed();
    }

    public void openReleaseAssets() {

        WebElement assets = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[@id='release-nightly']/div/div/div/div[2]/div[2]/details-toggle/details/summary/span/span[1]")
                )
        );

        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", assets);

        wait.until(ExpectedConditions.elementToBeClickable(assets));

        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", assets);
    }
}