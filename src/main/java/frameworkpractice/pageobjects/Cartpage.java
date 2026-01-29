package frameworkpractice.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import frameworkpractice.abstractcomponents.abstractComponents;


public class Cartpage extends abstractComponents
{
	WebDriver driver;
	
	By cartlist=By.cssSelector(".cartSection h3");
	By checkoutbutton=By.cssSelector(".totalRow button");
	List <WebElement> cartProducts;
	public Cartpage(WebDriver driver) 
	{
		super(driver);
		this.driver=driver;
	}
	public List<WebElement>CartproductList()
	{
		cartProducts=driver.findElements(cartlist);
		return cartProducts;
	}
	public Boolean VerifyProductDisplay(String productName) 
	{
		boolean matchingproduct=cartProducts.stream().anyMatch(cartProduct-> cartProduct.getText().equalsIgnoreCase(productName));
		return matchingproduct;
	}
	public Checkoutpage clickingCheckoutButton()
	{
		WebElement checkoutbtn=driver.findElement(checkoutbutton);
		waitcomponent(checkoutbtn);
		
		checkoutbtn.click();
		Checkoutpage checkoutobj=new Checkoutpage(driver);
		return checkoutobj;
	}
	

}
