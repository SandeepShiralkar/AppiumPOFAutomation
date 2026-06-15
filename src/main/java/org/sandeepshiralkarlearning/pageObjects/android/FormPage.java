package org.sandeepshiralkarlearning.pageObjects.android;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.sandeepshiralkarlearning.utils.AndroidActions;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.android.Activity;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class FormPage extends AndroidActions{
	
	// Wait for name field to be visible and send keys
	//wait.until(ExpectedConditions.elementToBeClickable(
		//	By.id("com.androidsample.generalstore:id/nameField")))
		//.sendKeys("Sandeep");
	AndroidDriver driver;

	// Constructor
	public FormPage (AndroidDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	
	//Locators
	@AndroidFindBy(id = "com.androidsample.generalstore:id/nameField")
	private WebElement nameField;
	
	//wait.until(ExpectedConditions.elementToBeClickable(
		//	By.id("com.androidsample.generalstore:id/radioFemale"))).click();
	
	@AndroidFindBy(id = "com.androidsample.generalstore:id/radioFemale")
	private WebElement femaleRadioButton;
	
	@AndroidFindBy(id = "com.androidsample.generalstore:id/radioMale")
	private WebElement maleRadioButton;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='android:id/text1']")
	private WebElement selectCountry;
	
	
	@AndroidFindBy(id = "com.androidsample.generalstore:id/btnLetsShop")	
	private WebElement letsShopButton;
	
	
	
	//Action Methods
	public void setNameField(String name) {
		nameField.sendKeys(name);
		driver.hideKeyboard();
	}
	
	public void setGender(String gender) {
		if (gender.contains("female")) {
			femaleRadioButton.click();
			} else {
				maleRadioButton.click();
			}
		
	}
	
	public void setCountry(String countryName) {
		selectCountry.click();
		scrollToText(countryName);
		driver.findElement(By.xpath("//android.widget.TextView[@text='"+countryName+"']")).click();
	}
	
	public ProductCatalog submitForm() {
		letsShopButton.click();
		// instead of creating a new object of product catalog in test class, we can return the product catalog page object here itself as we are navigating to that page after clicking on let's shop button
		// this way we can directly use the product catalog object in test class without creating a new object there
		// this should be done only in case where we are sure of landing on new page after performing action on current page.
		return new ProductCatalog(driver);
	}
	
	public void setActivity() {
		// This method will be executed before each test method, it can be used to set up the preconditions for the test methods. It can be used to navigate to the form page before each test method.
		Activity activity = new Activity("com.androidsample.generalstore", "com.androidsample.generalstore.MainActivity");
		//((JavascriptExecutor)driver).executeScript("mobile: startActivity", ImmutableMap.of("appPackage", "io.appium.android.apis", "appActivity", "io.appium.android.apis.preference.PreferenceDependencies"));
		((JavascriptExecutor)driver).executeScript("mobile: startActivity", 
				ImmutableMap.of("intent","com.androidsample.generalstore/com.androidsample.generalstore.MainActivity\");"));
		
	}
	
	
	
}
