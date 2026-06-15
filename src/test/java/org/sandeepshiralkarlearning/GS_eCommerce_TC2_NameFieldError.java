package org.sandeepshiralkarlearning;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.sandeeplearning.testUtils.GS_BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.Activity;

public class GS_eCommerce_TC2_NameFieldError extends GS_BaseTest {
	
	public String productName;
	
	@BeforeMethod(alwaysRun=true)
	public void preSetup() {
		// This method will be executed before each test method, it can be used to set up the preconditions for the test methods. It can be used to navigate to the form page before each test method.
		Activity activity = new Activity("com.androidsample.generalstore", "com.androidsample.generalstore.MainActivity");
		//((JavascriptExecutor)driver).executeScript("mobile: startActivity", ImmutableMap.of("appPackage", "io.appium.android.apis", "appActivity", "io.appium.android.apis.preference.PreferenceDependencies"));
		((JavascriptExecutor)driver).executeScript("mobile: startActivity", 
				ImmutableMap.of("intent","com.androidsample.generalstore/com.androidsample.generalstore.MainActivity\");"));
		
	}

	// This is a test class, it will contain test methods
	@Test(groups = "smoke")
	public void FillForm() throws InterruptedException {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		
		driver.hideKeyboard();
		
		// Wait for female radio button to be clickable
		wait.until(ExpectedConditions.elementToBeClickable(
				By.id("com.androidsample.generalstore:id/radioFemale"))).click();
		
		
		wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//android.widget.TextView[@resource-id='android:id/text1']"))).click();
		
		// Wait for country spinner to be clickable
//		wait.until(ExpectedConditions.elementToBeClickable(By.id("com.androidsample.generalstore:id/spinnerCountry"))).click();
		
		
		WebElement countryOption = driver.findElement(
				AppiumBy.androidUIAutomator(
						"new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"Brazil\"))"));
		countryOption.click();
		
		System.out.println("Country option found and clicked: " + countryOption.getText());
			
		
		// Wait for Let's Shop button to be clickable
		wait.until(ExpectedConditions.elementToBeClickable(
				By.id("com.androidsample.generalstore:id/btnLetsShop"))).click();
			
		
//		String toastermsg = driver.findElement(By.xpath("//android.widget.Toast[1]")).getAttribute("name");

		//Or with wait
		String toastermsg = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//android.widget.Toast[1]"))).getAttribute("text");
		Assert.assertEquals(toastermsg, "Please enter your name");
		
		Thread.sleep(2000);
		
		
		
	}

	@Test
	public void FillForm_positiveflow() throws InterruptedException {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		
		driver.hideKeyboard();
		
		wait.until(ExpectedConditions.elementToBeClickable(
				By.id("com.androidsample.generalstore:id/nameField")))
		.sendKeys("Sandeep");
		
		// Wait for female radio button to be clickable
		wait.until(ExpectedConditions.elementToBeClickable(
				By.id("com.androidsample.generalstore:id/radioFemale"))).click();
		
		
		wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//android.widget.TextView[@resource-id='android:id/text1']"))).click();
		
		// Wait for country spinner to be clickable
//		wait.until(ExpectedConditions.elementToBeClickable(By.id("com.androidsample.generalstore:id/spinnerCountry"))).click();
		
		
		WebElement countryOption = driver.findElement(
				AppiumBy.androidUIAutomator(
						"new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"Brazil\"))"));
		countryOption.click();
		
		System.out.println("Country option found and clicked: " + countryOption.getText());
			
		
		// Wait for Let's Shop button to be clickable
		wait.until(ExpectedConditions.elementToBeClickable(
				By.id("com.androidsample.generalstore:id/btnLetsShop"))).click();
			
		
//		String toastermsg = driver.findElement(By.xpath("//android.widget.Toast[1]")).getAttribute("name");

		//Or with wait
		String toastermsg = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//android.widget.Toast[1]"))).getAttribute("text");
		Assert.assertEquals(toastermsg, "Please enter your name");
		
		Thread.sleep(2000);
		
		
		
	}
}
