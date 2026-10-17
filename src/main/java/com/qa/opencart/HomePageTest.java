package com.qa.opencart;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.Constants;
import org.junit.Assert;
import org.junit.Test;
import org.testng.annotations.DataProvider;
import java.util.Arrays;

public class HomePageTest extends BaseTest {

    @Test
    public void homePageTitleTest(){
        String actualTitle = homePage.gteHomePageTitle();
        Assert.assertEquals(Constants.LOGIN_PAGE_TITLE, actualTitle);
    }

    @DataProvider
    public Object[][] getProductData(){
        return new Object[][]{
                {"MacBook"},
                {"iMac"},
                {"Samsung"}
        };
    }

    @Test
    public void searchTest2(){
        String productName = Arrays.deepToString(getProductData());
        String actualSearchHeader = homePage.doSearch(productName);
        Assert.assertEquals(actualSearchHeader, "Search - "  + productName);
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
