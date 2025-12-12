package testNGpkg;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Windowhandlerpgm 
{
	WebDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	
	public void windowhandler() throws Exception
	{
		String parentwindow=driver.getWindowHandle();
		System.out.println("Title"+driver.getTitle());
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.facebook.com/");
		driver.getTitle();
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.ebay.com/");
		driver.getTitle();
		
		ArrayList<String>Windowdetails=new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(Windowdetails.get(1));
		
		driver.switchTo().window(parentwindow);
		
		Thread.sleep(3000);
	
	}
	
	@AfterTest
	public void teardown()
	{
		driver.quit();
	}

}
