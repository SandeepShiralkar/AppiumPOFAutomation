package org.sandeepshiralkarlearning;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.sandeeplearning.testUtils.GS_BaseTest;
import org.sandeepshiralkarlearning.pageObjects.android.CartPage;
import org.sandeepshiralkarlearning.pageObjects.android.ProductCatalog;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class GS_eCommerce_TC4_HybridApp extends GS_BaseTest {
	
	public String productName;
	
	@BeforeMethod
	public void preSetup() {
		formPage.setActivity();
		
	}

	// This is a test class, it will contain test methods	
	@Test(dataProvider = "getData", groups = "smoke")
	
	public void FillForm(HashMap<String, String> input) throws InterruptedException {
		
		// formPage object is created in base class and initialized in @BeforeClass method, so we can directly use it here
		formPage.setNameField(input.get("name"));
		formPage.setGender(input.get("gender"));
		formPage.setCountry(input.get("country"));
		ProductCatalog productCatalog = formPage.submitForm();
		
		String pageName = productCatalog.getToolbarTitle();
		Assert.assertEquals(pageName, "Products");
		System.out.println("Page Name: " + pageName);
		
		productCatalog.addProductToCartByIndex(0);
		productCatalog.addProductToCartByIndex(0);
		CartPage cartPage = productCatalog.goToCartPage();
		
		wait.until(ExpectedConditions.attributeContains(driver.findElement(By.id("com.androidsample.generalstore:id/toolbar_title")), "text", "Cart"));
		Thread.sleep(2000);
		
		double totalSum = cartPage.getProductSum();
		double totalAmountValue = cartPage.getTotalAmount();
		
		Assert.assertEquals(totalSum, totalAmountValue);
		System.out.println("Total value of products: " + totalAmountValue);
		
		cartPage.getalertTitle();
		cartPage.acceptTermsConditions();
		cartPage.submitOrder();
		
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		
		// Wait for name field to be visible and send keys
//		wait.until(ExpectedConditions.elementToBeClickable(
//				By.id("com.androidsample.generalstore:id/nameField")))
//			.sendKeys("Sandeep");
//		
//		driver.hideKeyboard();
//		
		// Wait for female radio button to be clickable
//		wait.until(ExpectedConditions.elementToBeClickable(
//				By.id("com.androidsample.generalstore:id/radioFemale"))).click();
		
		
//		wait.until(ExpectedConditions.elementToBeClickable(
//		        By.xpath("//android.widget.TextView[@resource-id='android:id/text1']"))).click();
		
		// Wait for country spinner to be clickable
//		wait.until(ExpectedConditions.elementToBeClickable(By.id("com.androidsample.generalstore:id/spinnerCountry"))).click();
		
		
//		WebElement countryOption = driver.findElement(
//				AppiumBy.androidUIAutomator(
//						"new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"Brazil\"))"));
//		countryOption.click();
		
//		System.out.println("Country option found and clicked: " + countryOption.getText());
			
		
		// Wait for Let's Shop button to be clickable
//		wait.until(ExpectedConditions.elementToBeClickable(
//				By.id("com.androidsample.generalstore:id/btnLetsShop"))).click();
			
		
		// Wait for product list to be visible and add first two product to cart
//		String pageName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.androidsample.generalstore:id/toolbar_title"))).getText();
//		
//		System.out.println("Page Name: " + pageName);
		
		// Add first product to cart
		
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//android.widget.TextView[@text='ADD TO CART'])[1]"))).click();
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//android.widget.TextView[@text='ADD TO CART'])[1]"))).click();
//				
		// clicking on cart icon and confirming that the same product is added to cart
	//	driver.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
		
				
		//user is on cart page, confirming that the product added to cart is the same as selected before
//		wait.until(ExpectedConditions.attributeContains(driver.findElement(By.id("com.androidsample.generalstore:id/toolbar_title")), "text", "Cart"));
//		Thread.sleep(2000);
		
		
		
//		List<WebElement> productPrices = driver.findElements(By.id("com.androidsample.generalstore:id/productPrice"));
//		int count = productPrices.size();
//		double totalSum = 0;
//		for(int i=0; i<count; i++) {
//			String price = productPrices.get(i).getText();
//			double priceValue = Double.parseDouble(price.substring(1));
//			totalSum += priceValue;
//		}
		
//		String totalAmount = driver.findElement(By.id("com.androidsample.generalstore:id/totalAmountLbl")).getText();
//		double totalAmountValue = Double.parseDouble(totalAmount.substring(1));
		
		
//		WebElement longpresstermButton = driver.findElement(By.id("com.androidsample.generalstore:id/termsButton"));
//		LongPressAction(longpresstermButton);
		
		
		
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.androidsample.generalstore:id/alertTitle"))).isDisplayed();
//		Assert.assertEquals(driver.findElement(By.id("com.androidsample.generalstore:id/alertTitle")).getText(), "Terms Of Conditions");
//		
//		String alertTitle = driver.findElement(By.id("com.androidsample.generalstore:id/alertTitle")).getText();
//		System.out.println("Alert Title: " + alertTitle);
		
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("android:id/button1"))).click();
//		wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.className("android.widget.CheckBox"))).click();
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.androidsample.generalstore:id/btnProceed"))).click();
		
		Thread.sleep(20000);
		
		Set<String> contexts = driver.getContextHandles();
		for(String contextName : contexts) {
			System.out.println("Context Name: " + contextName);
		}
		
		driver.context("WEBVIEW_com.androidsample.generalstore");
		driver.findElement(By.name("q")).sendKeys("Appium Automation");
		driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
		driver.pressKey(new KeyEvent(AndroidKey.BACK));
		
		Thread.sleep(5000);
		
	}
	
	
	
	@DataProvider
	public Object[][] getData() throws IOException {
		
		List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\org\\sandeepshiralkarlearning\\testData\\ecommerceTestData.csv"); //method is used to provide data to the test method. It returns a 2D array of objects, where each row represents a set of data for the test method. In this case, we are providing one set of data with name
		return new Object[][] { {data.get(0)}};
	}

}
