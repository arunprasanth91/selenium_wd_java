Selenium Webdriver - automates browser providing experience of a real user interacting with the browser.

Selenium Architecture - When a client code is executed A HTTP request/response sent to browser driver and the browser driver communicates with 
real browser via HTTP server. HTTP server controls what needs to be executed and the response received from browser is sent to browser driver and to client code.

Selenium3 - Between Client code and browser driver JSON wire protocol which used to encode/decode the request/response and there was no direct communication.
Selenium4 - JSON wire protocol is replaced by World Wide Web Consortium (W3C) making communication between client and browser driver direct, faster and reliable.
All modern browsers natively supports W3C protocol ensuring consistent behavior.

Classes Implementing WebDriver interface
By
RemoteWebDriver
RemoteWebElement
DriverClass (Chrome/Edge/Firefox)
Select
EventFiringDecorator -  listen to browser events and track actions like click, navigate etc when used with WebDriverListener Interface
WebDriverWait

WebDriver Hierarchy

                                                            SearchContext (i)
                                                            _findElement, findElements_
                                                                |
                                                            WebDriver (i)
                                            (Abstract Methods)              (Nested Interfaces)
                                            getString(url)                  Window
                                            close()                         Navigation            
                                            quit()                          Options
                                            getWindowHandle()               Timeout
                                                                |
                                                        RemoteWebDriver (c)
                                        JavaScriptExecutor    Fully Implemented Class       Takes Screenshot
                                            (i)                       |                         (i)
                                                                      |
                                        Chromium Driver     Firefox Driver      Edge Driver     Safari Driver
                                            (c)                 (c)                 (c)              (c)
                                            |
                                        Chrome Driver
                                            (c)


WebDriver Exceptions:
All WD exceptions are extended from WebDriverException class
WebDriverException - WD cannot be instantiated 
NoSuchElementException - WE not found in DOM
NoSuchFrameException - when iframe is not found in DOM
NoSuchWindowException - when window handle is not found in DOM
InvalidSelectorException - selector construct is invalid
StaleElementReferenceException - WE is found in DOM but couldn't be interacted due to focus switched to another window/tab or page got refreshed
ElementNotSelectableException - WE is disabled in DOM 
ElementNotVisibleException - WE is hidden in DOM
NoAlertPresentException - Alert not present 
TimeOutException - Timeout after certain time. 

From WD 4.6.0 no longer required to set driver executable before instantiating driver instance. Selenium Manager will take care. 

Different locators in WD - id, name, class, XPATH, CSS, LinkText, PartialLinkText, TagName

CSS - tag[attribute=value]
wildcards:
starts with - tag[attribute^=value]
ends with - tag[attribute$=value]
contains - tag[attribute*=value]

XPath = //tag[@attribute=value]
starts with = //tag[starts-with(@attribute,value)]
ends with = //tag[ends-with(@attribute,value)]
contains = //tag[contains(text(),value)]
Parent sibling = //tag[@attribute=value]//parent-sibling::td
following sibling = //tag[@attribute=value]//following-sibling::td
preceding sibling = //tag[@attribute=value]//preceding-sibling::td

quit = closes all the window/tabs opened
close = closes only the current active window/tab

Driver.get() - part of WD interface, waits until page is fully loaded, doesn't track page history so forward/backward/refresh is not supported
Driver.navigate() - part of Navigate interface, doesn't wait for page to fully load, tracks page history and supports forward/backward/refresh operations

Select class to work with dropdown 
Select select = new Select(driver);
select.byValue() / select.byVisibleText() / select.byIndex() / select.getOptions()

Different wait types:
Implicit wait - is a global setting that instructs the browser to poll the DOM for a specified time when trying to locate an element 
                before throwing a NoSuchElementException. It applies to all elements throughout the entire driver session.
Explicit wait - pauses test execution to wait for a specific condition—such as an element becoming visible or clickable—on a single element before moving to the next step
Fluent wait - An advanced extension of explicit wait that lets you customize the maximum timeout, define specific polling frequencies, 
              and choose specific exceptions to ignore during the wait

Switch windows handles - driver.getWindowHandle()
                         driver.getWindowHandles()
                         driver.switchTo().window(handle)

