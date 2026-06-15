package org.sandeepshiralkarlearning.pageObjects.android;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.sandeepshiralkarlearning.utils.AndroidActions;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class ProductCatalog extends AndroidActions {
	
	AndroidDriver driver;
	
	// Constructor
	public ProductCatalog(AndroidDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	//Locators
	@AndroidFindBy(id = "com.androidsample.generalstore:id/toolbar_title")
	private WebElement toolbarTitle;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='ADD TO CART']")
	public List<WebElement> addToCart;
	
	@AndroidFindBy(id = "com.androidsample.generalstore:id/appbar_btn_cart")
	public WebElement cartButton;
	
	//Action Methods
	public String getToolbarTitle() {
		return toolbarTitle.getText();
	}
	
	public void addProductToCartByIndex(int index) {
		addToCart.get(index).click();
	}
	
	public CartPage goToCartPage() throws InterruptedException {
		cartButton.click();
		Thread.sleep(2000);
		return new CartPage(driver);
	}

}
