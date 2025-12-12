package testNGpkg;

import org.testng.annotations.Test;

public class Dependsonmthd 
{
//	@Test(enabled=false)
//	public void reg()
//	{
//		System.out.println("reg mthd");
//	}
	
	
	@Test
	public void reg()
	{
		System.out.println("reg mthd");
	}
	
	@Test(dependsOnMethods="reg")
	public void log()
	{
		System.out.println("log mthd");
	}
	
	@Test(dependsOnMethods={"reg","log"})
	public void home()
	{
		System.out.println("Home mthd");
	}

}
