package testngpkg;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DataDriven3 {
	
	WebDriver driver;

	@BeforeTest
	public void beforetest()
	{
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");	
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() throws Exception
	{
		
		FileInputStream f=new FileInputStream("C:\\Users\\anupr\\Desktop\\Selenium Works\\login details.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(f);
		XSSFSheet sh=wb.getSheet("login");
		int rowcount=sh.getLastRowNum();
		
		for(int i=1; i<=rowcount; i++)
		{
			String username=sh.getRow(i).getCell(0).getStringCellValue();
			String password=sh.getRow(i).getCell(1).getStringCellValue();
			
			System.out.println("username" + username);
			System.out.println("password" + password);
			
			driver.navigate().refresh();
			
			driver.findElement(By.xpath("//*[@id=\"username\"]")).sendKeys(username);
			driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(password);
			Thread.sleep(2000);
			driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
			
			String expctdurl="https://practicetestautomation.com/logged-in-successfully/";
			String actualurl=driver.getCurrentUrl();
			
//			if(expctdurl.equals(actualurl))
//			{
//				System.out.println("Login success");
//			}
//			else
//			{
//				System.out.println("Login fail");
//			}
			
			XSSFCell cell=sh.getRow(i).createCell(2);
			if(expctdurl.equals(actualurl))
			{
				System.out.println("Login success");
				cell.setCellValue("Pass");
			}
			else
			{
				System.out.println("Login fail");
				cell.setCellValue("Fail");
			}
			
			FileOutputStream outputStream=new FileOutputStream("C:\\\\Users\\\\anupr\\\\Desktop\\\\Selenium Works\\\\login details.xlsx");
			wb.write(outputStream);
		}
		
		
		
	}
	
	@AfterTest
	public void teardown()
	{
		driver.quit();
	}

}
