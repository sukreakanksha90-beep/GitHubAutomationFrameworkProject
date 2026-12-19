package tests;

import base.BaseTest;
import pages.IssuesPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class IssuesTest extends BaseTest {

    @Test
    public void verifyIssuesPageOpens() {

        IssuesPage page = new IssuesPage(driver);

        page.openIssuesPage();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/issues"),
                "Issues page did not open"
        );

        System.out.println("TC36: Issues page opened successfully!");
    }

    @Test
    public void verifyIssuesAreDisplayed() {

        IssuesPage page = new IssuesPage(driver);

        page.openIssuesPage();

        Assert.assertTrue(
                page.areIssuesDisplayed(),
                "Issues are not displayed"
        );

        System.out.println("TC37: Issues are displayed successfully!");
    }

    @Test
    public void verifyIssueTitleDisplayed() {

        IssuesPage page = new IssuesPage(driver);

        page.openIssuesPage();

        String issueTitle = page.getIssueTitle();

        System.out.println("Issue Title: " + issueTitle);

        Assert.assertFalse(
                issueTitle.trim().isEmpty(),
                "Issue title is empty"
        );

        System.out.println("TC38: Issue title verified!");
    }


    @Test
    public void verifyOpenSelectedIssue() {

        IssuesPage page = new IssuesPage(driver);

        page.openIssuesPage();
        page.openFirstIssue();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/issues/"),
                "Selected issue did not open"
        );

        System.out.println("TC39: Selected issue opened successfully!");
    }

    @Test
    public void verifyIssueDetails() {

        IssuesPage page = new IssuesPage(driver);

        page.openIssuesPage();
        page.openFirstIssue();

        Assert.assertTrue(
                page.areIssueDetailsDisplayed(),
                "Issue details are not displayed"
        );

        System.out.println("TC40: Issue details verified!");
    }

    @Test
    public void verifyIssueLabels() {

        IssuesPage page = new IssuesPage(driver);

        page.openIssuesPage();
        page.openFirstIssue();

        Assert.assertTrue(
                page.areIssueLabelsDisplayed(),
                "Issue labels are not displayed"
        );

        System.out.println("TC41: Issue labels verified successfully!");
    }

    @Test
    public void verifyIssueSearch() {

        IssuesPage page = new IssuesPage(driver);

        page.openIssuesPage();
        page.searchIssues("bug");

        Assert.assertTrue(
                driver.getCurrentUrl().contains("q="),
                "Issue search was not performed"
        );

        System.out.println("TC43: Issue search completed successfully!");
    }

}