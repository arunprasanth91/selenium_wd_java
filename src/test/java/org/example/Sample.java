package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class Sample {

    public static void main(String[] args) throws InterruptedException {
        /* we need to pass the chrome driver path */
        //System.setProperty("webdriver.chrome.driver","");
        /* when chrome driver is not specified webdriver manager will
        automatically download and use its default version
         */
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/locatorspractice/");
        driver.manage().window().maximize();
        System.out.println("Page Title is " + driver.getTitle());
        System.out.println("Page URL is " + driver.getCurrentUrl());
        driver.findElement(By.xpath("//*[@id='container']/div[2]/form/div[2]/a")).click();
        driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Arun");
        driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("arun@mail.com");
        driver.findElement(By.xpath("//input[@placeholder='Phone Number']")).sendKeys("123-123-123");
        driver.findElement(By.xpath("//button[@class='reset-pwd-btn']")).click();
        By temp_pwd_xpath = By.xpath("//*[@id='container']/div[1]/form/p");
        WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        explicitWait.until(ExpectedConditions.visibilityOf(driver.findElement(temp_pwd_xpath)));
        String passwordString = driver.findElement(temp_pwd_xpath).getText();
        String temp_password = passwordString.split("'")[1].split("'")[0];
        System.out.println("Temporary password is: " + temp_password);
        driver.findElement(By.xpath("//button[@class='go-to-login-btn']")).click();
        driver.findElement(By.xpath("//input[@id='inputUsername']")).sendKeys("arun@mail.com");
        driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(temp_password);
        explicitWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='chkboxOne']")));
        driver.findElement(By.xpath("//*[@id='chkboxOne']")).click();
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        //Thread.sleep(2000);
        try {
            WebElement welcomeText = explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[class='login-container'] h2")));
            Assert.assertTrue(welcomeText.getText().contains("arun@mail.com"));
            driver.findElement(By.xpath("//button[@class='logout-btn']")).click();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
