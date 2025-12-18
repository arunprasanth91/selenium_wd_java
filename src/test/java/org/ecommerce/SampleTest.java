package org.ecommerce;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utilities.ExcelUtils;

import javax.xml.validation.Validator;
import java.io.File;
import java.time.Duration;
import java.util.*;

public class SampleTest {
   /* public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        try {
            driver.get("https://rahulshettyacademy.com/client/");
            driver.findElement(By.cssSelector("input#userEmail")).sendKeys("seleniumpractice@wd.com");
            driver.findElement(By.cssSelector("input#userPassword")).sendKeys("Password@123");
            driver.findElement(By.cssSelector("input#login")).click();
            WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            try {
                WebElement pageTitleEle = explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[class*='left mt-1']")));
                System.out.println(pageTitleEle.getText());
            } catch (WebDriverException wd) {
                wd.printStackTrace();
            }
            List<WebElement> productContainer = driver.findElements(By.cssSelector("#products .container .row div.card"));
            List<String> products = List.of("ADIDAS ORIGINAL", "iphone 13 pro");
            for (String product : products) {
                WebElement productElement = productContainer.stream().filter(perproductContainer -> perproductContainer.findElement(By.tagName("h5")).getText().equalsIgnoreCase(product))
                        .findFirst().orElse(null);
                productElement.findElement(By.cssSelector("button.btn.w-10.rounded")).click();
                //Thread.sleep(4000);
                explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
                explicitWait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
            }
            //Thread.sleep(2000);
            WebElement cartButtonElement = explicitWait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.cssSelector("button[routerlink='/dashboard/cart']"))));
            cartButtonElement.click();
            List<WebElement> cartList = driver.findElements(By.cssSelector(".cart ul"));
            for (String product : products) {
                Assert.assertTrue(cartList.stream().anyMatch(cart -> cart.findElement(By.cssSelector("h3")).getText().equalsIgnoreCase(product)));
            }
            driver.findElement(By.xpath("//button[text()='Checkout']")).click();
            WebElement placeOrderElement = explicitWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Place Order ']")));
            driver.findElement(By.cssSelector("div.user__address input")).sendKeys("India");
            WebElement locationListElement = explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[class*='ta-results']")));
            List<WebElement> locationList = locationListElement.findElements(By.cssSelector("button span"));
            WebElement IndiaElement = locationList.stream().filter(location -> location.getText().equalsIgnoreCase("India")).findFirst().get();
            IndiaElement.click();
            placeOrderElement.click();
            WebElement orderSummaryButton = explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button.btn.btn-primary.mt-3.mb-3")));
            Assert.assertTrue(driver.findElement(By.cssSelector(".hero-primary")).getText().equalsIgnoreCase("Thankyou for the order."));
           // orderSummaryButton.click();

        } catch (WebDriverException wd) {
            wd.printStackTrace();
        } finally {
            driver.quit();
        }

    }
    */


    @Test(dataProvider = "excelData")
    public void getExcelData(List<String> data){
        System.out.println(String.format("username is %s, password is %s, productname is %s",data.get(0),data.get(1),data.get(2)));
    }


        @DataProvider(name="excelData")
        public Object[] getExcelData(){
            ExcelUtils excelUtils = new ExcelUtils();
            Map<Integer,List<String>> excelValues = excelUtils.readExcel(System.getProperty("user.dir")+ File.separator+"src/main/resources/exceldata.xlsx","data1");
            return excelValues.values().toArray();
        }


}
