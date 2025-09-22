package com.comcast.pomorg;

import org.openqa.selenium.By;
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

/**
 * @author Swathi
 */
public class DeleteOrgTest 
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
		System.out.println(organization);
		
		
		//navigate to organization
		HomePage hp=new HomePage(driver);
		hp.getOrgLink().click();
		
		
		//click on organization btn
		OrganizationsPage op=new OrganizationsPage(driver);
		op.getCreateNewOrgBtn().click();
		
		
		//enter all the details and click on save
		CreatingNewOrganizationPage ct=new CreatingNewOrganizationPage(driver);
		ct.createOrg(organization);
		
		
		//verify header msg
		OrganizationInfoPage opi=new OrganizationInfoPage(driver);
		String actualtext = opi.getGetHeaderMsg().getText();
		if(actualtext.contains(organization))
	    {
	    	System.out.println(organization+ "======= header verification succesfull=========");
	    }
	    
	    else
	    {
	    	System.out.println(organization+ "=======verification not succesfull=========");
	    }
		
	   
	    //verify organization name
	     String orgname = opi.getGetOrgName().getText();
	    if(orgname.equals(organization))
	    {
	    	System.out.println(organization +"=" +orgname);
	    }
	    else
	    {
	    	System.out.println("==not matching==");
	    }
	    
	    //go back to organization page
		hp.getOrgLink().click();

		//search for organization
		op.getSearchEdt().sendKeys(organization);
		wb.select(op.getSearchDD(), "Organization Name");
		 op.getSearchBtn().click();
		
		driver.findElement(By.xpath("//a[text()='"+organization+"']/../../td[8]/a[text()='del']")).click();
	    
	    wb.switchToAlertAndAccept(driver);
	    
	    //signOut
	    hp.signOut();
	    
	    driver.quit();
	    
	    System.out.println("done");
	}
	}

