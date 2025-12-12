package pages;

import org.apache.commons.exec.environment.EnvironmentUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.EnvProperties;
import utilities.SeleniumUtils;

public class LoginPage extends SeleniumUtils{


    public LoginPage(WebDriver driver) {
        super(driver);
        // Page factory has to be initialized
        PageFactory.initElements(driver, this);

    }
    // Page Factory
    /* Below is equivalent to

    driver.findElement(By.cssSelector("input#userEmail"));
     */
    @FindBy(css = "input#userEmail")
    WebElement userEmail;

    @FindBy(css = "input#userPassword")
    WebElement userPassword;

    @FindBy(css = "input#login")
    WebElement loginBtn;

    @FindBy(css = "[class*='left mt-1']")
    WebElement pageTitle;


    // Actions are methods

    public boolean loginOperation() {
        this.driver.get(EnvProperties.load().getProperty("ecommerce_URL"));
        userEmail.sendKeys(EnvProperties.load().getProperty("ecommerce_username"));
        userPassword.sendKeys(EnvProperties.load().getProperty("ecommerce_password"));
        loginBtn.click();
        WebElement pageTitleEle = waitForElementToBeVisible(pageTitle);
        String pageTitle = pageTitleEle.getText();
        System.out.println("Page Title is: "+pageTitle);
        return !pageTitle.isEmpty();
    }




}
