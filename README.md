Selenium Webdriver - automates browser providing experience of a real user interacting with the browser.

Selenium Architecture - When a client code is executed A HTTP request/response sent to browser driver and the browser driver communicates with 
real browser via HTTP server. HTTP server controls what needs to be executed and the response received from browser is sent to browser driver and to client code.

Selenium3 - Between Client code and browser driver JSON wire protocol which used to encode/decode the request/response and there was no direct communication.
Selenium4 - JSON wire protocol is replaced by World Wide Web Consortium (W3C) making communication between client and browser driver direct and faster.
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





