package com.qa.opencart.tests;

import org.junit.Test;

import static com.qa.opencart.base.BaseTest.extent;
import static com.qa.opencart.base.BaseTest.test;

public class LoginPage {

    @Test
    public void loginTest(){
        test = extent.createTest("Login");
        test.info("Opening application");

        //Playwright code
        test.pass("Login successful");
    }
}
