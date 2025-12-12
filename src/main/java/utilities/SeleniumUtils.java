package utilities;

import base.WebDriverInstance;
import org.apache.commons.exec.environment.EnvironmentUtils;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.sql.Driver;
import java.time.Duration;

public class SeleniumUtils {
    protected final WebDriver driver;
    public SeleniumUtils(WebDriver driver){
        this.driver = driver;
    }

    public WebElement waitForElementToBeVisible(WebElement element){
        WebDriverWait explicitWait = new WebDriverWait(this.driver, Duration.ofSeconds(3));
        return explicitWait.until(ExpectedConditions.visibilityOf(element));
    }

    public boolean waitForElementToBeInVisible(WebElement element){
        WebDriverWait explicitWait = new WebDriverWait(this.driver, Duration.ofSeconds(3));
        return explicitWait.until(ExpectedConditions.invisibilityOf(element));
    }

    public WebElement waitForElementToBeClickable(WebElement element) {
        WebDriverWait explicitWait = new WebDriverWait(this.driver, Duration.ofSeconds(3));
        return explicitWait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public String captureScreenshot(String fileName){
        File srcFile = ((TakesScreenshot) this.driver).getScreenshotAs(OutputType.FILE);
        try {
            FileUtils.copyFile(srcFile, new File(System.getProperty("user.dir")+File.separator+"reports/"+fileName+".png"));
            return System.getProperty("user.dir")+File.separator+"reports/"+fileName+".png";
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
