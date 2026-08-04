package org.ecommerce;

import base.ThreadLocalDriver;
import base.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;
import pages.LoginPage;

public class ThreadLocalTest extends BaseTest{


	@Test
	public void threadLocalTest() {
		ThreadLocalDriver.setDriver(driver);
		LoginPage loginPage =  new LoginPage(ThreadLocalDriver.getDriver());
		loginPage.loginOperation();
	}

	@AfterTest
	public void unLoadThreadLocalDriver() {
		ThreadLocalDriver.unload();
	}
}
