package testcases;

import org.junit.Assert;
import org.testng.annotations.Test;

import base.baseclass;
import dataprovider.customdataprovider;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest extends baseclass{
	
	
	@Test(dataProvider="logindetails",dataProviderClass=customdataprovider.class)
	public void loginToApplication(String uname,String pass)
	{
		
		LoginPage login=new LoginPage(driver);
		login.loginToApplication(uname,pass);
		HomePage home=new HomePage(driver);
		Assert.assertTrue(home.getWelcomeMsg().contains("Welcome"));
		home.clickOnSignOut();
		Assert.assertTrue(login.isSignInPresent());;
	}
}
