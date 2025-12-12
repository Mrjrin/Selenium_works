package testNGpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Autoitfile 
{
	WebDriver driver;
	
@BeforeTest
public void beforetest()
{
	driver=new ChromeDriver();
	driver.get("https://www.ilovepdf.com/jpg_to_pdf");
	driver.manage().window().maximize();
}

@SuppressWarnings("deprecation")
@Test
public void main() throws Exception
{
	WebElement upload=driver.findElement(By.xpath("//*[@id=\"pickfiles\"]"));
	upload.click();
	Thread.sleep(3000);
	
	Runtime.getRuntime().exec("C:\\Users\\Lenovo\\OneDrive\\Desktop\\Selenium works\\upload.exe");
	Thread.sleep(5000);
}
	
}