Switch frame handles -  driver.switchTo().frame(By.ID/By.Index/By.WebElement)
                        driver.switchTo().defaultContent() -- main window handle
                        driver.switchTo().parentFrame() -- preceding frame 

Mouse interactions -  Action action = new Action ();
                      action.contextClick();
                      action.clickAndHold(fromElement).moveToElement(toElement).release().build().perform();
                      action.dragAndDropBy(Element,0,600) Horizontal,Vertical

browser profiles
1. Browser Extension
    ChromeOptions options = new ChromeOptions();
    options.addExtensions(new File("/path/to/extension.crx"));
    WebDriver driver = new ChromeDriver(options);
2. SSL Certificates
   options.setAcceptInsecureCerts(true);
3. custom preference for file download
   HashMap<String, Object> prefs = new HashMap<>();
   prefs.put("download.default_directory", "/path/to/target/folder");
   options.setExperimentalOption("prefs", prefs);
4. disable images in webpage
   options.addArguments("--disable-images"); 
5. disable notifications
    options.addArguments("--disable-notifications");



Navigation & Session Management
get(url) — Opens a specific URL in the browser.

getCurrentUrl() — Returns the URL of the active page.

getTitle() — Returns the title of the active page.

getPageSource() — Retrieves the raw HTML source code of the current page.

close() — Closes the active browser window.

quit() — Closes all open windows and terminates the WebDriver session.

getWindowHandle() — Retrieves the unique handle/ID of the current active window.

getWindowHandles() — Retrieves a set of handles/IDs for all open windows.

navigate().to(url) — Navigates to a new web page using the browser's navigation interface.

navigate().back() — Moves one step backward in the browser history.

navigate().forward() — Moves one step forward in the browser history.

navigate().refresh() — Reloads the current page.

manage().window().maximize() — Maximizes the browser window to fit the screen.

manage().window().minimize() — Minimizes the browser window to the taskbar.

manage().window().fullscreen() — Toggles the browser into full-screen view mode.

manage().window().getSize() — Retrieves the current window dimensions in pixels (width and height).

manage().window().setSize() — Resizes the browser window to specific pixel dimensions.

manage().window().getPosition() — Fetches the current X and Y screen coordinates of the browser window.

manage().window().setPosition() — Moves the browser window to a specified X and Y screen coordinate point.


Element Location & Identification
findElement(By.id()) — Locates a single element by its ID attribute.

findElements(By.id()) — Locates multiple elements matching an ID attribute.

findElement(By.name()) — Locates an element by its name attribute.

findElement(By.className()) — Locates an element using its CSS class name.

findElement(By.tagName()) — Locates an element by its HTML tag name.

findElement(By.linkText()) — Locates an anchor link using its exact text content.

findElement(By.partialLinkText()) — Locates an anchor link using a portion of its text content.

findElement(By.cssSelector()) — Locates an element using a CSS selector expression.

findElement(By.xpath()) — Locates an element using an XPath expression.

RelativeLocator.with(tagName).above() — Finds an element positioned above a reference element.

RelativeLocator.with(tagName).below() — Finds an element positioned below a reference element.

RelativeLocator.with(tagName).toLeftOf() — Finds an element positioned to the left of a reference element.

RelativeLocator.with(tagName).toRightOf() — Finds an element positioned to the right of a reference element.

RelativeLocator.with(tagName).near() — Finds an element positioned near a target reference element.

Element Interaction Methods
click() — Simulates a mouse click on a target web element.

sendKeys() — Types text or sends keystrokes into an input or textarea element.

clear() — Erases the existing contents of an input field.

submit() — Submits a parent form element to the server.

getText() — Extracts the inner text content of an element.

getAttribute() — Fetches the value of a specified HTML attribute.

getDomAttribute() — Fetches a property value directly from the live DOM.

getDomProperty() — Fetches the underlying JavaScript object property.

getCssValue() — Retrieves the computed CSS styling property value for an element.

isDisplayed() — Checks whether an element is currently visible on the web page.

isEnabled() — Checks whether a form element is active and enabled.

isSelected() — Checks whether a checkbox, radio button, or select option is currently selected or checked.

getRect() — Obtains a combined record of the element's dimensions and screen coordinates.

getScreenshotAs() — Captures a PNG image of a specific element and saves it.


