package testNGpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterizedpgm2 
{
	ChromeDriver driver;
	
	@BeforeTest
	public void setup() throws Exception
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
	}
	
	@Parameters({"Username","Password"})
	@Test
	public void login(String Username,String Password) throws Exception
	{
		System.out.println(Username);
		System.out.println(Password);
		
		WebElement email=driver.findElement(By.xpath("//input[@id='email']"));
		email.sendKeys(Username);
		
		WebElement pass=driver.findElement(By.xpath("//input[@id='pass']"));
		pass.sendKeys(Password);
		
		WebElement loginbtn=driver.findElement(By.xpath("//button[@name='login']"));
		loginbtn.click();
		
		Thread.sleep(3000);
	}
	
	@AfterTest
	public void teardown()
	{
		driver.quit();
	}
	

}
