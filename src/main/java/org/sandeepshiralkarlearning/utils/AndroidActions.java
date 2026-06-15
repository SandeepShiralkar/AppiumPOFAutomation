package org.sandeepshiralkarlearning.utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class AndroidActions extends AppiumUtils {
	
	AppiumDriver driver;
	
	public AndroidActions(AppiumDriver driver) {
		// Constructor
		super(driver);
		this.driver = driver;
	}

	public void LongPressAction(WebElement element) {
		
		((JavascriptExecutor)driver).executeScript("mobile: longClickGesture", ImmutableMap.of("elementId", (
				(RemoteWebElement) element).getId(), "duration", 2000));
		
	}
	
	public void scrollToText(String text) {
		
		driver.findElement(
				AppiumBy.androidUIAutomator(
						"new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\""+text+"\"))"));
		
	}
	
	public void SwipeAction(WebElement element, String direction) {
		
		((JavascriptExecutor)driver).executeScript("mobile: swipeGesture", ImmutableMap.of(
				"elementId", ((RemoteWebElement)element).getId(),
				"direction", direction,
				"percent", 0.75
		));
		
	}
	
	public void DragAndDropAction(WebElement source, int endX, int endY) {
		
		((JavascriptExecutor)driver).executeScript("mobile: dragGesture",
				ImmutableMap.of("elementId", ((RemoteWebElement) source).getId(), "endX", 600, "endY", 600));
		
	}
	
}
