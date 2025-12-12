package testNGpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datadriventest 
{
	WebDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login()
	{
		
		
		WebElement user=driver.findElement(By.xpath("//*[@id=\"username\"]"));
		user.sendKeys("student");
		WebElement pass=driver.findElement(By.xpath("//*[@id=\"password\"]"));
		pass.sendKeys("Password123");
		WebElement submit=driver.findElement(By.xpath("//*[@id=\"submit\"]"));
		submit.click();       
		
		String expurl="https://practicetestautomation.com/logged-in-successfully/";
		String acturl=driver.getCurrentUrl();
		
//		if(expurl.equals(acturl))
//		{
//			System.out.println("Login successfully");
//		}
//		else
//		{
//			System.out.println("Login Failed");
//		}
		
		Assert.assertEquals(expurl,acturl);
		System.out.println("Login passed");
	}

}
