package tests;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Worldbank {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://uat.edgebuildings.com/user/login");
//		
//	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
//	wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("#txtEmail")));
		
		driver.findElement(By.cssSelector("mdb-modal-container input#txtEmail")).sendKeys("Testclientwbg@infosys.com");
		driver.findElement(By.cssSelector("mdb-modal-container input#txtPassword")).sendKeys("Welcome2EDGE");
		driver.findElement(By.cssSelector("mdb-modal-container button#btnSignIn")).click();
	
	}

}
