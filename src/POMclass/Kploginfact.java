package POMclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Kploginfact 
{
	WebDriver driver;
	
//	@FindBy(xpath ="/html/body/header/div[1]/div/a[1]")WebElement kplogin;
	@FindBy(id="ulogin")WebElement kpuser;
	@FindBy(id="upass")WebElement kppass;
	@FindBy(id="sub_logbtn")WebElement kpsub;
	
	public Kploginfact(WebDriver driver) //constructor
	{
		this.driver=driver;
		PageFactory.initElements( driver,this);//to initialize webelement 
	}
public void login()
{
//	kplogin.click();
	kpsub.click();
}

public void setvalues(String username,String password)
{
	kpuser.sendKeys(username);
	kppass.sendKeys(password);
}

}
