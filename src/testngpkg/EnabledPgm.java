package testngpkg;

import org.testng.annotations.Test;

public class EnabledPgm {
	
	@Test(priority=3)
	public void abc()
	{
		System.out.println("abc method");
	}
	
	@Test(priority=1, enabled=false)
	public void xyz()
	{
		System.out.println("xyz method");
	}
	
	@Test(priority=2)
	public void lmn()
	{
		System.out.println("lmn method");
	}
	
	@Test(priority=2, invocationCount=3)
	public void qrs()
	{
		System.out.println("qrs method");
	}

}
