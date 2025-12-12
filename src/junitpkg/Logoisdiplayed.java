package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Logoisdiplayed 
{
	ChromeDriver driver;
	
	@Before
	public void open() throws Exception
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		Thread.sleep(2000);
				
	}
	//if more than @test is used it execute in the bases of alphabet
	
	
	@Test
	public void display()
	{
		WebElement img=driver.findElement(By.xpath("//img[@title='Rediffmail']"));
		boolean a=img.isDisplayed();
		System.out.println(a);
	}
	
	@Test
	public void radio()
	{
		WebElement radiobtn=driver.findElement(By.xpath("//input[@value='f']"));
		radiobtn.click();
		boolean b=radiobtn.isSelected();
		System.out.println(b);
				
	}
	
	
	@Test
	public void checkbox()
	{
		WebElement checkboxbtn=driver.findElement(By.xpath("//input[@type='checkbox']"));
		checkboxbtn.click();
		checkboxbtn.isSelected();
		System.out.println(checkboxbtn.isSelected());
	}

}
