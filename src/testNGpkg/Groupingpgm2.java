package testNGpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Groupingpgm2 
{
	ChromeDriver driver;
	@BeforeTest(alwaysRun=true)
	public void setup()
	{
		System.out.println("@Before Test mthd");
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test(priority=1,groups="verify")
	public void urlvalidation()
	{
		System.out.println("url validation");
		String url=driver.getCurrentUrl();
		System.out.println(url);
	}
	
	@Test(priority=2,groups="validation")
	public void titleval()
	{
		System.out.println("Title Validation");
		String title=driver.getTitle();
		System.out.println(title);
	}
	
	@Test(priority=3,groups= {"logingrp","verify"})
	public void login()
	{
		System.out.println("Login ");
		WebElement user=driver.findElement(By.xpath("//input[@id='email']"));
		user.sendKeys("qwdfghjk@gmail.com");
		WebElement pass=driver.findElement(By.xpath("//input[@id='pass']"));
		pass.sendKeys("45678dfghj");
		WebElement subbtn=driver.findElement(By.xpath("//button[@type='submit']"));
		subbtn.click();
	
	}
	
	@AfterTest(alwaysRun=true)
	public void teardown()
	{
		driver.quit();
	}

}
