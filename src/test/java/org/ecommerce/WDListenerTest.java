package org.ecommerce;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.events.EventFiringDecorator;


public class WDListenerTest {
	public static void main(String[] args) {
		WebDriver originalDriver = new ChromeDriver();
		WebDriver eventFiringDriver = new EventFiringDecorator<>(new WDListener()).decorate(originalDriver);
		eventFiringDriver.get("https://www.ecommerce.com");
		eventFiringDriver.findElement(By.id("text")).click();
		eventFiringDriver.quit();

	}
}
