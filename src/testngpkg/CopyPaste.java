package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class CopyPaste {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setup() 
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login() 
	{
		WebElement fullname=driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[2]/input[1]"));
		fullname.sendKeys("Abcd");
		
		//copy value from fullname field
		Actions act=new Actions(driver);
		act.keyDown(fullname,Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL);  //Presses the CTRL key ctrl+a
		act.keyDown(fullname,Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);  //ctrl+c
		
		//Paste the value into the email field
		WebElement mail=driver.findElement(By.xpath("//input[contains(@id,'login')]"));
		act.keyDown(mail,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);  //CTRL+V
		act.perform(); //used to executes all the actions
	
	}
			
		@AfterTest
		public void teardown() 
		{
			driver.quit();			
			
		}


}
