package pomtest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pomclass.FbLoginPage;

public class FbLoginTest {
	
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
		FbLoginPage ob=new FbLoginPage(driver);	//call constructor of FbLoginPage page
		ob.setvalues("abc@gmail.com", "abc123");
		ob.login();
	}

}
