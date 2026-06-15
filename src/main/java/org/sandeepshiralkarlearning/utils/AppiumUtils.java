package org.sandeepshiralkarlearning.utils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class AppiumUtils {
	
	// This class will contain utility methods that can be used in any test class. It will contain methods that are common to all test classes, such as waiting for an element to appear, taking screenshots, etc.
	public AppiumDriver driver;
	public AppiumDriverLocalService service;
	
	public AppiumUtils(AppiumDriver driver) {
		// Constructor
		this.driver = driver;
	}
	
	public WebDriverWait getWait() {
		// This method returns a WebDriverWait object that can be used to wait for elements
		return new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	public void waitForElementToAppear(WebElement ele) {
		
		// This method will wait for an element to appear on the screen. It can be used in any test class to wait for an element to appear before interacting with it.
		WebDriverWait wait = getWait();
		wait.until(ExpectedConditions.visibilityOf(ele));
	}
	
	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException {
		
		// This method will read the JSON file and convert it into a List of HashMaps. Each HashMap will represent a JSON object in the array. The keys of the HashMap will be the keys of the JSON object and the values of the HashMap will be the values of the JSON object.
		
		String jsonContent = FileUtils.readFileToString(new File(filePath), StandardCharsets.UTF_8);
		
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>(){});
		return data;
	}
	
	public AppiumDriverLocalService startAppiumServer(String ipAddress, int port) {
		// This method will start the Appium server. It can be used in any test class to start the Appium server before running the tests.
		service = new AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\sande\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
				.withIPAddress(ipAddress).usingPort(port).build();
			service.start();
			return service;
	}
	
	public String getScreenshot(String testCaseName, AppiumDriver driver) throws IOException {
		// This method will take a screenshot of the current screen and save it to the specified location. It can be used in any test class to take a screenshot when a test case fails.
		File source = driver.getScreenshotAs(OutputType.FILE);
		String destinationFile = System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
		FileUtils.copyFile(source, new File(destinationFile));
		return destinationFile;
	}
}
