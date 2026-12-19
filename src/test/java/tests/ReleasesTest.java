package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import pages.ReleasesPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ReleasesTest extends BaseTest {

    @Test
    public void verifyReleasesPage() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        ReleasesPage page = new ReleasesPage(driver);

        page.openReleasesPage();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/releases"),
                "Releases page did not open!"
        );
    }
    @Test
    public void verifyLatestReleaseDisplayed() {

        ReleasesPage page = new ReleasesPage(driver);

        page.openReleasesPage();

        Assert.assertTrue(
                page.isLatestReleaseDisplayed(),
                "Latest release is not displayed!"
        );
    }
    @Test
    public void verifyReleaseAssets() {

        ReleasesPage page = new ReleasesPage(driver);

        page.openReleasesPage();
        page.openReleaseAssets();

        Assert.assertTrue(
                driver.findElement(By.id("release-nightly"))
                        .getText().contains("Assets"),
                "Release assets are not displayed!"
        );
    }
}