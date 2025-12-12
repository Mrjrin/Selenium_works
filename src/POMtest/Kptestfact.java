package POMtest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import POMclass.Kploginfact;

public class Kptestfact
{
	WebDriver driver;

	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login()
	{
		Kploginfact obj=new Kploginfact(driver);
		obj.setvalues("Pavannayi","2255");
		obj.login();
		
	}
	
	@AfterTest
	public void teardown()
	{
		driver.quit();
	}
}
