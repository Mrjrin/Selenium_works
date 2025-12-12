package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertpgm 
{
	ChromeDriver driver;
	
	@Before
	public void first()
	{
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/Lenovo/OneDrive/Desktop/Alert.html");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void login() throws Exception
		{
			WebElement displaybtn=driver.findElement(By.xpath("//input[@onclick='display_alert()']"));
			displaybtn.click();
			
			Thread.sleep(5000);//pause for a 3 sec
			
			
			Alert a=driver.switchTo().alert();//switch to alert box
			a.accept();
			 
			
			WebElement fname=driver.findElement(By.xpath("//input[@name='firstname']"));
			fname.sendKeys("wertyu");
			WebElement lname=driver.findElement(By.xpath("//input[@name='lastname']"));
			lname.sendKeys("dfghjk");
			WebElement submitbtn=driver.findElement(By.xpath("//input[@value='submit']"));
			submitbtn.click();
		}
	

}
