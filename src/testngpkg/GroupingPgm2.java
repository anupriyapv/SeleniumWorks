package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class GroupingPgm2 {
	
	ChromeDriver driver;
	
	@BeforeTest(alwaysRun = true)
	public void setup() 
	{
		System.out.println("@beforetest mthd");
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test(priority=1,groups="verify")
	public void urlverification() 
	{
		System.out.println("@url validtn mthd");
		String url=driver.getCurrentUrl();
		System.out.println(url);
	}
	
	@Test(priority=2,groups="validation")
	public void titleverification() 
	{
		System.out.println("@title validtn mthd");
		String title=driver.getTitle();
		System.out.println(title);
	}
	
	@Test(priority=3,groups={"logingrp","verify"})
	public void login() 
	{
		System.out.println("@login mthd");
		WebElement username=driver.findElement(By.id("email"));
		username.sendKeys("abc");
		
		WebElement pass=driver.findElement(By.id("pass"));
		pass.sendKeys("abc123");
		
		WebElement login=driver.findElement(By.name("login"));
		login.click();
		
	}
	
	@AfterTest(alwaysRun = true)
	public void teardown()
	{
		driver.quit();
	}

}
