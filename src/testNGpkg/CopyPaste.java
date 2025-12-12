package testNGpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class CopyPaste 
{
ChromeDriver driver;
	
	@BeforeTest
	public void setup() throws Exception
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		Thread.sleep(3000);
	}
	
	@Test
	public void login() throws Exception
	{
		WebElement fullname=driver.findElement(By.xpath("//input[contains(@placeholder,'name')]"));
		fullname.sendKeys("abc");
		
		WebElement email=driver.findElement(By.xpath("//input[contains(@id,'login')]"));
		
		Actions act=new Actions(driver);
		act.keyDown(fullname,Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL); //perform ctrl+a action
		act.keyDown(fullname,Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);  //perform ctrl+c action
		
		act.keyDown(email,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL); //perform ctrl+v action
		act.perform();  //used to excute all the action
		
		Thread.sleep(3000);
		
	}
	
	@AfterTest
	public void teardown()
	{
		driver.quit();
	}
}
