package frameworkpractice.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import frameworkpractice.pageobjects.Checkoutpage;
import frameworkpractice.pageobjects.Landingpage;


public class StandAloneTest {

	public static void main(String[] args) 
	{
		
	
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.get("https://rahulshettyacademy.com/client");
		driver.findElement(By.id("userEmail")).sendKeys("gugavivek@icloud.com");
		driver.findElement(By.id("userPassword")).sendKeys("IamGod@123");
		//Creating object of Landingpage
		Landingpage page=new Landingpage(driver);
		page.goTo();
		page.LoginApplicationDetails("gugavivek@icloud.com", "IamGod@123");
		//driver.findElement(By.id("login")).click();
		driver.manage().window().maximize();
	
		
	List<WebElement>products=driver.findElements(By.cssSelector(".col-lg-4"));
	String productname="ZARA COAT 3";String searchkeyword="Ind";

	for(WebElement one:products)
{
	String productselected=	one.findElement(By.cssSelector("b")).getText();
	if(productselected.equals(productname))
	{
		one.findElement(By.xpath("//div[@class='card-body']/button[2]")).click();

	}
}
WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(4));

//WebElement prod=products.stream().filter(product->product.findElement(By.cssSelector("b")).getText().equals(productname)).findFirst().orElse(null);

//JavascriptExecutor js=  (JavascriptExecutor) driver;
//js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
//js.executeScript("window.scrollTo(0,0)");
driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']")).click();
List<WebElement>cartproducts=driver.findElements(By.cssSelector(".cartSection h3"));
Boolean producttext=cartproducts.stream().anyMatch(eachproduct->eachproduct.getText().equals(productname));
driver.findElement(By.cssSelector(".totalRow button")).click();

WebElement dropdown=wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".form-group input")));
dropdown.click();
dropdown.sendKeys(searchkeyword);
String countryname="India";
Checkoutpage checkobj=new Checkoutpage(driver);
checkobj.selectCountry(countryname,searchkeyword);
List<WebElement>searchlist=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".ta-results button")));
searchlist.stream().filter(country->country.getText().equals(countryname)).findFirst().ifPresent(WebElement::click);
driver.findElement(By.cssSelector(".actions a")).click();
String confirmMessage=driver.findElement(By.cssSelector(".hero-primary")).getText();
Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	}

}
