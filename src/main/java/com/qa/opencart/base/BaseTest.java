package com.qa.opencart.base;

import com.microsoft.playwright.Page;
import com.qa.opencart.pages.HomePage;
import org.example.PlaywrightFactory;
import org.junit.After;
import org.junit.Before;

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
}
