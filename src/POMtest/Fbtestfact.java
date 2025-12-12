package POMtest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import POMclass.Fbloginfact;


public class Fbtestfact 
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
		Fbloginfact obj=new Fbloginfact(driver);
		obj.setvalues("Shajipappan@aadu.com", "Commattam");
		obj.login();
	}

}
