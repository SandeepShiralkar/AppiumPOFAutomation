package org.sandeepshiralkarlearning.pageObjects.iOS;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.sandeepshiralkarlearning.utils.iOSActions;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class HomePage extends iOSActions {
	
	IOSDriver driver;

	// Constructor
	public HomePage(IOSDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	//locators
	@iOSXCUITFindBy(accessibility = "Activity Indicators")
	private WebElement activityIndicators;
	
	//Methods to interact with the elements on the home page
	
	public ActivityIndicators clickOnActivityIndicators() {
		activityIndicators.click();
		return new ActivityIndicators(driver);
	}
	
	
}
