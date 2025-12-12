package problems;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon 
{
ChromeDriver driver;

@Before
public void setup()
{
	driver=new ChromeDriver();
	driver.get("https://www.amazon.in/");
	driver.manage().window().maximize();
}

@Test
public void search()
{
 WebElement search=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
 search.sendKeys("mobiles");
 WebElement searchbtn=driver.findElement(By.xpath("//input[@id='nav-search-submit-button']"));
 searchbtn.click();
 WebElement addtocart=driver.findElement(By.xpath("//button[@id='a-autoid-3-announce']"));
 addtocart.click();
 
 WebElement menu=driver.findElement(By.xpath("//a[@data-csa-c-content-id='nav_cs_gb']"));
 menu.click();
 WebElement signin=driver.findElement(By.xpath("//a[@data-csa-c-slot-id='nav-link-accountList']"));
 signin.click();
 driver.navigate().back();
 
 WebElement carticon=driver.findElement(By.xpath("//a[@id='nav-cart']"));
 carticon.click();
 
 
}

@After
public void teardown()
{
	driver.close();
}
 
 
 
}

