package org.ecommerce;

import base.WebDriverInstance;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;

public class BaseTest{

    WebDriver driver = null;

    WebDriverInstance webDriverInstance;
    @BeforeClass(alwaysRun = true)
    public void invokeDriverInstance() {
        webDriverInstance = WebDriverInstance.returnWebDriverInstance();
        driver = webDriverInstance.getDriver();
    }
}
