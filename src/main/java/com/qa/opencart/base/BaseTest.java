package com.qa.opencart.base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.microsoft.playwright.Page;
import com.qa.opencart.pages.HomePage;
import org.factory.PlaywrightFactory;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import utils.ReportManager;
import java.util.Properties;

public class BaseTest {

    protected Properties prop;
    PlaywrightFactory playwrightFactory;
    Page page;
    protected HomePage homePage;

    @Before
    public void setUp(){
        playwrightFactory = new PlaywrightFactory();
        prop = playwrightFactory.init_property();
        page = playwrightFactory.initBrowser(prop);
        homePage = new HomePage(page);
    }

    @After
    public void tearDown(){
        page.context().browser().close();
    }
    public static ExtentReports extent;
    public static ExtentTest test;

    @BeforeClass
    public static void setupReport(){
        extent = ReportManager.getExtent();
    }

    @AfterClass
    public static void tearDownReport(){
        extent.flush();
    }
}
