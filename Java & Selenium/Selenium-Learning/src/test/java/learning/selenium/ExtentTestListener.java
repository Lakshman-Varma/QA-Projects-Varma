
package learning.selenium;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentTestListener implements ITestListener {

    private static ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {

        test = ExtentReportManager
                .getReportInstance()
                .createTest(result.getMethod().getMethodName());

        test.log(Status.INFO, "Test Started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.log(Status.PASS, "Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.log(Status.FAIL, "Test Failed");
        test.log(Status.FAIL, result.getThrowable());

        try {

            String screenshotPath = ScreenshotUtil.captureScreenshot(
                    ((BaseTest) result.getInstance()).getDriver(),
                    result.getMethod().getMethodName()
            );

            test.addScreenCaptureFromPath(screenshotPath);

            test.log(Status.INFO, "Screenshot attached successfully");

        } catch (Exception e) {

            test.log(Status.WARNING,
                    "Screenshot could not be captured: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        test.log(Status.SKIP, "Test Skipped");
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {

        ExtentReportManager
                .getReportInstance()
                .flush();
    }
}
