package tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;


import pageObjectModel.CartPage;
import pageObjectModel.ProductCatalog;
import testComponents.BaseTest;
import testComponents.Retry;

public class ErrorValidationTest extends BaseTest{
	
	
	@Test(retryAnalyzer=Retry.class)
	public void LoginErrorvalidation() {
		
		loginPage.LoginApplication("lraakash@gmail.com", "Automati");
		System.out.println(loginPage.getErrormessage());
		Assert.assertEquals("Incorrect email or password.", loginPage.getErrormessage());
		
		
	}
	
	@Test
	public void ProductOrderError() throws IOException{
	
	String productName = "ZARA COAT 3";
	
	ProductCatalog productcatalog = loginPage.LoginApplication("aakashlr05@gmail.com", "Iamking@10");
	List<WebElement> products = productcatalog.getProductList();
	System.out.println("Products Found: " + products.size());
	productcatalog.addProductToCart(productName);
	CartPage cartpage = productcatalog.goToCartPage();
	Boolean match = cartpage.verifyProductAdded("ZARA COAT 33");
	Assert.assertFalse(match);
	

	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
