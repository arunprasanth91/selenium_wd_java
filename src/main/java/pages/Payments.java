package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.SeleniumUtils;

import java.util.List;

public class Payments extends SeleniumUtils {

    public Payments(WebDriver driver){
        super(driver);
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//a[text()='Place Order ']")
    WebElement placeOrderBtn;

    @FindBy(css = "div.user__address input")
    WebElement locationElement;

    @FindBy(css = "[class*='ta-results']")
    WebElement locationElementDropDown;

    @FindBy(css = "button span")
    List<WebElement> locationList;

    @FindBy(css = "button.btn.btn-primary.mt-3.mb-3")
    WebElement orderSummaryLayout;

    @FindBy(css = ".hero-primary")
    WebElement orderSummaryPane;


    public boolean makePaymentAndPlaceOrder(String location) {
        waitForElementToBeClickable(placeOrderBtn);
        locationElement.sendKeys(location);
        waitForElementToBeVisible(locationElementDropDown);
        WebElement IndiaElement = locationList.stream().filter(loc -> loc.getText().equalsIgnoreCase(location)).findFirst().get();
        IndiaElement.click();
        placeOrderBtn.click();
        waitForElementToBeVisible(orderSummaryLayout);
        return orderSummaryPane.getText().equalsIgnoreCase("Thankyou for the order.");
    }



}
