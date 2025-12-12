package POMtest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import POMclass.Fbloginpage;

public class Fblogintest 
{
	WebDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void login()
	{
		Fbloginpage obj=new Fbloginpage(driver);
		obj.setvalues("Shajipappan@aadu.com", "Commattam");
		obj.login();
	}
	
	@AfterTest
	public void teardown()
	{
		driver.quit();
	}

	

}
