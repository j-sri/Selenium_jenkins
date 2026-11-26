package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginValidation {
private WebDriver driver;
@Test
public void titilevalidation() {
	driver=new ChromeDriver();
	driver.get("https://www.google.com/");
	String title=driver.getTitle();
	System.out.println(title);
	driver.close();
	
}
}
