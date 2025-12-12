package testNGpkg;

import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datepickerpgm {
	WebDriver driver;
	Scanner sc=new Scanner(System.in);

	@BeforeTest
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Datepicker.html");
		driver.manage().window().maximize();
	}

	@Test
	public void datapicker()
	{
		System.out.println("Expected month and year");
		String expmonth=sc.nextLine();
		
		 System.out.println("Expected date");
		 String expdate=sc.nextLine();
		 
		WebElement textclick=driver.findElement(By.xpath("//*[@id=\"datepicker1\"]"));
		textclick.click();
		
		datepickermethod(expmonth,expdate);
	}
	
	public void datepickermethod(String expmonth, String expdate) 
	{
		while (true) 
		{
			String month = driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div")).getText();
			System.out.println("Month:" + month);

			if (month.equals(expmonth)) 
			{
				break;
			} 
			else 
			{
				driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]")).click();
			}
		}
		List<WebElement> date = driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
		for (WebElement d : date)
		{
			String datetext = d.getText();
			if (datetext.equals(expdate)) 
			{
				d.click();
				break;
			}
		}

	}
}
