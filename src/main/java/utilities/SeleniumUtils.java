package utilities;

import org.apache.commons.exec.environment.EnvironmentUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SeleniumUtils {
    protected final WebDriver driver;
    protected EnvProperties envProp;
    public SeleniumUtils(WebDriver driver){
        this.driver = driver;
        this.envProp = new EnvProperties();
    }

    public WebElement waitForElementToBeVisible(WebElement element){
        WebDriverWait explicitWait = new WebDriverWait(this.driver, Duration.ofSeconds(3));
        return explicitWait.until(ExpectedConditions.visibilityOf(element));
    }

    public boolean waitForElementToBeInVisible(WebElement element){
        WebDriverWait explicitWait = new WebDriverWait(this.driver, Duration.ofSeconds(3));
        return explicitWait.until(ExpectedConditions.invisibilityOf(element));
    }

    public WebElement waitForElementToBeClickable(WebElement element){
        WebDriverWait explicitWait = new WebDriverWait(this.driver, Duration.ofSeconds(3));
        return explicitWait.until(ExpectedConditions.elementToBeClickable(element));
    }
}
