package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

	 WebDriver driver;
	 public HomePage(WebDriver driver)
	 {
		 this.driver=driver;
		 
	 }
	 By signOut=By.xpath("//button[normalize-space()='Sign Out']");
			 By WelcomeMsg=By.xpath("/h4");
			 
			 public void clickOnSignOut()
			 {
				 driver.findElement(signOut).click();
			 }
			 public String getwelcomeMsg()
			 {
				 return driver.findElement(WelcomeMsg).getText();
			 }
}
