package frameworkpractice.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import frameworkpractice.abstractcomponents.abstractComponents;

public class OrderPage extends abstractComponents
{
WebDriver driver;
public OrderPage(WebDriver driver)
{
	super(driver);
	this.driver=driver;
}
List<WebElement>productNames;
By column_product= By.cssSelector("tr td:nth-child(3)");


public Boolean VerifyOrderDisplay(String productName) 
{
productNames=driver.findElements(column_product);
Boolean match=	productNames.stream().anyMatch(product->product.getText().equalsIgnoreCase(productName));
return match;
		
}
}
