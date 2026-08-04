package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;

public class WebDriverManager {
	private volatile static WebDriverManager instance;
	private WebDriver webDriver;


	private WebDriverManager(){
		if (instance != null) {
			throw new RuntimeException("WebDriverManager is already initialized. cannot create duplicate instance");
		}
	}


	public static WebDriverManager getInstance(){
		if (instance == null){
			synchronized (WebDriverManager.class) {
				instance =  new WebDriverManager();
			}
		}
		return instance;
	}


	public WebDriver getWebDriver(String browserType){
		if (webDriver == null) {
			initializeDriver(browserType);
		}
		return webDriver;
	}


	private void initializeDriver(String browserType){
		 if (browserType == null) {
			 throw new IllegalArgumentException("browser Type specified is not valid");
		 }
		 switch (browserType.trim().toLowerCase()){
			 case "chrome":
				 webDriver = new ChromeDriver();
				 break;

			 case "edge":
				 webDriver = new EdgeDriver();
				 break;

			 case "safari":
				 webDriver = new SafariDriver();
				 break;
			 default:
				 throw new IllegalArgumentException("Unsupported browser type");

		 }
		 webDriver.manage().window().maximize();
	}

	public void quitDriver(){
		if (webDriver != null){
			webDriver.quit();
			webDriver = null;
		}
	}

}
