package testNGpkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotationspgm 
{
	@BeforeTest
	public void beforetestmethod()
	{
		System.out.println("@Before Test Method");
	}
	
	@BeforeMethod
	public void beforemthd()
	{
		System.out.println("@Before method");
	}
	
	@Test
	public void mthd1() 
	{
		System.out.println("@Test method1");
	}
	
	@Test
	public void mthd2() 
	{
		System.out.println("@Test method2");
	}
	
	@Test
	public void mthd3() 
	{
		System.out.println("@Test method3");
	}
	
	@AfterMethod
	public void aftermethodmthd()
	{
		System.out.println("@After method");
	}
	
	@AfterTest
	public void aftertestmthd() 
	{
		System.out.println("@After Test Method");
	}
	

}
