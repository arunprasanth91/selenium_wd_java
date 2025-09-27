package org.example;

import com.google.common.io.Files;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.openqa.selenium.support.locators.RelativeLocator.*;
import static org.openqa.selenium.support.locators.RelativeLocator.with;

public class WebDriverPractice {

    public static void main(String[] args) throws InterruptedException {
        /* we need to pass the chrome driver path */
        //System.setProperty("webdriver.chrome.driver","");
        /* when chrome driver is not specified webdriver manager will
        automatically download and use its default version
         */
        // sec 12
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        // loginLogout(driver);
        // scrollJS(driver);
        //Assert.assertTrue(handleGrids(driver));
        //handling_autoSuggestDropDown(driver);
       // handlingHTTPSCertifications();
     //   getBrokenLink(driver);
       //  relativeLocators(driver);
      //  invokingMultipleTabWindow(driver);
    //    captureWebElementScreenshot(driver);
        getDimensionsOfWebElement(driver);
    }

    public static void loginLogout(WebDriver driver) {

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

    public static void scrollJS(WebDriver driver) {
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)");  // horizontal,vertical
        try {
            Thread.sleep(3000);
            // to scroll inside a table
            js.executeScript("document.querySelector('.tableFixHead').scrollTop=5000");
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            driver.quit();
        }
    }

