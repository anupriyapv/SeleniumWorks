package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;



public class DataDrivenTest {
	
	WebDriver driver;
	
	@BeforeTest
	public void beforetest()
	{
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");	
		driver.manage().window().maximize();
	}
	
	@Test
	public void test()
	{
		driver.findElement(By.xpath("//*[@id=\"username\"]")).sendKeys("student");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("Password123");
		driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
	
		String expctdurl="https://practicetestautomation.com/logged-in-successfully/";
		String actualurl=driver.getCurrentUrl();
		
//		if(expctdurl.equals(actualurl))
//		{
//			System.out.println("Login success");
//		}
//		else
//		{
//			System.out.println("Login failed");
//		}
		
		Assert.assertEquals(expctdurl, actualurl);
		System.out.println("Login Passed");
	}

}
