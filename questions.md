1.  framework used - page object model with page factory, singleton and factory design pattern; 
    In each page class action method page class reference is returned instead of new obj ref of page class in test methods.
2. Reusable methods - we have created EcommerceUtils, SeleniumUtils classes where all the generic methods are reused in the page object and test class.
3. How to get data from external files - we are handling via json files Using java utility to read from json file, 
   excel files using APACHE POI and pass to test using Testng data providers.
4. How are you achieving parallel test - Through testng.xml using parallel attribute and setting the scope to test/class
   And, using ThreadLocalClass wherever needed for the variables shares test data. 
5. static variables - cannot achieve parallel tests. best to avoid in situation where 2 threads shares same variables i.e webdriver.
6. Global properties - using Env Properties class has ability to read any properties file 
7. How to execute selected test - Using testng group concept configuring in the testng.xml, also we create profiles in pom file to run using the id
8. How to handle flaky test - Implemented IRetryAnalyzer interface in the framework.
9. 

