package org.sandeepshiralkarlearning.utils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;

public class iOSActions extends AppiumUtils {
	
	AppiumDriver driver;
	
	public iOSActions(AppiumDriver driver) {
		// Constructor
		super(driver);
		this.driver = driver;
	}

	public void LongPressAction(WebElement increment) {
		
		Map<String, Object> params = new HashMap<>();
		params.put("elementId", ((RemoteWebElement) increment).getId());
		params.put("duration", 2000);
		
		driver.executeScript("mobile: touchAndHold", params);
	}
	
	public void scrollToWebElement(WebElement scrollTest) {
		
		Map<String, Object> params = new HashMap<>();
		params.put("Direction", "down");
		params.put("elementId", ((RemoteWebElement) scrollTest).getId());
		
		driver.executeScript("mobile: scroll", params);
		
	}
	
	public void SwipeAction(WebElement element, String direction) {
		
		Map<String, Object> params1 = new HashMap<String, Object>();
		params1.put("direction", "left");
		driver.executeScript("mobile: swipe", params1);
		
	}
	
	public void DragAndDropAction(WebElement source, int endX, int endY) {
		
		((JavascriptExecutor)driver).executeScript("mobile: dragGesture",
				ImmutableMap.of("elementId", ((RemoteWebElement) source).getId(), "endX", 600, "endY", 600));
		
	}
	
}
