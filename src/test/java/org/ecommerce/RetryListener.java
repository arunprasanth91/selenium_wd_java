package org.ecommerce;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryListener implements IRetryAnalyzer {
    int count = 0;
    int maxtry = 1;

    @Override
    public boolean retry(ITestResult iTestResult) {
        while (count < maxtry) {
            count ++;
            return true;
        }
        return false;
    }
}
