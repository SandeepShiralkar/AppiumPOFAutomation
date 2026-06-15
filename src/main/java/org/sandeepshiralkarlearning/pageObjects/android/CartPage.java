package org.sandeepshiralkarlearning.pageObjects.android;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.sandeepshiralkarlearning.utils.AndroidActions;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.testng.Assert;

public class CartPage extends AndroidActions {
	
	AndroidDriver driver;
	
	// Constructor
	public CartPage(AndroidDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	//Locators
	@AndroidFindBy(id = "com.androidsample.generalstore:id/productPrice")
	private List<WebElement> productPrices;
	
	@AndroidFindBy(id = "com.androidsample.generalstore:id/totalAmountLbl")
	private WebElement totalAmount;
	
	@AndroidFindBy(id = "com.androidsample.generalstore:id/termsButton")
	private WebElement termsButton;
	
	@AndroidFindBy(id = "com.androidsample.generalstore:id/alertTitle")
	private WebElement alertTitle;
	
	@AndroidFindBy(id = "android:id/button1")
	private WebElement alertAcceptButton;
	
	@AndroidFindBy(className = "android.widget.CheckBox")
	private WebElement checkbox;
	
	@AndroidFindBy(id = "com.androidsample.generalstore:id/btnProceed")
	private WebElement proceedButton;
	
	
	
	//Action Methods
	
	public List<WebElement> getProductPrices() {
		return productPrices;
	}
	
	public double getProductSum() {
		int count = productPrices.size();
		double totalSum = 0;
		for(int i=0; i<count; i++) {
			String price = productPrices.get(i).getText();
			double priceValue = Double.parseDouble(price.substring(1));
			totalSum += priceValue;
		}
		return totalSum;
	}
	
	public double getTotalAmount() {
		String total = totalAmount.getText();
		double totalAmountValue = Double.parseDouble(total.substring(1));
		return totalAmountValue;
	}
	
	public void acceptTermsConditions() {
		LongPressAction(termsButton);
		alertAcceptButton.click();
	}
	
	public void submitOrder() {
		checkbox.click();
		proceedButton.click();
	}
	
	public void getalertTitle() {
		String alertTitleText = alertTitle.getText();
		String alertTitleisDisplayed = String.valueOf(alertTitle.isDisplayed());
		System.out.println("Alert Title: " + alertTitleText);
		System.out.println("Is Alert Title Displayed: " + alertTitleisDisplayed);
		Assert.assertEquals(alertTitleText, "Terms Of Conditions");
		
	}
	
	
}
