package junitpkg;

import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Linkcount 
{
	ChromeDriver driver; 
	@Before
	public void start()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	@Test
	public void login()
	{
//		WebElement forgetpass=driver.findElement(By.xpath("//a[contains(text(),'Forgotten password?')]"));
//		String link=forgetpass.getDomAttribute("href");
//		System.out.println(link);
		
		List<WebElement> li=driver.findElements(By.tagName("a")); //tagname is the locator and findelements is the method name,findelements return in list of element because array is fixed size
		int linkcount=li.size();
//		System.out.println(linkcount);
		
		
		if(linkcount==30)
		{
			System.out.println("TRUE");
		}
		else
		{
			System.out.println("FALSE:--"+linkcount);
		}
		
		for(WebElement e:li)
		{
			String lin=e.getDomAttribute("href");
			String linktext=e.getText();
			System.out.println(lin+" - "+linktext);
		}
	}
	
	
	@After
	public void teardown()
	{
		driver.quit();
	}
	
	

}
