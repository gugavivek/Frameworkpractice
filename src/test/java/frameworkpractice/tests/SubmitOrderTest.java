package frameworkpractice.tests;

import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import frameworkpractice.Testcomponents.Baseclass;
import frameworkpractice.pageobjects.Cartpage;
import frameworkpractice.pageobjects.Checkoutpage;
import frameworkpractice.pageobjects.Confirmationpage;
import frameworkpractice.pageobjects.Landingpage;
import frameworkpractice.pageobjects.OrderPage;
import frameworkpractice.pageobjects.ProductCataloguepage;
@Test(groups="Purchase")
public class SubmitOrderTest extends Baseclass
{
	//String productName = "ZARA COAT 3";
//	String dpemail;String dppassword;String dpproductname;

@Test(dataProvider="getData", groups="Purchase")	
public void SubmitOrder(HashMap<String,String>input)
{
	//dpemail=email;dppassword=password;dpproductname=productName;
//String countryName="India";String searchkeyword="ind";
ProductCataloguepage prodcatalogue=landingpage.LoginApplicationDetails(input.get("email"),input.get("password"));
List<WebElement> products=
prodcatalogue.GetproductList();
prodcatalogue.checktheproduct(input.get("productName"));
prodcatalogue.selecttheproduct();

Cartpage cartpage=prodcatalogue.clickingCart();
List <WebElement> cartProducts=cartpage.CartproductList();
cartpage.VerifyProductDisplay(input.get("productName"));
System.out.println("About to click Checkout...");

Checkoutpage checkoutobj=cartpage.clickingCheckoutButton();
System.out.println("Checkout clicked, now on PaymentPage.");

checkoutobj.selectCountry(input.get("countryName"),input.get("searchkeyword"));
Confirmationpage confirmpageobj=checkoutobj.submitOrder();
confirmpageobj.VerifyConfirmMessage();

}

//@Test(dependsOnMethods="SubmitOrder",dataProvider="getProductName")

@Test(dataProvider="getData", groups="Purchase")
public void verifyorders(HashMap<String,String>input)
{
		ProductCataloguepage prodcatalogue=landingpage.LoginApplicationDetails(input.get("email"), input.get("password"));

		
		OrderPage orderpageobj=prodcatalogue.ClickingOrder();
		Assert.assertTrue(orderpageobj.VerifyOrderDisplay(input.get("productName")));
		
}

@DataProvider
public Object[][] getData() throws IOException
{
	
List<HashMap<String,String>>data=ConvertJsonDatatoMap("//src//test//java//frameworkpractice//data//Purchaseorder.json");
			return  new Object[][] {{data.get(0)}};
}


/*HashMap<String,String>map=new HashMap<String,String>();
map.put("email", "gugavivek@icloud.com");
map.put("password", "IamGod@123");
map.put("productName", "ZARA COAT 3");
map.put("countryName", "India");
map.put("searchkeyword","Ind");*/
/*@DataProvider
public Object[][] getProductName(HashMap<String,String>input)
{
	HashMap<String,String>map=new HashMap<String,String>();
	map.put("productName", "ZARA COAT 3");

	return new Object[][] {{map }};
}*/
}
