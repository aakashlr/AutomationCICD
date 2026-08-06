package testComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import pageObjectModel.LoginPage;

public class BaseTest {
	
	public WebDriver driver;
	public LoginPage loginPage;
	
	public WebDriver intializeDriver() throws IOException {
	
		
		
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"//src//main//java//resources//GlobalData.properties");
		prop.load(fis);
		//String browserName = prop.getProperty("browser");
		
		//using java ternanry operator to choose the browser between the global property defined in maven and the terminal browser 
		String browserName = System.getProperty("browser") != null ? System.getProperty("browser") : prop.getProperty("browser");
		
		if(browserName.contains("chrome"))
		{
			ChromeOptions options = new ChromeOptions();

		    if (browserName.contains("headless")) {
		        options.addArguments("headless");
		    }

		    driver = new ChromeDriver(options);

		    if (browserName.contains("headless")) {
		        driver.manage().window().setSize(new Dimension(1440, 900));//full screen mode
		    } else {
		        driver.manage().window().maximize();}
		}
	
		else if(browserName.equalsIgnoreCase("firefox"))
		{
			 driver = new FirefoxDriver();
		}
		else if(browserName.equalsIgnoreCase("edge"))
		{
			 driver = new EdgeDriver();
		}
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		return driver;
	}
		
	
	
	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException {
	String JsonContent = FileUtils.readFileToString(new File(filePath),
												StandardCharsets.UTF_8);

	
	//json to map - using jackson databind
	
	ObjectMapper mapper = new ObjectMapper();

	List<HashMap<String, String>> data =
	        mapper.readValue(
	                JsonContent,
	                new TypeReference<List<HashMap<String, String>>>() {}
	        );
	return data;
	
	
	}
	
	
		//LoginApplication
	//mentioning this because while grouping it expects the group to be mentioned in before/after methods as well. so keeping alwaysRun=true
		@BeforeMethod(alwaysRun=true) 
		public LoginPage launchApplication() throws IOException {
			// logging in to the application
			driver = intializeDriver();
			loginPage = new LoginPage(driver);
			loginPage.goTo();
			return loginPage;	
			
		}
		
		@AfterMethod(alwaysRun=true)
		public void tearDown() {
			
			driver.close();
		}
		
		public String getScreenshot(String testCaseName,WebDriver driver) throws IOException
		{
			TakesScreenshot ts = (TakesScreenshot)driver;
			File source = ts.getScreenshotAs(OutputType.FILE);
			File file = new File(System.getProperty("user.dir")+"//reports//"+testCaseName+".png");
			FileUtils.copyFile(source, file);
			return System.getProperty("user.dir")+"//reports//"+testCaseName+".png";
			
			
		}
	
	
	
}
