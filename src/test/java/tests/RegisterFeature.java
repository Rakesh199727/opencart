package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.Homepage;
import pages.RegisterPage;

public class RegisterFeature extends BaseTest{

	@Test
	public void verifyUserIsNavigatedToRegisterPage()
	{
		Homepage hp = new Homepage(driver);
		hp.clickRegisterBtn();
		
		RegisterPage rp = new RegisterPage(driver);
		Assert.assertEquals(rp.getPageTitle(), "Register Account", "Register page title is incorrect.");
	}
	
}
