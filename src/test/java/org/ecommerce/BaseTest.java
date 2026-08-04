package org.ecommerce;

import base.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseTest{

    WebDriver driver = null;

    WebDriverManager webDriverManager;
    @Parameters("browser")
    @BeforeClass(alwaysRun = true)
    public void invokeDriverInstance(String browser) {
        webDriverManager = WebDriverManager.getInstance();
        driver = webDriverManager.getWebDriver(browser);
    }


    @AfterClass
    public void quitDriverInstance() {
        if (driver != null) {
            webDriverManager.quitDriver();
        }
    }
}
