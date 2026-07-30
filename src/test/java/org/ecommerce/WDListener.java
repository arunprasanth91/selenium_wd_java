package org.ecommerce;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class WDListener implements org.openqa.selenium.support.events.WebDriverListener {


	@Override
	public void beforeGet(WebDriver driver, String url) {
		System.out.println("Navigating to URL: "+url);
	}

	@Override
	public void afterClick(WebElement element) {
		System.out.println("Clicking on element: "+element.getText());
	}
}
