package pomtest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pomclass.FbLoginFact;

public class FbLoginTestFact {
	
	WebDriver driver;

	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com");	
		driver.manage().window().maximize();
	}
	
	@Test
	public void testlogin()
	{
		FbLoginFact ob=new FbLoginFact(driver);	//call constructor of FbLoginFact page
		ob.setvalues("abc@gmail.com", "abc123");
		ob.login();
	}

}
