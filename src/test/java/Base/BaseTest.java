
package Base;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import driver.DriverFactory;
import util.ScreenshotUtils;
import reports.ExtentReportManager;
import util.LoggerUtils;

public class BaseTest {

    protected WebDriver driver;

    protected static ExtentReports extent =
            ExtentReportManager.getReportInstance();

    protected ExtentTest test;

    @BeforeMethod
    public void setUp(ITestResult result) {

        test = extent.createTest(result.getMethod().getMethodName());

        LoggerUtils.info("Starting test: " +
                result.getMethod().getMethodName());

        DriverFactory.initDriver();
        driver = DriverFactory.getDriver();
        driver.manage().window().maximize();

        LoggerUtils.info("Chrome browser launched successfully");
    }
    
    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {

        if (result.getStatus() == ITestResult.SUCCESS) {

            test.pass("Test passed successfully");
            LoggerUtils.info("Test PASSED: " + result.getName());

        } else if (result.getStatus() == ITestResult.FAILURE) {

            test.fail(result.getThrowable());
            LoggerUtils.error("Test FAILED: " + result.getName());

            String screenshotPath =
                    ScreenshotUtils.captureScreenshot(
                            driver, result.getName());

            if (screenshotPath != null) {
                test.addScreenCaptureFromPath(screenshotPath);
            }

        } else if (result.getStatus() == ITestResult.SKIP) {

            test.skip("Test skipped");
            LoggerUtils.warn("Test SKIPPED: " + result.getName());
        }

        DriverFactory.quitDriver();

        LoggerUtils.info("Browser closed successfully");

        extent.flush();
    }    
    
}
