package demopkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class Google {

	public static void main(String[] args)
	{
	 ChromeDriver driver=new ChromeDriver(); //for firefox--FirefoxDirver,edge--EdgeDriver
	 driver.get("https://www.google.com/");//to lanuch web application
	 String excepted_title="Google"; //case_sensitive
	 String act_title=driver.getTitle();//to get the application title
	 if(excepted_title.equals(act_title))//comparing 2 string by using (equals) string method
	 {
		 System.out.println("Title Matched");
	 }
	 else
	 {
		 System.out.println("Title not matched");
	 }
	 

	}

}
