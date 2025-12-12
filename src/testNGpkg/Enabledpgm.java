package testNGpkg;

import org.testng.annotations.Test;

public class Enabledpgm 
{
	@Test(priority=2)
	public void abc()
	{
		System.out.println("abc method");
	}
	
	@Test(priority=3)
	public void xyz()
	{
		System.out.println("xyz method");
	}
	
	@Test(priority=1,enabled=false)
	public void lmn()
	{
		System.out.println("lmn method");
	}
	
	@Test(priority=4,invocationCount=3)
	public void joi()
	{
		System.out.println("joi method");
	}

}
