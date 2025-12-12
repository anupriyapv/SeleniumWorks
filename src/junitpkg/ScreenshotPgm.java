package junitpkg;

import java.io.File;
import java.io.IOException;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotPgm {
	
	ChromeDriver driver;

	@Before
	public void setup() 
	{
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");

		driver.manage().window().maximize();
	}
	
	@Test
	public void ssmthd() throws IOException
	{
		File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s, new File("C:\\Users\\anupr\\Desktop\\Selenium Works\\Screenshots\\fb.png"));
		
		WebElement login=driver.findElement(By.xpath("//button[@name='login']"));
		File s1=login.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s1, new File("C:\\Users\\anupr\\Desktop\\Selenium Works\\Screenshots\\login.png"));
	}

	@After
	public void teardown()
	{
		driver.quit();
	}
}
