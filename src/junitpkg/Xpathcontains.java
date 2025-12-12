package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpathcontains 
{
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void form()
	{
		WebElement email=driver.findElement(By.xpath("//input[contains(@id,'login')]"));
		email.sendKeys("werty@gmail.com");
		
		WebElement signin=driver.findElement(By.xpath("//a[contains(text(),'Sign In')]"));
//		signin.click();
		
		String text=signin.getText();
		System.out.println(text);
		
		String link=signin.getDomAttribute("href");
		System.out.println(link);
		
		String titleatr=signin.getDomAttribute("title");
		System.out.println(titleatr);
		
	}
	@After
	public void close()
	{
		driver.quit();
	}

}
