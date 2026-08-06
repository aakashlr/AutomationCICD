package tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import junit.framework.Assert;

//Adding this comment to check if the cicd is working as expected

public class ProductCheckout {

	public static void main(String[] args){
		
		
		//logging in the webpage
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/client/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.id("userEmail")).sendKeys("lraakash@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Automationtesting10!");
		
		driver.findElement(By.id("login")).click();
		
		String productName = "ZARA COAT 3";
		
		WebDriverWait wait = new  WebDriverWait(driver, Duration.ofSeconds(3)); //using explicit wait for the homepage to load.
		
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".col-lg-4")));
		//storing the list of webelements 
		List<WebElement> products = driver.findElements(By.cssSelector(".col-lg-4"));
		
		// Using Java Streams instead of for loop. got the list of products 
		
		WebElement prod = products.stream().filter(product-> 
		product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		
		//products add to cart below
		wait.until((ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container"))));
		
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector("#toast-container"))));
		//loading element on screen
		//wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		
		//clicking on cart page
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		
		//using explicit
		wait.until((ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".cartSection h3"))));
		
		//checking if the selected product is added to the cart
		
		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		
		Boolean Match = cartProducts.stream().anyMatch(cartProduct-> 
					cartProduct.getText().equalsIgnoreCase(productName)); //checking if the product is present with boolean so we can use assertion as well.
		
		Assert.assertTrue(Match);
		
		//checkout
		driver.findElement(By.cssSelector(".totalRow button")).click();
		
		
		Actions a = new Actions(driver);
		
		a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "India").build().perform();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		
		driver.findElement(By.xpath("//button[contains(@class,'ta-item')][2]")).click();
		driver.findElement(By.cssSelector(".action__submit")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".hero-primary")));
		
		//asserting for the placed order
		String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
		
		
		driver.close();		
			
		
		
			
			
		}
		
		

		

	}


