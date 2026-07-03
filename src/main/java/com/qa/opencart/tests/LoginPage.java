package com.qa.opencart.tests;

import org.junit.Test;

public class LoginPage extends BaseTest {

    @Test
    public void loginTest(){
        test = extent.createTest("Login");
        test.info("Opening application");

        //Playwright code
        test.pass("Login successful");
    }
}
