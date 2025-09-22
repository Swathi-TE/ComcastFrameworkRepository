package com.comcast.pomContact;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.objectrepositoryutility.ContactInformationPage;
import com.comcast.crm.objectrepositoryutility.ContactsPage;
import com.comcast.crm.objectrepositoryutility.CreatingNewContactPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.generic.webdriverutility.JavaUtility;
import com.comcast.generic.webdriverutility.WebdriverUtility;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CreateConWithDate 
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
		
	    //navigate to contact module
		HomePage hp=new HomePage(driver);
		hp.getContactLink().click();
		
		//click on add contact
		ContactsPage cp=new ContactsPage(driver);
		cp.getContactBtn().click();
		
		//add details
		ExcelUtility eu=new ExcelUtility();
		String lastname =eu.getDataFromExcel("contact", 1, 0) + jlib.getRandonNumber();
		
		CreatingNewContactPage cnp=new CreatingNewContactPage(driver);
		cnp.getLastNameEdt().sendKeys(lastname);
		
		String startdate = jlib.getSystemDateYYYYDDMM();
		String enddate =jlib.getRequiredDateYYYYDDMM(30);
		
		//start date
		cnp.getSdDate().clear();
		cnp.getSdDate().sendKeys(startdate);
		
		//end date
		cnp.getEdDate().clear();
		cnp.getEdDate().sendKeys(enddate);
		
		
		cnp.getSaveBtn().click();
		
		
		ContactInformationPage cip=new ContactInformationPage(driver);
		String actualsd = cip.getActSupportDate().getText();
		String actualed = cip.getActEndDate().getText();
		
		//verify startdate
	    if(actualsd.equals(startdate))
	    {
	    	System.out.println(actualsd +"=" +startdate + "startdate matching");
	    }
	    else
	    {
	    	System.out.println("==not matching==");
	    }
	    
	    //verify endate
	    if(actualed.equals(enddate))
	    {
	    	System.out.println(actualed +"=" +enddate +"enddate matching");
	    }
	    else
	    {
	    	System.out.println("==not matching==");
	    }
		
	    driver.quit();
		
	}
}
