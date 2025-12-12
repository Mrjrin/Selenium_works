package testNGpkg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datepicker2 
{
  WebDriver driver;
  
  @BeforeTest
  public void setup()
  {
	  driver=new ChromeDriver();
	  driver.get("https://www.redbus.in/");
	  driver.manage().window().maximize();
  }
  
  @Test
  public void redbus() throws Exception
  {
	  WebElement datetext=driver.findElement(By.xpath("//*[@id=\"root\"]/main/div/div/search/div/div/div/div[1]/div[3]"));
	  datetext.click();
	  
	  datepickermethod("April 2026","30");
	  
  }
  public void datepickermethod(String expmonth,String expdate) throws Exception
  {
	  while(true)
	  {
		  String month=driver.findElement(By.xpath("//*[@id=\"root\"]/main/div/div/search/div/div/div/div[1]/div[3]/div[3]/div[2]/div/div")).getText();
		  System.out.println("Month:"+month);
		  
		  if(month.equals(expmonth))
		  {
			  break;
		  }
		  else
		  {
			  driver.findElement(By.xpath("//*[@id=\"root\"]/main/div/div/search/div/div/div/div[1]/div[3]/div[3]/div[2]/div/div/i[2]")).click();
		  }
	  }
	  List<WebElement>date=driver.findElements(By.xpath("//*[@id=\"root\"]/main/div/div/search/div/div/div/div[1]/div[3]/div[3]/div[2]/div/ul/li/div/div"));
	  
	  for(WebElement d:date)
	  {
		  String exactdate=d.getText();
		  if(exactdate.equals(expdate))
		  {
			  d.click();
			  break;
		  }
	  }
	  Thread.sleep(2000);
  }
  
  @AfterTest
  public void teardown()
  {
	  driver.quit();
  }
  
}
