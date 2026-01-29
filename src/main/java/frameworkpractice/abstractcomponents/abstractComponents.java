package frameworkpractice.abstractcomponents;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import frameworkpractice.pageobjects.Cartpage;
import frameworkpractice.pageobjects.OrderPage;

public class abstractComponents
{
	 protected WebDriver driver;
	public abstractComponents(WebDriver driver)
	{
		this.driver=driver;
	}
	By cartbutton=By.cssSelector("[routerlink*='cart']");
	By orderbutton=By.cssSelector( "[routerlink*='myorders']");
	public WebElement waitcomponent(By findBy)
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));

	}
	
public List<WebElement> waitmultiplecomponent(By findBy)
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(findBy));

	}
public void waittodisappear(By findBy)
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(findBy));
	}


public void waitcomponent(WebElement prodcart)
{
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(6));
	wait.until(ExpectedConditions.elementToBeClickable(prodcart));
	
}
public Cartpage clickingCart()
{
	driver.findElement(cartbutton);
	WebElement	cartbtn=driver.findElement(cartbutton);

	JavascriptExecutor jse = (JavascriptExecutor) driver;
	jse.executeScript("arguments[0].scrollIntoView(true);",cartbtn);
	waitcomponent(cartbtn);
	((JavascriptExecutor)driver).executeScript("arguments[0].click();", cartbtn);
	//cartbtn.click();
	Cartpage cartpage=new Cartpage(driver) ;
	return cartpage;
}
public OrderPage ClickingOrder()
{
	driver.findElement(orderbutton).click();
	OrderPage orderpageobj=new OrderPage(driver);
	return orderpageobj ;
}
}
