package com.comcast.crm.productTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.objectrepositoryutility.CreatingNewProductPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.ProductInformationPage;
import com.comcast.crm.objectrepositoryutility.ProductsPage;
import com.comcast.generic.webdriverutility.JavaUtility;
import com.comcast.generic.webdriverutility.UtilityClassObject;
import com.comcast.generic.webdriverutility.WebdriverUtility;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CreatingNewProductTest extends BaseClass
 
{
	@Test
public void createProduct() throws Throwable 
{
	
	/*WebdriverUtility wb=new WebdriverUtility();
	JavaUtility jlib=new JavaUtility();
	FileUtility fl=new FileUtility();
	
	
	String BROWSER = (String) fl.getDataFromProperties("browser");
	String URL = (String) fl.getDataFromPropserties("url");
	String USERNAME = (String) fl.getDataFromProperties("username");
	String PASSWORD = (String) fl.getDataFromProperties("password");
	
	WebDriverManager.chromedriver().setup();
	WebDriver driver=null; 
	
	if(BROWSER.equals("chrome"))
	{
		driver=new ChromeDriver();
	}
	else if(BROWSER.equals("firefox"))
	{
		driver=new FirefoxDriver();
	}
	else if(BROWSER.equals("edge"))
	{
		driver=new EdgeDriver();
	}
	else
	{
		driver=new ChromeDriver();
	}
	driver.manage().window().maximize();
	wb.waitForPageToLoad(driver);
	driver.get(URL);

	//login
    LoginPage lp=new LoginPage(driver);	
	lp.LoginToApp(USERNAME, PASSWORD);*/
	
		//read data from excel
		UtilityClassObject.getTest().log(Status.INFO, "read the data from excel");
		String productName =elib.getDataFromExcel("product", 1, 0) + jlib.getRandonNumber();
		System.out.println(productName);

	//navigate to products
		//UtilityClassObject.getTest().log(Status.INFO, "naviagte to products");

	HomePage hp=new HomePage(driver);
	hp.getProductsLink().click();
	
	
	 //click on add product
	UtilityClassObject.getTest().log(Status.INFO, "navigate to create products page");

	ProductsPage pc=new ProductsPage(driver);
	pc.getProductBtn().click();  
	

	//add details
	UtilityClassObject.getTest().log(Status.INFO, "create a new product");

	CreatingNewProductPage cnp=new CreatingNewProductPage(driver);
	cnp.getPnameEdt().sendKeys(productName);
	
	cnp.getSaveBtn().click();
	UtilityClassObject.getTest().log(Status.INFO, "created a new product" +productName);

	//verify header msg
				ProductInformationPage pip=new ProductInformationPage(driver);
			String actualtext = pip.getpHeader().getText();
			boolean status = actualtext.contains(productName);
			 Assert.assertEquals(status, true);
	
/*			if(actualtext.contains(productName))
		    {
		    	System.out.println(productName+ "======= header verification succesfull=========");
		    }
		    
		    else
		    {
		    	System.out.println(productName+ "=======verification not succesfull=========");
		    }   
				*/
}
}
