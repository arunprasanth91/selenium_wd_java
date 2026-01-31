ALL ABOUT SELENIUM:

Selenium automates browser to provide an experience of a real user interacting with the browser. 

SELENIUM ARCHITECTURE:
When a selenium command is executed A HTTP request is created and sent to browser driver and browser driver communicates with the real browser via HTTP server. The HTTP server controls what needs to be executed and the response received from the browser is sent to the client code.

Components:
Selenium IDE
Selenium RC
Selenium Webdriver
Selenium Grid 

In Selenium-3 JSON wire protocol encodes and decodes HTTP request and response between client libraries and browser drivers and there was no direct communication.



In Selenium-4: W3c means World Wide Web Consortium replaces Json Wire protocol, making communication easy and direct between the client libraries and browser drivers.  
All modern browsers natively supports W3C protocol ensuring consistent behavior. 



Browser Driver - translates W3C protocol to browser native language.

CLASS  implementing WebDriver Interface	INTERFACEs extending SearchContext
BY, DRIVERCLASS, REMOTEWEBDRIVER(ABSTRACT CLASS), 	WEBDRIVER, WEBELEMENT (extends Search Context, TakesScreenshot), 
RemoteWebElement EventFiringWebDriver, Select , WebDriverWait

WebDriver Hierarchy 



	Ø SearchContext is the top level interface which extends WebDriver interface, It has two abstract methods findElement and findElements;
	Ø WebDriver is an interface which contains abstract methods like get, quit, etc. 
	Ø Window, Navigation, Option, Timeout etc are nested interfaces of Webdriver
	Ø RemoteWebDriver is a fully implemented class which implements SearchContext and WebDriver abstract methods. Also, two other interfaces JavascriptExecutor and TakesScreenshot abstract methods are implemented in RemoteWebDriver abstract class.
	Ø And Finally, browser-specific driver classes available like FirefoxDriver, ChromeDriver, IEDriver, SafariDriver, etc.
	Ø WebElement is an interface implemented by RemoteWebElement Class 

WebDriver exceptions:

All the selenium Exception classes comes under WebDriver Exception 

WebDriver Exception - When webdriver couldn’t be initialized you will get this
NoSuchElementException - When WD cannot find the element in the DOM
NoSuchWindowException - When the window handle is not present in the DOM
NoSuchFrameException - When the frame handle is not present in the DOM
NoSuchSessionException - When browser instance is closed and WD tries to locate element 
StaleElementReferenceException - WebElement object is loaded successfully but element couldn’t be interacted due to navigate to another page, switched to another window/frame, DOM got refreshed.
InvalidSelectorException - Incorrect syntax in the selector 
NoAlertPresentException - When no js alert is present 
ElementNotVisibleException - may be webelement is hidden in the DOM
ElementNotSelectableException - may be webelement is disabled in the DOM
TimeoutException - Timeout after waiting for an webelement.

Setting Browser Driver .exe path to webdriver
System.setProperty("webdriver.chrome.driver","path of chrome driver"); 
WebDriver driver = new ChromeDriver(); -- ChromeDriver is a class 
WebDriverManager.ChromeDriver().Setup()

Latest version:
WD manager itself will automatically download and use chrome driver.
WebDriver driver = new ChromeDriver();

	
Different Locators in Selenium:
ID, NAME, CLASS, TAGNAME, LINKTEXT,PARTIALLINKTEXT,XPATH and CSS 

CSS - Cascading Style sheet 
# -> ID 
. -> Class
Wildcards in CSS 
^ - starts with  
* - contains 
$ - ends with 
Syntax: tag_name[attribute=value] or input#id_value or input.class_value or tag_name:contains('inner_text');
Fieldset>input#name

XPATH
//div[@id='name']
XPATH wildcards
starts-with	//tag_name[starts-with(@attribute_name, 'prefix_string')]
ends-with	//tag_name[ends-with(text(), 'prefix_string')]
contains	//tag_name[contains(text(), 'prefix_string')]

