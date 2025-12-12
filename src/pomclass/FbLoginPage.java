package pomclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FbLoginPage {
	
	WebDriver driver;
	
	//obj repository without page factory
	By fbemail=By.id("email");
	By fbpassword=By.id("pass");
	By fblogin=By.name("login");
	
	//constructor - used to get browser details from test class
	public FbLoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void setvalues(String email, String password)
	{
		driver.findElement(fbemail).sendKeys(email);
		driver.findElement(fbpassword).sendKeys(password);
	}
	
	public void login()
	{
		driver.findElement(fblogin).click();
	}

}
