package com.comcast.pomContact;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.objectrepositoryutility.ContactInformationPage;
import com.comcast.crm.objectrepositoryutility.ContactsPage;
import com.comcast.crm.objectrepositoryutility.CreatingNewContactPage;
import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.crm.objectrepositoryutility.OrganizationSearchPage;
import com.comcast.crm.objectrepositoryutility.OrganizationsPage;
import com.comcast.generic.webdriverutility.JavaUtility;
import com.comcast.generic.webdriverutility.WebdriverUtility;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CreateConWithOrg 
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
		//String num = RandomStringUtils.randomNumeric(3);
		ExcelUtility eu=new ExcelUtility();
		String organization =eu.getDataFromExcel("sheet1", 1, 0) + jlib.getRandonNumber();
		String lastname =eu.getDataFromExcel("contact", 1, 0) + jlib.getRandonNumber();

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
		
		
		Thread.sleep(3000);
		//click on contacts
		hp.getContactLink().click();
		
		//click on add contact
				ContactsPage cp=new ContactsPage(driver);
				cp.getContactBtn().click();
				
				//add details
				CreatingNewContactPage cnp=new CreatingNewContactPage(driver);
				cnp.getLastNameEdt().sendKeys(lastname);
				cnp.getOrgaddBtn().click();
				
				//switch to child window
				wb.switchToTabOnUrl(driver, "module=Accounts");
				OrganizationSearchPage osp=new OrganizationSearchPage(driver);
				osp.getSearchEdt().sendKeys(organization);
				osp.getSearchBtn().click();
				driver.findElement(By.xpath("//a[text()='"+organization+"']")).click();
				
				//switch to parent window
				wb.switchToTabOnUrl(driver, "Contacts&action");
				
				cnp.getSaveBtn().click();
				
				 //verify organization header
				ContactInformationPage cip=new ContactInformationPage(driver);
				String orgname = cip.getOrgname().getText();
			    if(orgname.contains(organization))
			    {
			    	System.out.println(organization+ "==verification succesfull==" + "organization matching");
			    }
			    
			    else
			    {
			    	System.out.println(organization+ "==verification not succesfull==");
			    }
			 
			    driver.quit();
		
	}
}
