package testngpkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotationspgm {
	
	@BeforeTest
	public void beforetest()
	{
		System.out.println("before test method");
	}
	
	@BeforeMethod
	public void beforemthd()
	{
		System.out.println("before method");
	}
	
	@Test
	public void method()
	{
		System.out.println("test method");
	}
	
	@Test
	public void method2()
	{
		System.out.println("test method 2");
	}
	
	@AfterMethod
	public void aftermthd()
	{
		System.out.println("after method");
	}
	
	@AfterTest
	public void aftertest()
	{
		System.out.println("after test method");
	}

}
