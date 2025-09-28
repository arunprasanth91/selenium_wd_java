package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.SeleniumUtils;

import java.util.List;

public class Products extends SeleniumUtils {

    public Products(WebDriver driver){
        super(driver);
        PageFactory.initElements(driver,this);
    }

    @FindBy(css = "#products .container .row div.card")
    List<WebElement> productContainer;

    By addToCartBtn = By.cssSelector("button.btn.w-10.rounded");

    @FindBy(css = "#toast-container")
    WebElement addConfirmation1;

    @FindBy(css = ".ng-animating")
    WebElement addConfirmation2;

    @FindBy(css = "button[routerlink='/dashboard/cart'] label")
    WebElement cartLabel;

    public Integer addProductsToCart(List<String> products) {
        for (String product : products) {
            WebElement productElement = productContainer.stream().filter(perproductContainer -> perproductContainer.findElement(By.tagName("h5")).getText().equalsIgnoreCase(product))
                    .findFirst().orElse(null);
            assert productElement != null;
            productElement.findElement(addToCartBtn).click();
            //Thread.sleep(4000);
            waitForElementToBeVisible(addConfirmation1);
            waitForElementToBeInVisible(addConfirmation2);
        }
        return Integer.parseInt(cartLabel.getText());
    }
}
