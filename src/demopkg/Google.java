package demopkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class Google {

	public static void main(String[] args) 
	{
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		
		String expectedtitle="Google";
		String actualtitle=driver.getTitle();
		
		if(expectedtitle.equals(actualtitle))
		{
			System.out.println("Matching..!");
		}
		else
		{
			System.out.println("Not matching..!");
		}

	}

}
