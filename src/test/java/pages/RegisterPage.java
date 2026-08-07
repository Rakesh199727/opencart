package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import net.bytebuddy.asm.MemberSubstitution.FieldValue;

public class RegisterPage extends BasePage{

	public RegisterPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(id = "input-firstname")
	WebElement firstname;
	
	@FindBy(id ="input-lastname")
	WebElement lastname;
	
	@FindBy(id ="input-email")
	WebElement email;
	
	@FindBy(id ="input-telephone")
	WebElement telephone;
	
	@FindBy(id ="input-password")
	WebElement password;
	
	@FindBy(id ="input-confirm")
	WebElement confirmPwd;
	
	@FindBy(xpath = "(//input[contains(@name,'newsletter')])[1]")
	WebElement yesBtn;
	
	@FindBy(xpath = "(//input[contains(@name,'newsletter')])[2]")
	WebElement noBtn;
	
	@FindBy(css = "input[name='agree']")
	WebElement agreeBtn;
	
	@FindBy(css = "input[value='Continue']")
	WebElement continueBtn;
	
	
	public String getPageTitle()
	{
		String title  = driver.getTitle();
		return title;
	}
	
	public void enterFirstName(String name)
	{
		firstname.sendKeys(name);
	}
	
	public void enterLastName(String last)
	{
		lastname.sendKeys(last);
	}
	
	public void enterEmailAddress(String mailId)
	{
		email.sendKeys(mailId);
	}
	
	public void enterTelephoneNumber(String phone)
	{
		telephone.sendKeys(phone);
	}
	
	public void enterPasswords(String pass)
	{
		password.sendKeys(pass);
		confirmPwd.sendKeys(pass);
	}
	
	public void clickSubscribeBtn()
	{
		noBtn.click();
	}
	
	public void clickOnContnue()
	{
		continueBtn.click();
	}

}
