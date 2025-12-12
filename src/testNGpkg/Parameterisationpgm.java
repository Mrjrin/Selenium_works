package testNGpkg;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterisationpgm 
{
	@Parameters("s")
	@Test
	public void testmthd1(String s)
	{
		System.out.println("Test 1 Mthd");
		System.out.println(s);
	}

}
