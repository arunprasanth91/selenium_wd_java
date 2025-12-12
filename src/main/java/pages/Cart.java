package pages;

import base.WebDriverInstance;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.SeleniumUtils;

import java.util.List;

public class Cart extends SeleniumUtils {

    public Cart(WebDriver driver){
        super(driver);
        PageFactory.initElements(driver,this);
    }

    @FindBy(css = "button[routerlink='/dashboard/cart']")
    WebElement cartBtn;

    @FindBy(css = ".cart ul")
    List<WebElement> cartList;

    @FindBy(tagName = "h3")
    WebElement productNameLabel;

    @FindBy(xpath = "//button[text()='Checkout']")
    WebElement checkOutBtn;

    public boolean verifyCartAndCheckOut(List<String> products){
        waitForElementToBeClickable(cartBtn);
        cartBtn.click();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        boolean match = false;
        for (String product : products) {
            match = cartList.stream().anyMatch(cart -> cart.findElement(By.cssSelector("h3")).getText().equalsIgnoreCase(product));
        }
        if (match) {
            checkOutBtn.click();
        }
        return match;
    }

}