    public static boolean handleGrids(WebDriver driver) {
        try {
            driver.get("https://rahulshettyacademy.com/AutomationPractice/");
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollBy(0,500)");
            // sum of all amount from a grid (table of rows and columns)
            List<WebElement> amounts = driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)"));
            int sum = 0;
            for (WebElement amount : amounts) {
                sum += Integer.parseInt(amount.getText());
            }
            String amountText = driver.findElement(By.cssSelector(".totalAmount")).getText().split(":")[1].trim();
            return String.valueOf(sum).contentEquals(amountText);
        } catch (Exception e) {
            e.printStackTrace();
            driver.quit();
        } finally {
            driver.quit();

        }
        return false;
    }

    public static void handling_autoSuggestDropDown(WebDriver driver) {
        try {
            driver.get("https://rahulshettyacademy.com/AutomationPractice/");
            driver.findElement(By.cssSelector("#autocomplete")).sendKeys("India");
            //Thread.sleep(1000);
            WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            WebElement element = explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#ui-id-1 li div")));
            List<WebElement> values = driver.findElements(By.cssSelector("#ui-id-1 li div"));
            for (WebElement value:values){
                if (value.getText().equalsIgnoreCase("British Indian Ocean Territory")){
                    value.click();
                }
            }
            Thread.sleep(3000);
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            driver.quit();
        }
    }

    public static void handlingHTTPSCertifications() {
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.setAcceptInsecureCerts(true);
        WebDriver driver = new ChromeDriver(chromeOptions);
        try{
            driver.manage().window().maximize();
            driver.get("https://expired.badssl.com/");
            System.out.println(driver.getTitle());
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            driver.quit();
        }

    }

    public static void miscellaneousChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        Proxy proxy = new Proxy();
        proxy.setHttpProxy("ipaddress:4444");
        options.setCapability("proxy",proxy);

        // you can also add extension
        options.addExtensions(new File("/path to file.crx file"));

        // to disable popups
        options.setExperimentalOption("excludeSwitches", Arrays.asList("disable-popup-blocking"));

        // setting default download directory
        options.setExperimentalOption("prefs", Map.of("download.default_directory","/directory/path/"));

        WebDriver driver = new ChromeDriver(options);


    }

    public static void deleteCoookieBeforeTest(WebDriver driver){
        driver.manage().deleteCookieNamed("sessionKey");
        driver.manage().deleteAllCookies();
        driver.quit();
    }

    public static void screenshot(WebDriver driver){
        driver.get("https://www.google.com/");
        File screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        try {
            Files.copy(screenshot,new File("screenshot.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }finally {
            driver.quit();
        }
    }
    public static void getBrokenLink(WebDriver driver) {
        try{
            driver.get("https://rahulshettyacademy.com/AutomationPractice/");
//            String url = driver.findElement(By.cssSelector("a[href*='soapui']")).getAttribute("href");
//            HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
//            conn.setRequestMethod("HEAD");
//            conn.connect();
//            System.out.println(conn.getResponseCode());
            List<WebElement> links = driver.findElements(By.cssSelector(".gf-li a"));
            System.out.println(links.size());
            for(WebElement link:links){
                String url = link.getAttribute("href");
               HttpURLConnection connection =  (HttpURLConnection) new URL(url).openConnection();
               connection.setRequestMethod("HEAD");
               connection.connect();
                if (connection.getResponseCode() > 400){
                    System.out.println("broken link: "+url);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            driver.quit();
        }
    }
    // Selenium 4 features
    public static void relativeLocators(WebDriver driver) {
        try{
            // Relative locators - only supports tag name
            driver.get("https://rahulshettyacademy.com/angularpractice/");
            // with above
            WebElement nameEditBox = driver.findElement(By.cssSelector("[name='name']"));
            String label = driver.findElement(with(By.tagName("label")).above(nameEditBox)).getText();
            System.out.println("Label text is : "+label);
            // with below
            WebElement dobLabel = driver.findElement(By.cssSelector("[for='dateofBirth']"));
            driver.findElement(with(By.tagName("input")).below(dobLabel)).submit();
            WebDriverWait explicitWait = new WebDriverWait(driver,Duration.ofSeconds(3));
            WebElement alertMessage  = explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[class*='alert-success']")));
            System.out.println(alertMessage.getText());
            // with left
            WebElement iceCreamTextLabel = driver.findElement(By.cssSelector("[for='exampleCheck1']"));
            driver.findElement(with(By.tagName("input")).toLeftOf(iceCreamTextLabel)).click();
            System.out.println("Is iceCreamTextLabel is checked? "+driver.findElement(with(By.tagName("input")).toLeftOf(iceCreamTextLabel)).isSelected());
            // with right
            WebElement employedLabel = driver.findElement(By.cssSelector("#inlineRadio2"));
            System.out.println("Employment status text returned is: " +driver.findElement(with(By.tagName("label")).toRightOf(employedLabel)).getText());
        }catch (WebDriverException wd){
            wd.printStackTrace();
        }finally {
            driver.quit();
        }

    }

    public static void invokingMultipleTabWindow(WebDriver driver) {
        try{
            driver.get("https://rahulshettyacademy.com/angularpractice/");
            String angularWindow = driver.getWindowHandle();
            // for new window we can use WindowType.WINDOW;
            driver.switchTo().newWindow(WindowType.TAB);
            driver.get("https://rahulshettyacademy.com/");
            String courseText = driver.findElements(By.cssSelector("[href*='get-access-to-all-courses']")).get(1).getText();
            System.out.println(courseText);
            driver.switchTo().window(angularWindow);
            driver.findElement(By.cssSelector("[name='name']")).sendKeys(courseText);
            Thread.sleep(3000);
        }catch (InterruptedException | WebDriverException wd){
            wd.printStackTrace();
        }finally {
            driver.quit();
        }
    }

    public static void captureWebElementScreenshot(WebDriver driver) {
        try{
            driver.get("https://rahulshettyacademy.com/angularpractice/");
            String angularWindow = driver.getWindowHandle();
            // for new window we can use WindowType.WINDOW;
            driver.switchTo().newWindow(WindowType.TAB);
            driver.get("https://rahulshettyacademy.com/");
            String courseText = driver.findElements(By.cssSelector("[href*='get-access-to-all-courses']")).get(1).getText();
            System.out.println(courseText);
            driver.switchTo().window(angularWindow);
            WebElement nameField = driver.findElement(By.cssSelector("[name='name']"));
            nameField.sendKeys(courseText);
            File screencapture = nameField.getScreenshotAs(OutputType.FILE);
            Files.copy(screencapture, new File(System.getProperty("user.dir")+File.separator+"name_element_screenshot.png"));
            Thread.sleep(1000);
        }catch (InterruptedException | WebDriverException wd){
            wd.printStackTrace();
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            driver.quit();
        }
    }

    public static void getDimensionsOfWebElement(WebDriver driver) {
        try{
            driver.get("https://rahulshettyacademy.com/angularpractice/");
            WebElement nameField = driver.findElement(By.cssSelector("[name='name']"));
            System.out.println("height of name field: "+nameField.getRect().getHeight());
            System.out.println("width of name field: "+nameField.getRect().getWidth());
            Thread.sleep(1000);
        }catch (InterruptedException | WebDriverException wd){
            wd.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
