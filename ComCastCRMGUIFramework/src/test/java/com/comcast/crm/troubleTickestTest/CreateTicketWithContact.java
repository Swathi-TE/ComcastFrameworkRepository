package com.comcast.crm.troubleTickestTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.objectrepositoryutility.ContactSearchPage;
import com.comcast.crm.objectrepositoryutility.ContactsPage;
import com.comcast.crm.objectrepositoryutility.CreateNewTicketPage;
import com.comcast.crm.objectrepositoryutility.CreatingNewContactPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.crm.objectrepositoryutility.TroubleTicketsPage;
import com.comcast.generic.webdriverutility.JavaUtility;
import com.comcast.generic.webdriverutility.UtilityClassObject;
import com.comcast.generic.webdriverutility.WebdriverUtility;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CreateTicketWithContact extends BaseClass
{
	@Test
	public void ticketWithContact() throws Throwable 
	{
		/*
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
		lp.LoginToApp(USERNAME, PASSWORD);*/
		
		//read data from excel
		UtilityClassObject.getTest().log(Status.INFO, "read the data from excel");
		String lastname =elib.getDataFromExcel("contact", 1, 0) + jlib.getRandonNumber();
		String tname =elib.getDataFromExcel("ticket", 1, 0) + jlib.getRandonNumber();

	    //navigate to contact module
		UtilityClassObject.getTest().log(Status.INFO, "navigate to contacts page");

		HomePage hp=new HomePage(driver);
		hp.getContactLink().click();
		
		//click on add contact
		UtilityClassObject.getTest().log(Status.INFO, "navigate to create contacts page");

		ContactsPage cp=new ContactsPage(driver);
		cp.getContactBtn().click();
		
		//add details
		UtilityClassObject.getTest().log(Status.INFO, "create a new contact");

		CreatingNewContactPage cnp=new CreatingNewContactPage(driver);
		cnp.getLastNameEdt().sendKeys(lastname);
		
		cnp.getSaveBtn().click();
		
		Thread.sleep(3000);
		//navigate to tickets
		UtilityClassObject.getTest().log(Status.INFO, "navigate to troubleticket page");
		hp.getTroubleLink().click();
		
		//click on add ticket
		TroubleTicketsPage tp=new TroubleTicketsPage(driver);
		tp.getTicketBtn().click();
		
		//add details
		   UtilityClassObject.getTest().log(Status.INFO, "navigate to create troubleticket page");
		CreateNewTicketPage ctp=new CreateNewTicketPage(driver);
		ctp.getTitleEdt().sendKeys(tname);
		ctp.getContactaddBtn().click();
		
		   
		//switch to child window
		wlib.switchToTabOnUrl(driver, "module=Contacts");
		ContactSearchPage csp=new ContactSearchPage(driver);
		csp.getSearchEdt().sendKeys(lastname);
		csp.getSearchBtn().click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[text()=' "+lastname+"']")).click();
		
		//switch to parent window
		wlib.switchToTabOnUrl(driver, "DetailView&parenttab");
		ctp.getSaveBtn().click();
		   UtilityClassObject.getTest().log(Status.INFO, "troubleticket created with lastname" +lastname);

		 		                
	}
}
