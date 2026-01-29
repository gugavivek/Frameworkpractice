package frameworkpractice.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import frameworkpractice.abstractcomponents.abstractComponents;

public class Checkoutpage extends abstractComponents
{
	WebDriver driver;
	WebElement dropdownelement;
	List<WebElement>totalListedCountries;
public Checkoutpage(WebDriver driver)
{
	super(driver);
	this.driver=driver;
}
By dropdown=By.cssSelector(".form-group input");
By searchlist=By.cssSelector(".ta-results button");
By checkoutbutton=By.cssSelector(".actions a");
public void selectCountry(String countryName,String searchkeyword )
{
	dropdownelement=waitcomponent(dropdown);
	dropdownelement.click();
	dropdownelement.sendKeys(searchkeyword);
	totalListedCountries=waitmultiplecomponent(searchlist);
	totalListedCountries.stream().filter(country->country.getText().equals(countryName)).findFirst().ifPresent(WebElement::click);
}
public Confirmationpage submitOrder()
{
	
	driver.findElement(checkoutbutton).click();
	Confirmationpage confirmpageobj=new Confirmationpage(driver);
	return confirmpageobj;
}
}
