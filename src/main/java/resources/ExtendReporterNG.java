package resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtendReporterNG {
	
	
	public static ExtentReports getReportObject()
	{
		String path = System.getProperty("user.dir") + "//reports//index.html";
		
		ExtentSparkReporter repoter = new ExtentSparkReporter(path);
		repoter.config().setReportName("Web Automation Results");
		repoter.config().setDocumentTitle("Test Results");
		
		ExtentReports extent =  new ExtentReports();
		extent.attachReporter(repoter);
		extent.setSystemInfo("Reporter", "Aakash");
		return extent;
		
	}
	

}
