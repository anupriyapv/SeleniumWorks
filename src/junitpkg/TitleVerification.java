package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class TitleVerification {

	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.google.com/");
	}
	
	@Test
	public void title()
	{
		String exp_title="Google";
		String act_tile=driver.getTitle();
		
		if(exp_title.equals(act_tile))
		{
			System.out.println("Matching..!");
		}
		else
		{
			System.out.println("Not Matching..!");
		}
	}
	
}
