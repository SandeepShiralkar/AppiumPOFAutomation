package org.sandeepshiralkarlearning.pageObjects.iOS;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.sandeepshiralkarlearning.utils.iOSActions;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class ActivityIndicators extends iOSActions {
	
	IOSDriver driver;

	// Constructor
	public ActivityIndicators(IOSDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	//locators
//	@iOSXCUITFindBy(accessibility = "Activity Indicators")
//	private WebElement activityIndicators;
	
	@iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == 'Text Entry'`]")
	private WebElement textEntry;
	
	@iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeCell'`]")
	private WebElement textBox;
	
	@iOSXCUITFindBy(accessibility = "OK")
	private WebElement okButton;
	
	@iOSXCUITFindBy(iOSNsPredicate = "type == 'XCUIElementTypeStaticText' AND value	BEGINSWITH[c] 'Confirm'")
	private WebElement confirmPopup;
	
	@iOSXCUITFindBy(iOSNsPredicate = "label == 'Confirm'")
	private WebElement submit;
	
	//Methods to interact with the elements on the home page
	
//	public void clickOnActivityIndicators() {
//		activityIndicators.click();
//	}
	
	public void clickToEntryText(String enteredText) {
		textEntry.click();
		textBox.sendKeys(enteredText);
		okButton.click();
		
	}
	
	public void clickOnConfirmPopup() {
		confirmPopup.click();
		submit.click();
	}
	
	
	
	
}
