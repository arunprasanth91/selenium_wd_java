package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.File;

public class ExtentReportUtil {


    public static ExtentReports getReportInstance() {
        ExtentSparkReporter reporter = new ExtentSparkReporter(System.getProperty("user.dir")+ File.separator+"reports/index.html");
        ExtentReports extentReport = new ExtentReports();
        extentReport.attachReporter(reporter);
        extentReport.setSystemInfo("Tester","ArunP");
        return extentReport;

    }

}
