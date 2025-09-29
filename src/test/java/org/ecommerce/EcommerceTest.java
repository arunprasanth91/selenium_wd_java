package org.ecommerce;


import base.WebDriverInstance;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.annotations.Test;
import pages.Cart;
import pages.LoginPage;
import pages.Payments;
import pages.Products;
import utilities.EcommerceUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EcommerceTest {
    WebDriverInstance webDriverInstance;

    @BeforeClass(alwaysRun = true)
    public void invokeDriverInstance() {
        webDriverInstance = WebDriverInstance.returnWebDriverInstance("chrome");
    }

    @Test(enabled = false)
    public void test(){
        // dummy test shouldn't run.
    }

    @Test(priority = 1, groups = "E2EScenario")
    public void verifyLoginOperation() {
        LoginPage loginPage = new LoginPage(webDriverInstance.getDriver());
        Assert.assertTrue(loginPage.loginOperation());
    }

    @DataProvider(name = "productdata")
    public String[][] productData(){
        return new String[][] {{"ADIDAS ORIGINAL","iphone 13 pro"}, {"iphone 13 pro", "ZARA COAT 3"}};
    }

    @DataProvider(name="productdatafromjson")
    public Object[][] productDataJson(){
        List<HashMap<String,String>> products = EcommerceUtils.readJsonData("src/main/resources/products.json");
        return new Object[][] {{products.get(0)},{products.get(1)}};
    }

    @Test(priority = 2, dependsOnMethods = {"verifyLoginOperation"},groups = "E2EScenario", dataProvider = "productdata")
    public void addProductsToCart(String product1, String product2) {
        Products addProducts = new Products(webDriverInstance.getDriver());
       // List<String> products = List.of("ADIDAS ORIGINAL", "iphone 13 pro");
        List<String> products = List.of(product1,product2);
        Assert.assertEquals(addProducts.addProductsToCart(products),products.size());
    }

    @Test(priority = 3, dependsOnMethods = {"verifyLoginOperation","addProductsToCart"},groups = "E2EScenario")
    public void verifyCartAndCheckout(){
        Cart cart = new Cart(webDriverInstance.getDriver());
        List<String> products = List.of("ADIDAS ORIGINAL", "iphone 13 pro");
        Assert.assertTrue(cart.verifyCartAndCheckOut(products));
    }

    @DataProvider(name="locationdata")
    public Object[] locationData(){
        return new Object[] {"India", "Pakistan","Bangladesh"};
    }

    @Test(priority = 4,groups = "E2EScenario",dataProvider = "locationdata")
    public void placeOrder(String location){
        Payments paymentPage = new Payments(webDriverInstance.getDriver());
        Assert.assertTrue(paymentPage.makePaymentAndPlaceOrder(location));
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        webDriverInstance.quitWebDriverInstance();
    }
}


