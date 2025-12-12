package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathContains {

	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		
		driver.manage().window().maximize();
	}
	
	@Test
	public void login()
	{
		WebElement email=driver.findElement(By.xpath("//input[contains(@id,'login')]"));
		email.sendKeys("abc@gmail.com");
		
		WebElement Signin=driver.findElement(By.xpath("//a[contains(text(),'Sign In')]"));
		
		String text=Signin.getText();
		System.out.println(text);
		
		String link=Signin.getDomAttribute("href");
		System.out.println(link);
		
		String atrvalue=Signin.getDomAttribute("title");
		System.out.println(atrvalue);
		
		
	}
	
}
