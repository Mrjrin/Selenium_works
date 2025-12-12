package testNGpkg;

import org.testng.annotations.Test;

public class Groupingpgm 
{
	@Test(priority=3,groups="sanity")
	public void mthd1()
	{
		System.out.println("method 1");
	}
	@Test(priority=1,groups="sanity")
	public void mthd2()
	{
		System.out.println("method 2");
	}
	@Test(priority=2,groups="smoke")
	public void mthd3()
	{
		System.out.println("method 3");
	}

}
