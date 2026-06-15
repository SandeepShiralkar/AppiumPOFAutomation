package org.sandeeplearning.testUtils;

import java.io.IOException;

import org.sandeepshiralkarlearning.utils.AppiumUtils;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import io.appium.java_client.AppiumDriver;

public class Listeners extends AppiumUtils implements ITestListener {
	
	AppiumDriver driver;
	ExtentReports extent = ExtentReporterTest.getReporterObject();
	ExtentTest test;
	
	public Listeners() {
		// Default constructor
		super(null);
	}
	
	public Listeners(AppiumDriver driver) {
		super(driver);
		this.driver = driver;
	}
	
	@Override
	public void onTestStart(ITestResult result) {
		test = extent.createTest(result.getMethod().getMethodName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.log(Status.PASS, "Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		test.log(Status.FAIL,result.getThrowable());
		try {
			test.addScreenCaptureFromPath(getScreenshot(result.getMethod().getMethodName(), driver));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
	}

}
