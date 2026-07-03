package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ReportManager {

    private static ExtentReports extent;

    public  static ExtentReports getExtent(){
        if(extent == null){
            ExtentSparkReporter spark =
                    new ExtentSparkReporter("test-output/ExtentReport.html");

            spark.config().setDocumentTitle("Playwright Automation Report");
            spark.config().setReportName("Regression Suit");

            extent = new ExtentReports();
            extent.attachReporter(spark);
        }

        return extent;
    }

}
