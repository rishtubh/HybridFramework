package browserFactory;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class BrowserFactory {
	
	static WebDriver driver;
	
	public static WebDriver getBrowserInstance() {
		return driver;	
	}
	
	public static WebDriver startBrowser(String browserName, String applicationURL) {
		
		if (browserName == null || browserName.trim().isEmpty()) {
			System.out.println("⚠ Browser name not provided, defaulting to Chrome.");
			browserName = "chrome";
		}

		browserName = browserName.toLowerCase();

		if (browserName.contains("chrome") || browserName.contains("gc") || browserName.contains("google")) {
			driver = new ChromeDriver();
		} 
		else if (browserName.contains("firefox") || browserName.contains("ff")) {
			driver = new FirefoxDriver();
		} 
		else if (browserName.contains("safari")) {
			driver = new SafariDriver();
		} 
		else if (browserName.contains("edge") || browserName.contains("msedge")) {
			driver = new EdgeDriver();
		} 
		else {
			System.out.println("⚠ Invalid browser name: " + browserName + " → launching Chrome by default.");
			driver = new ChromeDriver();
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(20));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(applicationURL);
		
		return driver;
	}
}
