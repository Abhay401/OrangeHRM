package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Homepage extends Basepage
{
	WebDriver driver;
	
	public Homepage(WebDriver driver)
	{
		super(driver);
	}
	
	
@FindBy(xpath="//input[@name=\"username\"]")
WebElement username;

@FindBy(xpath="//input[@type=\"password\"]")
WebElement password;

@FindBy(xpath="//button[@type=\"submit\"]")
WebElement login;

@FindBy(xpath="//h6[normalize-space()='Dashboard']")
WebElement msgConfirmation;

public void username()
{
	username.sendKeys("Admin");
}

public void password()
{
	password.sendKeys("admin123");
}

public void login()
{
	login.click();
}

public String getconfirmationmsg()
{
	try {
		return(msgConfirmation.getText());
	}
	catch (Exception e)
	{
		return (e.getMessage());
	}
}
}
