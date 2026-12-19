
package utilities;

import base.BaseTest;
import reports.ExtentReportManager;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    private ExtentReports extent =
            ExtentReportManager.getReportInstance();

    private ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest extentTest =
                extent.createTest(result.getMethod().getMethodName());

        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.get().pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        System.out.println("TEST FAILURE LISTENER EXECUTED!");

        ExtentTest extentTest = test.get();

        extentTest.fail(result.getThrowable());

        Object testClass = result.getInstance();

        if (testClass instanceof BaseTest) {

            WebDriver driver =
                    ((BaseTest) testClass).getDriver();

            String path = ScreenshotUtils.captureScreenshot(
                    driver,
                    result.getMethod().getMethodName()
            );

            if (path != null) {

                try {
                    extentTest.addScreenCaptureFromPath("../" + path);
                    System.out.println("Screenshot saved: " + path);

                } catch (Exception e) {
                    extentTest.warning(
                            "Unable to attach screenshot: " + e.getMessage()
                    );
                }

            } else {
                extentTest.warning("Screenshot could not be captured.");
            }
        }
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {

        extent.flush();

        System.out.println("Extent Report generated successfully!");
    }
}
