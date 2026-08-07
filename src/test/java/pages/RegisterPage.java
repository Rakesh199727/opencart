package pages;

import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage{

	public RegisterPage(WebDriver driver) {
		super(driver);
	}
	
	
	
	public String getPageTitle()
	{
		String title  = driver.getTitle();
		return title;
	}

}
