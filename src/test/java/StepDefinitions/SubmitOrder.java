package StepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjectModel.CartPage;
import pageObjectModel.CheckoutPage;
import pageObjectModel.ConfirmationPage;
import pageObjectModel.LoginPage;
import pageObjectModel.ProductCatalog;
import testComponents.BaseTest;

public class SubmitOrder extends BaseTest{

	public LoginPage loginPage;
	public ProductCatalog productcatalog;
	public ConfirmationPage confirmationPage;
	
	@Given("I landed on Ecommerce Page")
	public void I_landed_on_ecommerce_page() throws IOException
	{
		loginPage = launchApplication();
		
	}
	
	@Given("^Logged in with username (.+) and password (.+)$")
	public void logged_in_username_and_password(String name , String password)
	{
		 productcatalog = loginPage.LoginApplication(name , password);
		
		
	}
	
	@When ("^I add the product (.+) to the card$")
	public void i_add_the_product_to_cart(String productName)
	{
		List<WebElement> products = productcatalog.getProductList();
		productcatalog.addProductToCart(productName);
		
	}
	
	@When("^Checkout (.+) and selecting the country (.+) submit order$")
	public void checkout_submit_order(String productName, String countryName)
	{
		CartPage cartpage = productcatalog.goToCartPage();
		Boolean match = cartpage.verifyProductAdded(productName);
		Assert.assertTrue(match);
		CheckoutPage checkoutpage = cartpage.checkout();
		checkoutpage.selectCountry(countryName);
		confirmationPage = checkoutpage.submit();
		
	}
	
	@Then("{string} message is displayed on the confirmation page")
	public void message_displayed_confirmationpage(String string)
	{
		String confirmMessage = confirmationPage.getConfirmationmessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase(string));
		driver.close();
		
	}
	
	
	@Then("{string} Error message is displayed on the login page")
	public void error_message_displayed_loginpage(String string)
	{
		Assert.assertEquals(string, loginPage.getErrormessage());
		driver.close();
	}
	
}