Siblings - 
Parent	//div[@id='abc']//parent-sibiling::[tagname]; 
Preceding	//div[@id='abc']//preceding-sibiling::[tagname]
following	//div[@id='abc']//following-sibiling::[tagname]

Quit() - closes all the browser windows/tabs opened	Close() - closes only the current active browser window/tab 

Driver.get()  	Driver.navigate() 
part of WD interface; waits until the page is fully loaded.	part of Navigation interface, doesn’t wait for the page to load completely;
Does not track browser history i.e doesn’t support moving backward/forward.	Tracks browser history, supports backward/forward navigation
Does not support refreshing webpage.	Supports refreshing webpage.

Page navigation - 
   	driver.navigate().to("URL"); 
	driver.navigate().forward();
	driver.navigate().backward();
	
					
State of an element - WebElement.isEnabled() or isDisabled() 

working with dropdown using Select class 
Select select = new Select();
select.byValue();selectByIndex();selectByVisibleText(); getOptions();

Identify hidden element - WebElement.isDisplayed(); element present = WebElement.isPresent();

Wait types in webdriver

Implicit Wait : Sets a default time for the driver to wait for elements to appear on the page before throwing an exception.
WebDriver.manage.implicitlywait(1000,TimeUnit.SECONDS);
Explicit wait : Creates a custom wait for a specific condition to occur (e.g., element visibility, element to be clickable)
WebDriverWait explicitWait = new WebDriverWait(Driver,1000);
explicitWait.untilExpectedCondition(ElementToBeVisible(By.id()))
				
Fluent wait: A more flexible version of explicit wait, allowing for customization of polling intervals and ignoring exceptions.
Wait<WebDriver> wait = new FluentWait<>(driver)
    .withTimeout(Duration.ofSeconds(30))
    .pollingEvery(Duration.ofSeconds(5))
    .ignoring(NoSuchElementException.class);

WebElement element = wait.until(new Function<WebDriver, WebElement>() {
    public WebElement apply(WebDriver driver) {
        return driver.findElement(By.id("myDynamicElement"));
    }
});
 

switch window : driver.manage.getwindowHandles();
				driver.switchTo().window(handle);

switch iframe : driver.switchTo().frame(By.ID/By.Index/By.WebElement)
				driver.switchTo().defaultContent() -- main window handle 
				driver.switchTo().parentFrame() -- preceding frame 

JavaScript popup = Alert alert = new Alert();
					alert.accept();
					alert.reject();
					alert.getText();

Handling Ajax/Mouse interactions
 Action action = new Action ();
action.contextClick();
action.clickAndHold(fromElement).moveToElement(toElement).release().build().perform();
action.dragAndDropBy(Element,0,600) Horizontal,Vertical

						
Keys 	: Keys.K_CTRL action.keyUp(Keys.K_CTRL).action.keyDown(Keys.K_CTRL);

TakeScreenshot    File srcFile = ((TakesScreenshot)Driver).getScreenshotAs(OutputType.FILE);
			FileUtil.CopyFile(srcFile, new File(filename+directory));
		
Working with profiles - 
chrome - setup the crx file 
ChromeOptions options = new ChromeOptions("crx file");
WebDriver driver = new ChromeDriver(options);
get text = WebElement.getText();
get value = WebElement.getValue();

SELENIUM-4 FEATURES:

	1. ChromiumDriver class extends for chromeDriver and edgeDriver class and with extra new methods in Selenium-4
	2. Relative locators = withTagname(locator) 
				// new method withTagName introduced for relative locators
	Syntax:withTagname(locator).toLeftOf(webelement);below(webelement).above(webelement),toRightof(webelement)
	3. Switching b/w tabs and windows in browser - chromDriver.switchTo().newwindow(windowType.TAB)
	chromDriver.switchTo().newwindow(windowType.WINDOW)
	4. ChromeDev tool support - DevTools -- is the class
<img width="622" height="4584" alt="image" src="https://github.com/user-attachments/assets/80603cab-547b-44e2-93c7-27fe82fde78d" />
