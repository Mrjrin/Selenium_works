package testNGpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class parameterizedpgm3 
{
	EdgeDriver driver;
	
	@BeforeTest
	public void setup() throws Exception
	{
		driver=new EdgeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
	}
	@Parameters({"Username","Password"})
	@Test
	public void login(String Username,String Password) throws Exception
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("scrollBy(0,200)");
		Thread.sleep(3000);
		
		WebElement user=driver.findElement(By.xpath("//input[@id='ulogin']"));
		user.sendKeys(Username);
		
		WebElement pass=driver.findElement(By.name("upass"));
		pass.sendKeys(Password);
		
		WebElement loginbtn=driver.findElement(By.id("sub_logbtn"));
		loginbtn.click();
		
		Thread.sleep(3000);
	}
	
	@AfterTest
	public void teardown()
	{
		driver.quit();
	}

}
