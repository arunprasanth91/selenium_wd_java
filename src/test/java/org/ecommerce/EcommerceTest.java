package org.ecommerce;


import base.WebDriverInstance;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.annotations.Test;
import pages.Cart;
import pages.LoginPage;
import pages.Payments;
import pages.Products;

import java.util.List;

public class EcommerceTest {
    WebDriverInstance driverInstance;

    @BeforeClass
    public void invokeDriverInstance() {
        driverInstance = new WebDriverInstance();
    }

    @Test(enabled = false)
    public void test(){
        // dummy test shouldn't run.
    }

    @Test(priority = 1)
    public void verifyLoginOperation() {
        LoginPage loginPage = new LoginPage(driverInstance.getDriver());
        Assert.assertTrue(loginPage.loginOperation());
    }

    @Test(priority = 2, dependsOnMethods = {"verifyLoginOperation"})
    public void addProductsToCart() {
        Products addProducts = new Products(driverInstance.getDriver());
        List<String> products = List.of("ADIDAS ORIGINAL", "iphone 13 pro");
        Assert.assertEquals(addProducts.addProductsToCart(products),products.size());
    }

    @Test(priority = 3, dependsOnMethods = {"verifyLoginOperation","addProductsToCart"})
    public void verifyCartAndCheckout(){
        Cart cart = new Cart(driverInstance.getDriver());
        List<String> products = List.of("ADIDAS ORIGINAL", "iphone 13 pro");
        Assert.assertTrue(cart.verifyCartAndCheckOut(products));
    }

    @Test(priority = 4)
    public void placeOrder(){
        Payments paymentPage = new Payments(driverInstance.getDriver());
        Assert.assertTrue(paymentPage.makePaymentAndPlaceOrder("India"));
    }

    @AfterClass
    public void tearDown() {
        driverInstance.quitWebDriverInstance();
    }
}
