package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class LoginValidation {
private WebDriver driver;
String browser = System.getProperty("browser", "chrome");
@Test
public void titilevalidation() {
	if(browser.equalsIgnoreCase("chrome")) {
		driver=new ChromeDriver();
	}
	else if(browser.equalsIgnoreCase("firefox")) {
		driver=new FirefoxDriver();
	}
	
	driver.get("https://www.google.com/");
	String title=driver.getTitle();
	System.out.println(title);
	driver.close();
	
}
}
