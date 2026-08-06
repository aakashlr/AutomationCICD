package pageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import AbstractClass.AbstractComponents;

public class LoginPage extends AbstractComponents {

	WebDriver driver;
	
	public LoginPage(WebDriver driver) 
	{
		super(driver);
		this.driver =driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	
	
	//driver.findElement(By.id("userEmail")).sendKeys("lraakash@gmail.com");
	//driver.findElement(By.id("userPassword")).sendKeys("Automationtesting10!");
	
	@FindBy(id="userEmail")
	WebElement inptEmail;
	
	@FindBy(id="userPassword")
	WebElement inptPassword;
	
	//driver.findElement(By.id("login")).click();
	@FindBy(id="login")
	WebElement lgnbtn;
	
	
	//.ng-tns-c4-5.ng-star-inserted.ng-trigger.ng-trigger-flyInOut.ngx-toastr.toast-error
	@FindBy(css="#toast-container")
	WebElement errorMessage;
	
	public ProductCatalog LoginApplication(String email, String password) {
		
		inptEmail.sendKeys(email);
		inptPassword.sendKeys(password);
		waitforElementToBeClickable(lgnbtn);
		lgnbtn.click();
		return new ProductCatalog(driver);
	}
	
	public String getErrormessage() {
		
		waitforWebElementAppear(errorMessage);
		return errorMessage.getText();
	}
	
	public void goTo()
	{
		driver.get("https://rahulshettyacademy.com/client/");
		
	}
	
	
	
	
}
