package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverInstance {


    private final WebDriver driver;

    public WebDriverInstance() {
        this.driver = new ChromeDriver();
        this.driver.manage().window().maximize();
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
