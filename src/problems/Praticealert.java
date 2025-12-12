package problems;

import org.junit.Before;
import org.openqa.selenium.chrome.ChromeDriver;

public class Praticealert 
{
	ChromeDriver driver;
	
	@Before
	public void start()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		driver.manage().window().maximize();
	}
	
	
}
