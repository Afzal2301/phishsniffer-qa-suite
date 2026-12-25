package com.qa.framework.listeners;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.qa.framework.driver.DriverFactory;
import com.qa.framework.reports.ExtentManager;
import com.qa.framework.reports.ExtentTestManager;
import com.qa.framework.utils.ScreenshotUtil;
import com.qa.framework.utils.ScreenshotUtil.Screenshot;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    private static final Logger log = LogManager.getLogger(TestListener.class);

    @Override
    public void onStart(ITestContext context) {
        log.info("===== Run started: {} =====", context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        log.info("START: {}", reportName(result));
        ExtentTest test = current(result);
        test.assignCategory(result.getMethod().getGroups());
        test.assignCategory(result.getTestContext().getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("PASS: {}", reportName(result));
        current(result).pass("Test passed");
        ExtentTestManager.remove();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        log.error("FAIL: {}", reportName(result), result.getThrowable());
        ExtentTest test = current(result);
        test.fail(result.getThrowable());

        Screenshot shot = ScreenshotUtil.capture(DriverFactory.getDriver(), result.getMethod().getMethodName());
        if (shot != null) {
            log.info("Screenshot saved: {}", shot.path());
            test.fail("Screenshot at the moment of failure",
                    MediaEntityBuilder.createScreenCaptureFromBase64String(shot.base64(), "Failure screenshot").build());
        }
        ExtentTestManager.remove();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        log.warn("SKIP: {}", reportName(result));
        Throwable reason = result.getThrowable();
        current(result).skip(reason != null ? reason.toString() : "Skipped");
        ExtentTestManager.remove();
    }

    @Override
    public void onFinish(ITestContext context) {
        log.info("===== Run finished: {} | passed={} failed={} skipped={} =====",
                context.getName(),
                context.getPassedTests().size(),
                context.getFailedTests().size(),
                context.getSkippedTests().size());
        ExtentManager.getInstance().flush();
    }

    private static ExtentTest current(ITestResult result) {
        ExtentTest test = ExtentTestManager.get();
        if (test == null) {
            String description = result.getMethod().getDescription();
            test = ExtentTestManager.start(reportName(result), description == null ? "" : description);
        }
        return test;
    }

    private static String reportName(ITestResult result) {
        String method = result.getMethod().getMethodName();
        Object[] params = result.getParameters();
        return params.length > 0 ? method + " [" + params[0] + "]" : method;
    }
}
