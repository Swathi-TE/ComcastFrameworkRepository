package com.comcast.crm.basetest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import com.comcast.crm.generic.databaseutility.DataBaseUtility;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.generic.webdriverutility.JavaUtility;
import com.comcast.generic.webdriverutility.UtilityClassObject;
import com.comcast.generic.webdriverutility.WebdriverUtility;

import io.github.bonigarcia.wdm.WebDriverManager;
 /** 
  * @author Swathi
  */
public class BaseClass {
	public WebDriver driver = null;
	public FileUtility flib = new FileUtility();
	public WebdriverUtility wlib = new WebdriverUtility();
	public DataBaseUtility dlib = new DataBaseUtility();
	public ExcelUtility elib = new ExcelUtility();
	public JavaUtility jlib = new JavaUtility();
	public static WebDriver sdriver = null;


	@BeforeSuite(groups = {"smokeTest", "regressionTest"})
	public void configBS() throws Throwable {
		System.out.println("connect to DB, Report config==");
		dlib.getDbConnection();
		
		
	}
   
	//@Parameters("BROWSER")
	@BeforeClass(alwaysRun = true)
	public void configBC(@Optional("chrome")String browser) throws Throwable {
		System.out.println("==Launch the Browser==");
		//String BROWSER=browser;

		String BROWSER = (String) flib.getDataFromProperties("browser");
		WebDriverManager.chromedriver().setup();

		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}
		sdriver=driver;
		UtilityClassObject.setDriver(driver);
	}

	@BeforeMethod(alwaysRun = true)
	public void configBM() throws Throwable {
		String URL = (String) flib.getDataFromProperties("url");
		String USERNAME = (String) flib.getDataFromProperties("username");
		String PASSWORD = (String) flib.getDataFromProperties("password");

		driver.manage().window().maximize();
		wlib.waitForPageToLoad(driver);
		driver.get(URL);

		LoginPage lp = new LoginPage(driver);
		lp.LoginToApp(USERNAME, PASSWORD);

		System.out.println("==Login==");
	}

	@AfterMethod(alwaysRun = true)
	public void configAM() 
	{
		System.out.println("==LogOut==");
		HomePage hp = new HomePage(driver);
		hp.signOut();
	}

	 
	@AfterClass(alwaysRun = true)
	public void configAC() {
		System.out.println("==Close the Browser==");
		driver.quit();
	}

	@AfterSuite(alwaysRun = true)
	public void configAS() throws Throwable {
		System.out.println("close the db connection");
		dlib.closeDbConnection();
		
	}
}
