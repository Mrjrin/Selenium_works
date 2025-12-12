package testNGpkg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Clickactionpgm 
{
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void click() throws Exception
	{
		Actions act=new Actions(driver);//class-action
		
		WebElement rightclick=driver.findElement(By.xpath("//span[contains(text(),'right click me')]"));
		act.contextClick(rightclick);
		act.perform();
		Thread.sleep(2000);
		
		WebElement edit=driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[1]"));
		edit.click();
		Thread.sleep(3000);
		
		Alert a=driver.switchTo().alert();
		a.accept();
		Thread.sleep(3000);
		
		WebElement doubleclick=driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
		act.doubleClick(doubleclick);
		act.perform();
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		
	}
	
	@AfterTest
	public void teardown()
	{
		driver.quit();
	}

}
