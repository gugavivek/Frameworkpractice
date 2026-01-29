package frameworkpractice.pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import frameworkpractice.abstractcomponents.abstractComponents;

public class Landingpage extends abstractComponents
{
	 public Landingpage(WebDriver driver)
	 {
		 super(driver);
		 
	 }
	 By usermail=By.id("userEmail");
	 By password=By.id("userPassword");
	 By login=By.id("login");
	 By errorMessage=By.cssSelector("[class*='flyInOut']");
	 public void goTo()
	 {
			driver.get("https://rahulshettyacademy.com/client");

	 }
	
	 public  ProductCataloguepage LoginApplicationDetails(String email,String pass)
	 {
		 WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));

		 driver.findElement(usermail).sendKeys(email);
		 driver.findElement(password).sendKeys(pass);
		/* wait.until(ExpectedConditions.invisibilityOfElementLocated(
			        By.cssSelector(".loading-spinner")));
		 wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));

		 wait.until(ExpectedConditions.elementToBeClickable(login));
		 JavascriptExecutor js	=  (JavascriptExecutor) driver;
		WebElement loginbtn= driver.findElement(login);
		 js.executeScript("arguments[0].scrollIntoView(true);",loginbtn);

		 //driver.findElement(login).scrollIntoView(true);*/
			WebElement loginbtn= driver.findElement(login);

		loginbtn.click();
		 ProductCataloguepage prodcatalogue=new ProductCataloguepage (driver);
		 return prodcatalogue;
	 }
	 public String getErrorMessage()
		{
		String errMsg= waitcomponent(errorMessage).getText();
		return errMsg;
		}
		
	 
	
	
}
