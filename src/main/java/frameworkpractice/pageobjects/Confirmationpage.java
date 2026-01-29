package frameworkpractice.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

import frameworkpractice.abstractcomponents.abstractComponents;

public class Confirmationpage extends abstractComponents
{
	String confirmmessage;
	public Confirmationpage(WebDriver driver) 
	{
		super(driver);
		this.driver=driver;
	}
	By ConfirmMessage=By.cssSelector(".hero-primary");

public void  VerifyConfirmMessage()
{
	confirmmessage=driver.findElement(ConfirmMessage).getText();
	Assert.assertTrue(confirmmessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

}
	

}
