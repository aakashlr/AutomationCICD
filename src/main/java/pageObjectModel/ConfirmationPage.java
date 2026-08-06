package pageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import AbstractClass.AbstractComponents;

public class ConfirmationPage extends AbstractComponents {
	
	WebDriver driver;
	public ConfirmationPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
		
	}

	//wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".hero-primary")));
	@FindBy(css=".hero-primary")
	WebElement confirmmessage;
	
	
	
//	//asserting for the placed order
		public String getConfirmationmessage() {
			waitforWebElementAppear(confirmmessage);
			return confirmmessage.getText();
		}
	
	
}
