package testngpkg;

import org.testng.annotations.Test;

public class DependsOnMethods {
	
//	@Test(enabled=false)
//	public void reg()
//	{
//		System.out.println("registration method");
//	}
	
	@Test
	public void reg()
	{
		System.out.println("registration method");
	}
	
	@Test(dependsOnMethods="reg")
	public void log()
	{
		System.out.println("login method");
	}
	
	@Test(dependsOnMethods={"reg", "log"})
	public void home()
	{
		System.out.println("homepage method");
	}
	
	

}
