package reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    private static ExtentReports extent;

    public static ExtentReports getReportInstance() {

        if (extent == null) {

            ExtentSparkReporter reporter =
                    new ExtentSparkReporter("reports/GitHubAutomationReport.html");

            extent = new ExtentReports();

            extent.attachReporter(reporter);

            extent.setSystemInfo("Project", "GitHub Automation");
            extent.setSystemInfo("Technology", "Selenium Java");
            extent.setSystemInfo("Testing Framework", "TestNG");
            extent.setSystemInfo("Browser", "Google Chrome");
        }

        return extent;
    }
}