package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	WebDriver driver;
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
}
	By user=By.id("email1");
	By password=By.name("password1");
	By login=By.xpath("//button[@type='submit' and @class='submit-btn']");
	public void loginToApplication(String username,String password1)
	{
		driver.findElement(user).sendKeys(username);
		driver.findElement(password).sendKeys(password1);
		driver.findElement(login).click();
	}
	public boolean isSignInpresent()
	{
		return driver.findElement(loginHeader).isDisplayed();
	}
}
