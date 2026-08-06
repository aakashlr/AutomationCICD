package tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pageObjectModel.CartPage;
import pageObjectModel.CheckoutPage;
import pageObjectModel.ConfirmationPage;
import pageObjectModel.OrderPage;
import pageObjectModel.ProductCatalog;
import testComponents.BaseTest;

public class SubmitOrderTest extends BaseTest {

	String productName = "ZARA COAT 3";

	@Test(groups = { "regression" , "smoke"}, dataProvider = "getData")
	public void submitOrder(HashMap<String, String> input) throws IOException{

		String countryName = "India";

		ProductCatalog productcatalog = loginPage.LoginApplication(input.get("email"), input.get("password"));
		List<WebElement> products = productcatalog.getProductList();
		System.out.println("Products Found: " + products.size());
		productcatalog.addProductToCart(input.get("productName"));
		CartPage cartpage = productcatalog.goToCartPage();
		Boolean match = cartpage.verifyProductAdded(input.get("productName"));
		Assert.assertTrue(match);
		CheckoutPage checkoutpage = cartpage.checkout();
		checkoutpage.selectCountry(countryName);
		ConfirmationPage confirmationPage = checkoutpage.submit();
		String confirmMessage = confirmationPage.getConfirmationmessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));

	}

	@Test(dependsOnMethods = { "submitOrder" })

	public void orderHistoryTest() {
		ProductCatalog productcatalog = loginPage.LoginApplication("lraakash@gmail.com", "Automationtesting10!");
		OrderPage orderPage = productcatalog.goToOrderPage();
		Assert.assertTrue(orderPage.verifyOrderDisplayed(productName));

	}
	
	
	
	@DataProvider
	public Object[][] getData() throws IOException {
		List<HashMap<String, String>> data = getJsonDataToMap(
				System.getProperty("user.dir") + "//src//test//java//data//purchaseOrderData.json");

		Object[][] testData = new Object[data.size()][1];

		for (int i = 0; i < data.size(); i++) {
			testData[i][0] = data.get(i);
		}

		return testData;

	}

}

//DataProvider with sendig data as usual string. we have to give the argument as string in class argument.

//@DataProvider
//public Object[][] getData()
//{
//	return new Object[][] {{"lraakash@gmail.com","Automationtesting10!","ZARA COAT 3"},{"aakashlr05@gmail.com","Iamking@10","ADIDAS ORIGINAL"}};
//	
//}

// using Has Map
//the class should be called as below.
//@Test(groups = {"regression"},dataProvider="getData")
//public void submitOrder(HashMap<String,String> input) throws IOException {
//
//String countryName = "India";
//
//ProductCatalog productcatalog = loginPage.LoginApplication(input.get("email"), input.get("password"));
//List<WebElement> products = productcatalog.getProductList();
//System.out.println("Products Found: " + products.size());
//productcatalog.addProductToCart(input.get("productName"));
//CartPage cartpage = productcatalog.goToCartPage();
//Boolean match = cartpage.verifyProductAdded(input.get("productName"));

//@DataProvider
//public Object[][] getData()
//{	
//	HashMap<String,String> map = new HashMap<String,String>();
//	map.put("email","lraakash@gmail.com");
//	map.put("password","Automationtesting10!");
//	map.put("productName", "ZARA COAT 3");
//	
//	HashMap<String,String> map1 = new HashMap<String,String>();
//	map1.put("email","aakashlr05@gmail.com");
//	map1.put("password","Iamking@10");
//	map1.put("productName", "ADIDAS ORIGINAL");
//	
//	return new Object[][] {{map},{map1}};
//	
//}