Advanced User Actions (Action API)
moveToElement() — Hovers the mouse cursor over a target element.

clickAndHold() — Presses and holds down the left mouse button on an element.

release() — Releases a previously held mouse button.

contextClick() — Performs a right-click action on an element.

doubleClick() — Performs a double-click action on an element.

dragAndDrop() — Drags an element and drops it onto a target location.

dragAndDropBy() — Drags an element by specific X and Y pixel offset amounts.

keyDown() — Simulates holding down a modifier keyboard key (such as Shift or Ctrl).

keyUp() — Simulates releasing a modifier keyboard key.

pause() — Inserts a fixed delay duration inside a sequence of actions.

scrollByAmount() — Scrolls the window horizontally and vertically by specific pixel deltas.

scrollToElement() — Scrolls the view until the specified element becomes visible.

Frame, Alert & Pop-up Handling
switchTo().frame(index) — Switches the driver context to a sub-frame using its numerical index.

switchTo().frame(nameOrId) — Switches the context to a frame using its string ID or name attribute.

switchTo().frame(element) — Switches the context using a WebElement reference pointing to the frame.

switchTo().parentFrame() — Returns the driver context back to the immediate parent frame level.

switchTo().defaultContent() — Returns the context all the way back to the top-level main document.

switchTo().alert().text() — Reads the text message displayed inside an active alert dialog.

switchTo().alert().accept() — Clicks the OK or Accept button on a JavaScript alert.

switchTo().alert().dismiss() — Clicks the Cancel or Dismiss button on an alert.

switchTo().alert().sendKeys() — Inputs text into an interactive prompt alert box.

switchTo().newWindow(WindowType.TAB) — Opens and switches the driver focus to a fresh browser tab.

switchTo().newWindow(WindowType.WINDOW) — Opens and switches the driver focus to a fresh browser window.

Waiting & Synchronization Strategies
manage().timeouts().implicitlyWait() — Sets a global polling duration for the driver to wait when locating elements.

manage().timeouts().pageLoadTimeout() — Sets the maximum time limit allowed for a web page to finish loading.

manage().timeouts().scriptTimeout() — Sets the maximum time limit allowed for asynchronous scripts to execute.

WebDriverWait — An explicit wait conditional builder class used to pause execution until a specific condition is met.

ExpectedConditions.elementToBeClickable() — A wait condition that checks whether an element is visible and enabled so it can be clicked.

ExpectedConditions.visibilityOfElementLocated() — A wait condition that verifies an element is present in the DOM and visible on the page.

ExpectedConditions.presenceOfElementLocated() — A wait condition that checks whether an element is present anywhere in the DOM structure.

ExpectedConditions.alertIsPresent() — A wait condition that pauses execution until a JavaScript pop-up alert appears.

ExpectedConditions.titleContains() — A wait condition that checks whether the browser window title contains specific text.

Browser Configuration & Options
ChromeOptions / FirefoxOptions — Specialized browser customization profile classes used to configure driver settings.

addArguments("--headless") — Runs the browser in the background without launching graphical UI windows.

addArguments("--start-maximized") — Forces the browser to start up in a maximized state.

addArguments("--incognito") — Triggers a private browsing session container.

addArguments("--disable-infobars") — Hides browser automation warning banners or notification bars.

setProxy() — Routes all browser network traffic through a custom proxy server.

setAcceptInsecureCerts() — Automatically bypasses untrusted SSL security warnings and invalid certificate errors.

setExperimentalOption() — Modifies low-level browser developer preferences and experimental flags.

addExtensions() — Loads custom packed or unpacked browser extension files (.crx or .xpi) at startup.

setDownloadDirectory() — Programmatically overrides and redirects the default file saving path for downloads.




Limitation of Selenium 4
Limited desktop app support
Limited Mobile testing support
No builtin reporting tool
Performance Limitation - when running on parallel across multiple devices
Limited support for touch enabled devices
Cross browser compatibility - selenium supports multiple browser, but consistent behaviors across different version can sometimes be tricky.


TestNG - testing framework 

