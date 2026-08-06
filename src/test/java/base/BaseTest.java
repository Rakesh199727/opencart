package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import driver.DriverFactory;


public class BaseTest {
	
	WebDriver driver;
	
	@BeforeMethod
	public void setUp()
	{
		DriverFactory.initDriver();
		driver = DriverFactory.getDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
	}
	
	@AfterMethod
	public void tearDown()
	{
		DriverFactory.quitDriver();
	}
}
