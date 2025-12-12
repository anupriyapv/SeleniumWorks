package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookTitle {

	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/login.php/");
		
		driver.manage().window().maximize();	
	}
	
	@Test
	public void title()
	{
		String exp_title="Log in to Facebook";
		String act_title=driver.getTitle();
		
		System.out.println(act_title);
		
		if(exp_title.equals(act_title))
		{
			System.out.println("Matching..!");
		}
		else
		{
			System.out.println("Not Matching..!");
		}
	}
	
	@After
	public void teardown()
	{
		driver.quit();		//close the current browser window webdriver controlling
		//driver.close();	//close all browser window opened by webdriver session
	}
	
}
