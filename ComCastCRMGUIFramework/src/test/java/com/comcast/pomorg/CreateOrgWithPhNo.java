package com.comcast.pomorg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationsPage;
import com.comcast.generic.webdriverutility.JavaUtility;
import com.comcast.generic.webdriverutility.WebdriverUtility;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CreateOrgWithPhNo 
{
	public static void main(String[] args) throws Throwable 
	{
		WebdriverUtility wb=new WebdriverUtility();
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
		lp.LoginToApp(USERNAME, PASSWORD);
		
		
		
	    //read data from excel
		ExcelUtility eu=new ExcelUtility();
		String organization =eu.getDataFromExcel("sheet1", 1, 0) + jlib.getRandonNumber();
		String phno = eu.getDataFromExcel("Sheet1", 1, 5);
		System.out.println(organization);
		
		
		//navigate to organization
		HomePage hp=new HomePage(driver);
		hp.getOrgLink().click();
				
		//click on organization btn
		OrganizationsPage op=new OrganizationsPage(driver);
		op.getCreateNewOrgBtn().click();
		
		
		//enter all the details and click on save
		CreatingNewOrganizationPage ct=new CreatingNewOrganizationPage(driver);
		ct.getOrgNameEdt().sendKeys(organization);
		ct.getPh().sendKeys(phno);
		ct.getSaveBtn().click();
		
		OrganizationInfoPage opi=new OrganizationInfoPage(driver);
		 String actualph = opi.getPhno().getText();
		
		 //verify phone number
	    if(phno.equals(actualph))
	    {
	    	System.out.println(phno +"=" +actualph +"matching phno");
	    }
	    else
	    {
	    	System.out.println("==phno not matching==");
	    }
				 
	    driver.quit();
	}
}
