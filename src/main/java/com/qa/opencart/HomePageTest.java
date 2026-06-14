package com.qa.opencart;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.Constants;
import org.junit.Assert;
import org.junit.Test;

public class HomePageTest extends BaseTest {

    @Test
    public void homePageTitleTest(){
        String actualTitle = homePage.gteHomePageTitle();
        Assert.assertEquals(Constants.LOGIN_PAGE_TITLE, actualTitle);
    }

    @Test
    public void homePageURLTest(){
        String actualURL = homePage.getHomePageUrl();
        Assert.assertEquals(prop.getProperty("url"), actualURL);
    }

    @Test
    public void searchTest(){
        String actualSearchHeader = homePage.doSearch("Macbook");
        Assert.assertEquals("Search - Macbook", actualSearchHeader);
    }

}
