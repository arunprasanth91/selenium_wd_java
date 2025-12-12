package org.ecommerce;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utilities.ExtentReportUtil;

import java.io.File;
import java.io.IOException;

public class EcommerceListener implements ITestListener {
    ExtentReports extentReports = null;
    ExtentTest extentTest = null;
    ThreadLocal<ExtentTest> extentTestThreadLocal = new ThreadLocal<>();

    public EcommerceListener() {
        extentReports = ExtentReportUtil.getReportInstance();
    }

    @Override
    public void onTestStart(ITestResult result) {
        extentTest = extentReports.createTest(result.getTestName());
        extentTestThreadLocal.set(extentTest);

    }

    @Override
    public void onTestSuccess(ITestResult result) {
        extentTest.log(Status.PASS, result.getTestName() + " is executed successfully");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        extentTestThreadLocal.get().fail(result.getThrowable()); // using threadlocal ref instead of extendtest for parallel execution.
        String filePath = null;
        // RS# on how to get instance of driver from test class.
        WebDriver driver = null;
        try {
            driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
        } catch (Exception e){
            e.printStackTrace();
        }
        filePath = captureScreenshot(result.getMethod().getMethodName(), driver);

        extentTest.addScreenCaptureFromPath(filePath,result.getMethod().getMethodName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ITestListener.super.onTestSkipped(result);
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
    }

    @Override
    public void onTestFailedWithTimeout(ITestResult result) {
        ITestListener.super.onTestFailedWithTimeout(result);
    }

    @Override
    public void onStart(ITestContext context) {
    }

    @Override
    public void onFinish(ITestContext context) {
        extentReports.flush();
    }


    public String captureScreenshot(String fileName, WebDriver driver){
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        try {
            FileUtils.copyFile(srcFile, new File(System.getProperty("user.dir")+File.separator+"reports/"+fileName+".png"));
            return System.getProperty("user.dir")+File.separator+"reports/"+fileName+".png";
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
