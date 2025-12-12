package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Googlesearch 
{
	ChromeDriver driver;
	
	@Before
	public void first()
	{
		driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void search()
	{
		WebElement search=driver.findElement(By.xpath("//textarea[@id='APjFqb']"));
		search.sendKeys("Mobile",Keys.ENTER);
	}

}
