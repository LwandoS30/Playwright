package com.qa.opencart.tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import utils.ReportManager;

public class BaseTest {
    protected static ExtentReports extent;
    protected  static ExtentTest test;

    @BeforeClass
    public static void setupReport(){
        extent = ReportManager.getExtent();
    }

    @AfterClass
    public static void tearDownReport(){
        extent.flush();
    }
}
