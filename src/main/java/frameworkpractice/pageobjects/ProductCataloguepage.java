package frameworkpractice.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import frameworkpractice.abstractcomponents.abstractComponents;


public class ProductCataloguepage extends abstractComponents
{
	List<WebElement>productlist;
	WebElement prod;

	public ProductCataloguepage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
	}
	By productsBy = By.cssSelector(".mb-3");
	By headertagname=By.cssSelector("h5 b");
	By cartbutton=By.cssSelector(".card-body button:last-of-type");
	By toastcontainer=By.cssSelector("#toast-container");
	By removeanimating=By.cssSelector(".ng-animating");
	By addtoCart=By.cssSelector("[routerlink*='cart']");
	public List<WebElement>GetproductList()
	{
		productlist=waitmultiplecomponent( productsBy);
		return productlist;
	}
	
	public WebElement checktheproduct(String productname)
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		
		 prod =	productlist.stream().
				 filter(product->product.findElement(headertagname).getText().
						 equals(productname)).
				 findFirst().orElse(null);
		return prod;
	
	}
	public void selecttheproduct()
	{
		
		WebElement prodcart=prod.findElement(cartbutton);
		waitcomponent(prodcart);
		prodcart.click();
		waitcomponent(toastcontainer);
		waittodisappear(removeanimating);
		
	}

}
