package practice;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SampleReportTest 
{
	ExtentReports report;
	@BeforeSuite
	public void configBS()
	{
		//spark config
		ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport/report.png");
		spark.config().setDocumentTitle("CRM Test Suite Results");
		spark.config().setReportName("CRM Report");
		spark.config().setTheme(Theme.STANDARD);
		
		//add environment info
		 report=new ExtentReports();
		report.attachReporter(spark);
		
		report.setSystemInfo("OS", "Windows");
		report.setSystemInfo("BROWSER", "Chrome-138");
		
	}
	
	@AfterSuite
	public void configAS()
	{
		report.flush();
	}
@Test
public void createConatctTest()
{
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	driver.get("http://49.249.28.218:8888");
	
	//take screenshot
	TakesScreenshot ts=(TakesScreenshot)driver;
	 String src = ts.getScreenshotAs(OutputType.BASE64);
	
	ExtentTest test=report.createTest("createConatctTest");
	
	test.log(Status.INFO, "login to app");
	test.log(Status.INFO, "navigate to contact page");
	test.log(Status.INFO, "create contact");

	if("HDFFFC".equals("HHHHHHHDFC"))
	{
		test.log(Status.PASS, "contact is created");
	}
	else
	{
		test.addScreenCaptureFromBase64String(src, "ErrorFile");
	}
	System.out.println("login to app");
}

}
