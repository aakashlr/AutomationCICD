package pageObjectModel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import AbstractClass.AbstractComponents;

public class ProductCatalog extends AbstractComponents{
	
	WebDriver driver;
	
	public ProductCatalog(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
		
	}
	
	//storing the list of webelements 
	//List<WebElement> products = driver.findElements(By.cssSelector(".col-lg-4"));
	
	@FindBy(css=".col-lg-4")
	List<WebElement> productslist;
	
	////By.cssSelector(".col-lg-4"))
	
	//wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector("#toast-container"))));
	
	@FindBy(css="#toast-container")
	WebElement elementtoast;

	
	
	By productBy = By.cssSelector(".col-lg-4");
	By addToCart = By.cssSelector(".card-body button:last-of-type");
	By toastcontainer = By.cssSelector("#toast-container");
	
	//creating a list of products 
	public List<WebElement> getProductList()
	{
		waitForElementToAppear(productBy);
		return productslist;
		
		
	}
	
	
	//filtering the desired product in the entire set of data
	public WebElement getProductbyNames(String productName)
	{
		//WebElement prod = products.stream().filter(product-> 
		//product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		
		WebElement prod = getProductList().stream().filter(product-> 
		product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		
		return prod;
		
		
	}
		
	
	public CartPage addProductToCart(String productName)
	{
	
		//prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		
		WebElement prod = getProductbyNames(productName);
		
		//adding this to code to verify incase the product is not found
		 if (prod == null) {
		        throw new RuntimeException("Product not found: " + productName);
		    }

		prod.findElement(addToCart).click();
		waitForElementToAppear(toastcontainer);
		waitForElementToDisappear(elementtoast);
		
		return new CartPage(driver);
		
	}
	
	
	

}
