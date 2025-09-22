package com.comcast.crm.documents;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.objectrepositoryutility.CreatingNewDocumentPage;
import com.comcast.crm.objectrepositoryutility.DocumentsPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.generic.webdriverutility.JavaUtility;
import com.comcast.generic.webdriverutility.UtilityClassObject;
import com.comcast.generic.webdriverutility.WebdriverUtility;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CreateFolderAndDocument extends BaseClass
{
	@Test
	public void createDoc() throws Throwable 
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
		lp.LoginToApp(USERNAME, PASSWORD);  */
	
		//read data from excel
		UtilityClassObject.getTest().log(Status.INFO, "read the data from excel");

		ExcelUtility elib=new ExcelUtility();
		String foldername =elib.getDataFromExcel("documents", 1, 0)+jlib.getRandonNumber();
		UtilityClassObject.getTest().log(Status.INFO, "read the data from excel");

		
		//navigate to documents
		UtilityClassObject.getTest().log(Status.INFO, "navigate to decuments");

		HomePage hp=new HomePage(driver);
		hp.getDocLink().click();
		
		//add folder
		UtilityClassObject.getTest().log(Status.INFO, "create a folder");


		DocumentsPage dp=new DocumentsPage(driver);
		dp.getFolderBtn().click();
		dp.getFnameEdt().sendKeys(foldername);
		dp.getFsave().click();
		UtilityClassObject.getTest().log(Status.INFO, "created a folder" + foldername);

		
		//navigate to add document
		UtilityClassObject.getTest().log(Status.INFO, "navigate to create documents");

		dp.getDocAddBtn().click();
		
		//add details
		UtilityClassObject.getTest().log(Status.INFO, "create a new document");

		String title =elib.getDataFromExcel("documents", 1, 1) + jlib.getRandonNumber();
        
		CreatingNewDocumentPage cdp=new CreatingNewDocumentPage(driver);
		cdp.getTitleEdt().sendKeys(title);
  
		wlib.select(cdp.getFolderDD(), foldername);  
		cdp.getSaveBtn().click();
		UtilityClassObject.getTest().log(Status.INFO, "created a new document with title" +title +" with folder" + foldername);

		
		
	}
}
