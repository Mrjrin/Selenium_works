package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator2 
{
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	@Test
	public void login()
	{
		//driver.findElement(By.id("email")).sendKeys("abc@gmail.com");
		
		WebElement email=driver.findElement(By.id("email"));
		email.sendKeys("abc@gmail.com");
		
		WebElement password=driver.findElement(By.id("pass"));
		password.sendKeys("wertyui");
		
		WebElement loginbtn=driver.findElement(By.name("login"));
		loginbtn.click();
				
	}
	@After
	public void teardown()
	{
		driver.quit();
	}

}

