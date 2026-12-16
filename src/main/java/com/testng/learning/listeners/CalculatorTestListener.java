
package com.testng.learning.listeners;

import com.testng.learning.reports.ExtentReportManager;
import org.testng.ISuite;
import org.testng.ISuiteListener;

public class CalculatorTestListener implements ISuiteListener {

    @Override
    public void onStart(ISuite suite) {
        ExtentReportManager.getInstance();
        System.out.println("TEST SUITE STARTED: " + suite.getName());
    }

    @Override
    public void onFinish(ISuite suite) {
        ExtentReportManager.flushReport();

        System.out.println("TEST SUITE FINISHED: " + suite.getName());
        System.out.println("REPORT : test-output/ExtentReport.html");
    }
}
