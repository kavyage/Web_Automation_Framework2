package org.waf.listners;

import com.relevantcodes.extentreports.LogStatus;
import org.waf.utils.ReportUtils;
import org.waf.webdriver.WebDriverManager;
import org.waf.framework.ExtentReporter;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestNGListners implements ITestListener {

    public void onTestStart(ITestResult result) {
        WebDriverManager.initDriver();
    }

    public void onTestSuccess(ITestResult result) {
        WebDriverManager.closeAllBrowsers();
    }

    public void onTestFailure(ITestResult result) {
        ExtentReporter.logWithScreenshot(LogStatus.FAIL, "");
        WebDriverManager.closeAllBrowsers();
    }

    public void onTestSkipped(ITestResult result) {
        WebDriverManager.closeAllBrowsers();
    }

    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        ExtentReporter.logWithScreenshot(LogStatus.FAIL, "");
        ExtentReporter.endReport();
        WebDriverManager.closeAllBrowsers();
    }

    public void onTestFailedWithTimeout(ITestResult result) {
        this.onTestFailure(result);
    }

    public void onStart(ITestContext context) {
        ReportUtils.deleteReport();
        ExtentReporter.initReport();
        System.setProperty("allure.results.directory", "AllureReport/" + System.currentTimeMillis());

    }

    public void onFinish(ITestContext context) {
        ExtentReporter.endReport();
        ReportUtils.generateReport();
    }
}
