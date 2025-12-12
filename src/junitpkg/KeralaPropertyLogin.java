package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeralaPropertyLogin {
	
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		
		driver.manage().window().maximize();	
	}
	
	@Test
	public void login()
	{
		WebElement email=driver.findElement(By.id("ulogin"));
		email.sendKeys("abc@gmail.com");
		
		WebElement password=driver.findElement(By.id("upass"));
		password.sendKeys("1234");
		
		WebElement loginbtn=driver.findElement(By.id("sub_logbtn"));
		loginbtn.click();
	}

}
