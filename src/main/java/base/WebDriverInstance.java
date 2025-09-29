package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

// Getting WebDriver instance using Singleton design pattern
public class WebDriverInstance {
    private final WebDriver driver;
    private static WebDriverInstance instance;

    private WebDriverInstance(String browser) {
        BrowserInstanceFactory browserInstanceFactory = new BrowserInstanceFactory();
        BrowserInstance browserInstance =  browserInstanceFactory.browserInstance(browser);
        this.driver = browserInstance.getBrowser();
        this.driver.manage().window().maximize();
    }

    public static WebDriverInstance returnWebDriverInstance(String browser){
        if (instance == null) {
            return instance = new WebDriverInstance(browser);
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
    public RemoteWebDriver getBrowser();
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

    public BrowserInstance browserInstance(String browser) {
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
