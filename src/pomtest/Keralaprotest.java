package pomtest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pomclass.Keralaprologin;


public class Keralaprotest {
	
	WebDriver driver;

	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");	
		driver.manage().window().maximize();
	}
	
	@Test
	public void testlogin()
	{
		Keralaprologin ob=new Keralaprologin(driver);	
		ob.setvalues("abc", "abc123");
		ob.login();
	}


}
