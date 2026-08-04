package org.ecommerce;

import base.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;

public class BaseTest{

    WebDriver driver = null;

    WebDriverManager webDriverManager;
    @BeforeClass(alwaysRun = true)
    public void invokeDriverInstance() {
        webDriverManager = WebDriverManager.getInstance();
        driver = webDriverManager.getWebDriver();
    }
}
