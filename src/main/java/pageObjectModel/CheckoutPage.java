package pageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractClass.AbstractComponents;

public class CheckoutPage extends AbstractComponents{

	
WebDriver driver;
	
	public CheckoutPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
		
	}
	
	By waitcountryload = By.cssSelector(".ta-results"); //selectedcoutry locator
	
	
	@FindBy(css="[placeholder='Select Country']")
	WebElement country;
	
	@FindBy(xpath="//button[contains(@class,'ta-item')][2]")
	WebElement selectcountry;
	
	@FindBy(css=".action__submit")
	WebElement submit;
	
	
	public void selectCountry(String countryName)
	{
		Actions a = new Actions(driver);
		a.sendKeys(country, countryName).build().perform();
		waitForElementToAppear(waitcountryload);
		selectcountry.click();
	}

	public ConfirmationPage submit(){
//		driver.findElement(By.cssSelector(".action__submit")).click();
		submit.click();
		return new ConfirmationPage(driver);
	}

//	
	
}
