package org.sandeeplearning.testUtils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.sandeepshiralkarlearning.pageObjects.iOS.ActivityIndicators;
import org.sandeepshiralkarlearning.pageObjects.iOS.HomePage;
import org.sandeepshiralkarlearning.utils.AppiumUtils;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.ITestContext;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;


public class iOS_BaseTest extends AppiumUtils {
	// This is a base test class, not a test itself
	
	public iOS_BaseTest(AppiumDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}


	public IOSDriver driver;
	public AppiumDriverLocalService service;
	public HomePage homePage;
	
	@BeforeClass(alwaysRun=true)
	public void ConfigureAppium(ITestContext context) throws MalformedURLException, URISyntaxException, IOException {
	
		Properties props = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\org\\sandeepshiralkarlearning\\resources\\data.properties");
		props.load(fis);
		
		String ipAddress = props.getProperty("ipAddress");
		String port = props.getProperty("port");
		
		service = startAppiumServer(ipAddress, Integer.parseInt(port));
			
			XCUITestOptions options = new XCUITestOptions();
			options.setDeviceName(props.getProperty("iOSDeviceName"));
			options.setApp("C:\\Program Files\\ios-uicatalog-master\\UIKitCatalog\\UIKitCatalog.xcodeproj\\build\\Debug-iphonesimulator\\UIKitCatalog.app");
			
			//options.setApp("C:\\Users\\sande\\eclipse-workspace\\AppiumAutomation\\AppiumAutomation\\src\\test\\java\\resources\\TestApp 3.apk");
			options.setPlatformVersion("15.5");
			//Appium -> WebdriverAgent -> xcodebuild -> Simulator -> IOSApp
			options.setWdaLaunchTimeout(Duration.ofSeconds(20));
			
			
			driver = new IOSDriver(service.getUrl(), options);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			homePage = new HomePage(driver);
		
	}
	
	
	@AfterClass(alwaysRun=true)
	public void tearDown() {
	
		driver.quit();
		service.stop();
		
	}
	

}