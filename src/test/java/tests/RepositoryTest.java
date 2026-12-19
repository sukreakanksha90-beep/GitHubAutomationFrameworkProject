
package tests;

import base.BaseTest;
import pages.RepositoryPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RepositoryTest extends BaseTest {

    // TC24: Verify repository opens successfully
    @Test
    public void verifyRepositoryOpens() {
        RepositoryPage page = new RepositoryPage(driver);
        page.openRepository();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("SeleniumHQ/selenium"),
                "Repository did not open"
        );
    }

    // TC25: Verify repository name
    @Test
    public void verifyRepositoryName() {
        RepositoryPage page = new RepositoryPage(driver);
        page.openRepository();

        Assert.assertEquals(
                page.getRepositoryName(),
                "selenium",
                "Repository name is incorrect"
        );
    }

    // TC26: Verify repository description
    @Test
    public void verifyRepositoryDescription() {
        RepositoryPage page = new RepositoryPage(driver);
        page.openRepository();

        String description = page.getDescription();

        Assert.assertFalse(
                description.trim().isEmpty(),
                "Repository description is missing"
        );
    }

    // TC27: Verify repository owner
    @Test
    public void verifyRepositoryOwner() {
        RepositoryPage page = new RepositoryPage(driver);
        page.openRepository();

        Assert.assertEquals(
                page.getOwnerName(),
                "SeleniumHQ",
                "Repository owner is incorrect"
        );
    }

    // TC28: Verify star count is displayed
    @Test
    public void verifyStarCount() {
        RepositoryPage page = new RepositoryPage(driver);
        page.openRepository();

        Assert.assertFalse(
                page.getStarCount().trim().isEmpty(),
                "Star count is not displayed"
        );String starCount = page.getStarCount();

        System.out.println("Repository Star Count: " + starCount);

        Assert.assertFalse(
                starCount.trim().isEmpty(),
                "Star count is not displayed"
        );

    }

    // TC29: Verify fork count is displayed
    @Test
    public void verifyForkCount() {
        RepositoryPage page = new RepositoryPage(driver);
        page.openRepository();

        String forkCount = page.getForkCount();

        System.out.println("Repository Fork Count: " + forkCount);

        Assert.assertFalse(
                forkCount.trim().isEmpty(),
                "Fork count is not displayed"
        );
    }

    // TC30: Verify Code tab navigation
    @Test
    public void verifyCodeTab() {
        RepositoryPage page = new RepositoryPage(driver);
        page.openRepository();
        page.openCodeTab();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("SeleniumHQ/selenium"),
                "Code tab did not open"
        );

        System.out.println("TC30: Code tab opened successfully!");
    }

    // TC31: Verify repository files are displayed
    @Test
    public void verifyRepositoryFiles() {
        RepositoryPage page = new RepositoryPage(driver);
        page.openRepository();

        Assert.assertTrue(
                page.areFilesDisplayed(),
                "Repository files are not displayed"
        );
    }

    // TC32: Verify folder navigation
    @Test
    public void verifyFolderNavigation() {
        RepositoryPage page = new RepositoryPage(driver);
        page.openRepository();
        page.openFolder();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/tree/"),
                "Folder did not open"
        );
    }

    // TC33: Verify README file opens
    @Test
    public void verifyReadmeFile() {
        RepositoryPage page = new RepositoryPage(driver);
        page.openRepository();
        page.openFile();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/blob/"),
                "README file did not open"
        );
    }

    // TC34: Verify Insights navigation
    @Test
    public void verifyInsightsNavigation() {
        RepositoryPage page = new RepositoryPage(driver);
        page.openRepository();
        page.openInsights();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/insights"),
                "Insights page did not open"
        );
    }

    // TC35: Verify Contributors section
    @Test
    public void verifyContributorsSection() {

        RepositoryPage page = new RepositoryPage(driver);

        page.openContributors();

        Assert.assertEquals(
                page.getContributorHeading(),
                "Contributors",
                "Contributors section was not displayed"
        );

        System.out.println("TC35: Contributors section verified!");
    }
}
