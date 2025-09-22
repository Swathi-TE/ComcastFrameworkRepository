package com.comcast.crm.recycleTest;

import org.openqa.selenium.By;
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
import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationsPage;
import com.comcast.crm.objectrepositoryutility.RecycleBinPage;
import com.comcast.generic.webdriverutility.JavaUtility;
import com.comcast.generic.webdriverutility.UtilityClassObject;
import com.comcast.generic.webdriverutility.WebdriverUtility;

import io.github.bonigarcia.wdm.WebDriverManager;

public class RecycleBinTest extends BaseClass
{
	@Test
	public void recycle() throws Throwable 
	{
		/*WebdriverUtility wb=new WebdriverUtility();
		JavaUtility jlib=new JavaUtility();
		FileUtility fl=new FileUtility();
		
		
		String BROWSER = (String) fl.getDataFromProperties("browser");
		String URL = (String) fl.getDataFromProperties("url");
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

		String organization =elib.getDataFromExcel("sheet1", 1, 0) + jlib.getRandonNumber();
		System.out.println(organization);
		
		
		//navigate to organization
		UtilityClassObject.getTest().log(Status.INFO, "navigate to org page");

		HomePage hp=new HomePage(driver);
		hp.getOrgLink().click();
		
		
		//click on organization btn
		UtilityClassObject.getTest().log(Status.INFO, "navigate to create org page");

		OrganizationsPage op=new OrganizationsPage(driver);
		op.getCreateNewOrgBtn().click();
		
		
		//enter all the details and click on save
		UtilityClassObject.getTest().log(Status.INFO, "create a new org");

		CreatingNewOrganizationPage ct=new CreatingNewOrganizationPage(driver);
		ct.createOrg(organization);
		UtilityClassObject.getTest().log(Status.INFO, organization +"------>created a new org ");

		
		//verify header msg
				OrganizationInfoPage opi=new OrganizationInfoPage(driver);
				String actualtext = opi.getGetHeaderMsg().getText();
				boolean status = actualtext.contains(organization);
				 Assert.assertEquals(status, true);
				 
		
	    //go back to organization page
		hp.getOrgLink().click();

		//search for organization
 		UtilityClassObject.getTest().log(Status.INFO, "search and delete org");

		op.getSearchEdt().sendKeys(organization);
		wlib.select(op.getSearchDD(), "Organization Name");
		 op.getSearchBtn().click();
		
		driver.findElement(By.xpath("//a[text()='"+organization+"']/../../td[8]/a[text()='del']")).click();
	    
         wlib.switchToAlertAndAccept(driver);
	    
		//navigate to recyclebin
 		UtilityClassObject.getTest().log(Status.INFO, "navigate to recyclebin page");

		hp.navigateToRecyclePage();
		
		//search and restore
 		UtilityClassObject.getTest().log(Status.INFO, "search and restore org from recyclebin page");

		RecycleBinPage rp=new RecycleBinPage(driver);
		rp.getRcsearchEdt().sendKeys(organization);
		wlib.select(rp.getRcsearchDD(), "Organization Name");
		rp.getRcsearchBtn().click();
		
		driver.findElement(By.xpath("//a[text()='"+organization+"']/../../td[8]/a[text()='restore']")).click();
		wlib.switchToAlertAndAccept(driver);
		
		Thread.sleep(2000);
		 //go back to organization page
		hp.getOrgLink().click();

		//search for organization
 		UtilityClassObject.getTest().log(Status.INFO, "search for org");

		op.getSearchEdt().sendKeys(organization);
		wlib.select(op.getSearchDD(), "Organization Name");
		 op.getSearchBtn().click();
				
		String data = driver.findElement(By.xpath("//a[text()='"+organization+"']")).getText();
		System.out.println(data +"=====" +organization +"restored succesfully ");
 		UtilityClassObject.getTest().log(Status.INFO, "org restored succesfully" +organization);

		
	}
		
}
