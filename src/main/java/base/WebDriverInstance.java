package base;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import utilities.EnvProperties;

import java.io.File;
import java.io.IOException;

// Getting WebDriver instance using Singleton design pattern
public class WebDriverInstance {
    private WebDriver driver;
    private static WebDriverInstance instance;

    private WebDriverInstance() {
        if (instance != null){
            throw new RuntimeException("WebDriver instance already exists");
        }else {
            BrowserInstanceFactory browserInstanceFactory = new BrowserInstanceFactory();
            BrowserInstance browserInstance =  browserInstanceFactory.browserInstance();
            this.driver = browserInstance.getBrowser();
            this.driver.manage().window().maximize();
        }

    }


    public static WebDriverInstance returnWebDriverInstance(){
        if (instance == null) {
            return instance = new WebDriverInstance();
        }else {
            return instance;
        }
    }

    public WebDriver getDriver() {
        return driver;
    }

    public void quitWebDriverInstance() {
        if (this.driver !=null) {
            this.driver.quit();
        }
    }
}

// Getting browser instance using Factory design pattern

interface BrowserInstance {
    RemoteWebDriver getBrowser();
}

class ChromeBrowser implements BrowserInstance {
    @Override
    public RemoteWebDriver getBrowser(){
        return new ChromeDriver();
    }
}

class EdgeBrowser implements BrowserInstance {
    @Override
    public RemoteWebDriver getBrowser(){
        return new EdgeDriver();
    }
}

class BrowserInstanceFactory {
    public BrowserInstance browserInstance() {
        String browser = EnvProperties.load().getProperty("browser");
        if (browser.equalsIgnoreCase("chrome")) {
            return new ChromeBrowser();
        }
        else if (browser.equalsIgnoreCase("edge")) {
            return new EdgeBrowser();
        }else {
            return null;
        }
    }
}
