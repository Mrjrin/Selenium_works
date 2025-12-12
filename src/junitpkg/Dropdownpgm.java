package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdownpgm 
{
	ChromeDriver driver;
	
	
	@Before
	public void setup() throws Exception
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		Thread.sleep(3000);
	}
	
	@Test
	public void dropdown()
	{
//		WebElement day=driver.findElement(By.xpath("//select[@class='day']"));
//		Select se=new Select(day);
//		se.selectByValue("30");
		
//		WebElement month=driver.findElement(By.xpath("//select[@class='middle month']"));
//		Select se1=new Select(month);
//		se1.selectByVisibleText("APR");
		
//		WebElement year=driver.findElement(By.xpath("//select[@class='year']"));
//		Select se2=new Select(year);
//		se2.selectByIndex(10);
		
		WebElement day=driver.findElement(By.xpath("//select[@class='day']"));
		Select se=new Select(day);
		se.selectByVisibleText("03");
		
		WebElement month=driver.findElement(By.xpath("//select[@class='middle month']"));
		Select se1=new Select(month);
		se1.selectByIndex(4);
		
		WebElement year=driver.findElement(By.xpath("//select[@class='year']"));
		Select se2=new Select(year);
		se2.selectByValue("2004");
		
		
		
		
		
	}

}
