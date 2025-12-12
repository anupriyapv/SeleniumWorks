package testngpkg;

import org.testng.annotations.Test;

public class GroupingPgm {
	
	@Test(priority=3, groups="sanity")
	public void test1()
	{
		System.out.println("test 1");
	}
	
	@Test(priority=1, groups="sanity")
	public void test2()
	{
		System.out.println("test 2");
	}
	
	@Test(priority=2, groups="smoke")
	public void test3()
	{
		System.out.println("test 3");
	}

}
