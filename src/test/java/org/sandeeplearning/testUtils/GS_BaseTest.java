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
import org.sandeepshiralkarlearning.pageObjects.android.FormPage;
import org.sandeepshiralkarlearning.utils.AppiumUtils;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.ITestContext;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class GS_BaseTest extends AppiumUtils {
	// This is a base test class, not a test itself
	
	public AndroidDriver driver;
	public AppiumDriverLocalService service;
	public FormPage formPage;
	protected WebDriverWait wait;
	
	// Default constructor with null driver for initialization
	public GS_BaseTest() {
		super(null);
	}
	
	@BeforeClass(alwaysRun=true)
	public void ConfigureAppium(ITestContext context) throws MalformedURLException, URISyntaxException, IOException {
	
			Properties props = new Properties();
			FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\org\\sandeepshiralkarlearning\\resources\\data.properties");
			props.load(fis);
			
			String ipAddress = props.getProperty("ipAddress");
			String port = props.getProperty("port");
			
			service = startAppiumServer(ipAddress, Integer.parseInt(port));
			
			UiAutomator2Options options = new UiAutomator2Options();
			options.setDeviceName(props.getProperty("AndriodDeviceName"));
			
			// download the chromeDriver executable and set the path here if you want to test on chrome browser in case of hybrid app
			options.setChromedriverExecutable("C:\\Users\\sande\\eclipse-workspace\\AppiumAutomation\\AppiumAutomation\\src\\test\\java\\resources\\chromedriver.exe");
						
			
			
			options.setApp(System.getProperty("user.dir")+"\\src\\test\\java\\org\\sandeepshiralkarlearning\\resources\\General-Store.apk");
		
						
			options.setAutoGrantPermissions(true);
			options.setCapability("adbExecTimeout", 60000);
			options.setCapability("appWaitDuration", 60000);
			options.setCapability("uiautomator2ServerLaunchTimeout", 120000);
			
			driver = new AndroidDriver(service.getUrl(), options);
			super.driver = driver; // Update parent class AppiumUtils driver field
			wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			formPage = new FormPage(driver);
		
	}
	
	
	@AfterClass(alwaysRun=true)
	public void tearDown() {
	
		driver.quit();
		service.stop();
		
	}
	

}