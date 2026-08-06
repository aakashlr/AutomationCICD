package AbstractClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageObjectModel.CartPage;
import pageObjectModel.OrderPage;

// Created this class for reusability. if we have any common methods which needs to be used frequently. we can add and reuse this class.
public class AbstractComponents {
	
	WebDriver driver;
	
	public AbstractComponents(WebDriver driver)
	{
		this.driver = driver;
		
	}
	
	@FindBy(css="[routerlink*='cart']")
	WebElement cartHeader;
	
	@FindBy(css="[routerlink*='myorders']")
	WebElement orderHeader;
	
	public void waitForElementToAppear(By findBy)
	{
		
		//By.cssSelector(".col-lg-4"))
		WebDriverWait wait = new  WebDriverWait(driver, Duration.ofSeconds(3)); //using explicit wait for the homepage to load.
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
		
		
	}
	
	public void waitForElementToDisappear(WebElement element)
	{
		////invisibility of the added mssg
		WebDriverWait wait = new  WebDriverWait(driver, Duration.ofSeconds(3));
		wait.until(ExpectedConditions.invisibilityOf(element));
	}
	
	public void waitforWebElementAppear(WebElement element) {
		WebDriverWait wait = new  WebDriverWait(driver, Duration.ofSeconds(3));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	public void waitforElementToBeClickable(WebElement element) {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    wait.until(ExpectedConditions.elementToBeClickable(element));

	}
	
	public CartPage goToCartPage() {

		//clicking on cart page
		
		cartHeader.click();
		CartPage cartPage = new CartPage(driver);
		return cartPage;
		
	}
	
	public OrderPage goToOrderPage() {

		//clicking on cart page
		
		orderHeader.click();
		OrderPage orderPage = new OrderPage(driver);
		return orderPage;
		
	}
}
