package com.qa.opencart.pages;

import com.microsoft.playwright.Page;
import com.qa.opencart.tests.LoginPage;

public class HomePage {
    Page page;

    //String locators || web page tags
    private String search = "input[name='search']";
    private  String searchIcon = "div#search button";
    private String searchPageHeader = "div#content h1";
    private  String loginLink = "a:text('Login)";

    //page constructor
    public HomePage(Page page){
        this.page = page;
    }

    //page action -> get pageTitle()
    public String gteHomePageTitle(){
        String title = page.title();
        System.out.println("Page title is: " + title);
        return title;
    }

    //get page url
    public String getHomePageUrl(){
        String url = page.url();
        System.out.println("The page url is: " + url);
        return url;
    }

    //do search functionality, using search(input-box), searchIcon - (button),
    public String doSearch(String productName){
        page.fill(search, productName);
        page.click(searchIcon);
        String header = page.textContent(searchPageHeader);
        System.out.println("Search header: " + header);

        return  header;
    }

    public LoginPage navigateToLogin(){
        page.click(loginLink);
        return new LoginPage();
    }
}
