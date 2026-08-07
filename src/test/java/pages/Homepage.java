package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Homepage extends BasePage{

	public Homepage(WebDriver driver) {
		super(driver);
	}
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	
	@FindBy(xpath = "//span[text()='My Account']")
	WebElement accountBtn;
	
	@FindBy(xpath = "//a[text()='Register']")
	WebElement registerBtn;
	
	@FindBy(xpath = "//a[text()='Login']")
	WebElement loginBtn;
	
	public void clickRegisterBtn()
	{
		wait.until(ExpectedConditions.visibilityOf(accountBtn));
		accountBtn.click();
		registerBtn.click();
		
	}
	

}