1. Annotations - BeforeSuite(), AfterSuite(), BeforeClass(), AfterClass(), BeforeTest(), AfterTest(), Test()
2. TestNG Asserts : Hard Assert - Assert.assertEquals() // if there are failures and then test is aborted.
                Soft Assert - SoftAssert sa = new SoftAssert(); If a certain test fails, SoftAssert will still continue with other tests.
                               sa.assertAll();
3. Dependent Test - @Test(dependesOnMethod = "testname", alwaysRun=true)
4. Disabling a test - @Test(enabled=false)
5. Timeout a test - @Test(timeout=3000)
6. priority - @Test(priority=0..10)
7. TestNG groups - @Test(group = "A")
            In testNG.xml
            <suite>
            <test>
            <groups>
            <define name = "regression">
            <include name = "test1"/>
            <include name = "test2"/>
            </define>
            <run>
            <include name = "regression"/>
            </run>
            </groups>
            </test>
            </suite>
8. Parameters -    @Test
                   @Parameters({"response"})
                 public void testMethod1(String response) throws InterruptedException {
                 String[] stringArray = response.split(",");
                    } 
9. Parallel execution - 	<suite name="Parallel TestSuite" parallel="methods" thread-count="2">
10. Data providers - 	@DataProvider(name = "inputs")
                         public object[][] data(){
                          return data;
                          }
                      @Test(dataProvider = inputs, dataProviderClass = data.class)
11. Listeners - ITestListener, ISuiteListener, IInvokedMethodListener, IRetryAnalyzer


Maven profiles - set of configuration values used to customize, set or override default in a Maven build process.
switch envs
customize dependencies
vary test execution
platform adaption
<profiles>
<!-- Production Profile -->
<profile>
<id>production</id>
<properties>
<db.url>jdbc:mysql://prod-server:3306/live_db</db.url>
</properties>
</profile>

    <!-- Testing Profile -->
    <profile>
      <id>testing</id>
      <properties>
        <db.url>jdbc:mysql://test-server:3306/test_db</db.url>
      </properties>
    </profile>
  </profiles>

mvn clean package -Pproduction

maven-surefire-plugin - used to run unit test, if a test fails it will abort the maven lifecycle ex: mvn clean test -Denv="uat"
maven-failsafe-plugin - If there are external systems associated with the test like (DB or SFTP connection), this will continue the execution even if 
                        there are failures and once the run is completed it will fail the build.
maven-assembly-plugin - used to create jar with dependencies 
maven-shade-plugin - same like above with better handling of merging dependencies and resolving class name conflicts.


selenium4 has native support for shadow DOM
SearchContext outerHost = webElement.getShadowRoot();
SearchContext innerHost = outerHost.findElement("#innerDOM").getShadowRoot();
innerHost.getShadowRoot().findElement("#element").click();

FluentWait with custom wait condition 
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30000));
Wait<WebDriver> fluent_wait = new FluentWait <> (driver)
.pollingEvery(5).ignoring(NoSuchElementException.class).ignoring(NoAlertPresentException.class)
.ignoring(TimeoutException.class).withMessage("Couldn't find the element in the DOM in the specified time frame")

Using Devtools to mock api response 

ChromeDriver driver = new ChromeDriver();
DevTools devTools = driver.getDevTools();
devTools.createSession();

import org.openqa.selenium.devtools.NetworkInterceptor;
import org.openqa.selenium.remote.http.Contents;
import org.openqa.selenium.remote.http.HttpResponse;
import org.openqa.selenium.remote.http.Route;

// Define the route and the mocked response
Route apiMock = Route.matching(req -> req.getUri().contains("/api/user/profile"))
.to(() -> req -> new HttpResponse()
.setStatus(200)
.addHeader("Content-Type", "application/json")
.setContent(Contents.utf8String("{\"name\": \"Mocked User\", \"role\": \"Admin\"}")));

// Initialize the NetworkInterceptor with the route configuration
try (NetworkInterceptor interceptor = new NetworkInterceptor(driver, apiMock)) {
// When this URL triggers the API call, the browser receives your mocked JSON string
driver.get("https://example.com");
}


Selenium's native .click() mimics a real user by interacting with the browser's graphics pipeline. 
It fails if the element is not strictly visible, clickable, or accessible in the viewport.
JavaScriptExecutor's arguments[0].click() bypasses the UI layer entirely.
It triggers the click event directly on the DOM element.







            




