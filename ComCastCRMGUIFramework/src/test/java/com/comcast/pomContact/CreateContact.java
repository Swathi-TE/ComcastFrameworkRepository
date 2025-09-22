package com.comcast.pomContact;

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
import com.comcast.crm.objectrepositoryutility.ContactInformationPage;
import com.comcast.crm.objectrepositoryutility.ContactsPage;
import com.comcast.crm.objectrepositoryutility.CreatingNewContactPage;
import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.crm.objectrepositoryutility.OrganizationSearchPage;
import com.comcast.crm.objectrepositoryutility.OrganizationsPage;
import com.comcast.generic.webdriverutility.JavaUtility;
import com.comcast.generic.webdriverutility.UtilityClassObject;
import com.comcast.generic.webdriverutility.WebdriverUtility;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CreateContact extends BaseClass {
	@Test(groups = "smokeTest")
	public void createContactTest() throws Throwable {  
		
		//read data from excel
		UtilityClassObject.getTest().log(Status.INFO, "read the data from excel");
		String lastname = elib.getDataFromExcel("contact", 1, 0) + jlib.getRandonNumber();


		// navigate to contact module
		UtilityClassObject.getTest().log(Status.INFO, "navigate to contacts page");

		HomePage hp = new HomePage(driver);
		hp.getContactLink().click();

		// click on add contact
		UtilityClassObject.getTest().log(Status.INFO, "navigate to create contacts page");

		ContactsPage cp = new ContactsPage(driver);
		cp.getContactBtn().click();

		// add details
		UtilityClassObject.getTest().log(Status.INFO, "create a new contact");

		CreatingNewContactPage cnp = new CreatingNewContactPage(driver);
		cnp.getLastNameEdt().sendKeys(lastname);

		cnp.getSaveBtn().click();
		UtilityClassObject.getTest().log(Status.INFO,"created a new contact with " + lastname);


		// verify contact header
		ContactInformationPage cip = new ContactInformationPage(driver);
		String header = cip.getGetcontactName().getText();
		boolean status = header.contains(lastname);
		Assert.assertEquals(status, true);
		
		
	  /*	if (header.contains(lastname)) {
			System.out.println(lastname + "=======contact header verification succesfull=========");
		}

		else {
			System.out.println(lastname + "=======verification not succesfull=========");
		}
		*/
	}
	

	@Test(groups = "regressionTest")
	public void createContactWithsupportDateTest() throws Throwable
	{
		UtilityClassObject.getTest().log(Status.INFO, "read the data from excel");

		// navigate to contact module
		UtilityClassObject.getTest().log(Status.INFO, "navigate to contacts page");

		HomePage hp = new HomePage(driver);
		hp.getContactLink().click();

		// click on add contact
		UtilityClassObject.getTest().log(Status.INFO, "navigate to create contacts page");
		ContactsPage cp = new ContactsPage(driver);
		cp.getContactBtn().click();

		// add details
		UtilityClassObject.getTest().log(Status.INFO, "create a new contact");

		ExcelUtility eu = new ExcelUtility();
		String lastname = elib.getDataFromExcel("contact", 1, 0) + jlib.getRandonNumber();

		CreatingNewContactPage cnp = new CreatingNewContactPage(driver);
		cnp.getLastNameEdt().sendKeys(lastname);

		String startdate = jlib.getSystemDateYYYYDDMM();
		String enddate = jlib.getRequiredDateYYYYDDMM(30);

		// start date
		cnp.getSdDate().clear();
		cnp.getSdDate().sendKeys(startdate);

		// end date
		cnp.getEdDate().clear();
		cnp.getEdDate().sendKeys(enddate);

		cnp.getSaveBtn().click();
		
		UtilityClassObject.getTest().log(Status.INFO,"created a new contact with " + startdate  +"and " +enddate );


		ContactInformationPage cip = new ContactInformationPage(driver);
		String actualsd = cip.getActSupportDate().getText();
		String actualed = cip.getActEndDate().getText();

		// verify startdate
		Assert.assertEquals(actualsd, startdate);
		
	   /*	if (actualsd.equals(startdate)) {
			
			System.out.println(actualsd + "=" + startdate + "startdate matching");
		} else {
			System.out.println("==not matching==");
		}
       */
		
		// verify endate
		Assert.assertEquals(actualed, enddate);
		
		/*if (actualed.equals(enddate)) {
			System.out.println(actualed + "=" + enddate + "enddate matching");
		} else {
			System.out.println("==not matching==");
		}
		*/
	}

	@Test(groups = "regressionTest")
	public void createContactWithOrgTest() throws Throwable {
		
		UtilityClassObject.getTest().log(Status.INFO, "read the data from excel");

		// read data from excel
		String organization = elib.getDataFromExcel("sheet1", 1, 0) + jlib.getRandonNumber();
		String lastname = elib.getDataFromExcel("contact", 1, 0) + jlib.getRandonNumber();

		System.out.println(organization);

		// navigate to organization
		UtilityClassObject.getTest().log(Status.INFO, "navigate to organization page");

		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();

		// click on organization btn
		UtilityClassObject.getTest().log(Status.INFO, "navigate to create org page");
		OrganizationsPage op = new OrganizationsPage(driver);
		op.getCreateNewOrgBtn().click();

		// enter all the details and click on save
		UtilityClassObject.getTest().log(Status.INFO, "create a new org");
		CreatingNewOrganizationPage ct = new CreatingNewOrganizationPage(driver);
		ct.createOrg(organization);
		UtilityClassObject.getTest().log(Status.INFO, "created a new organization " +organization);


		Thread.sleep(3000);
		// click on contacts
		UtilityClassObject.getTest().log(Status.INFO, "navigate to contacts page");
		hp.getContactLink().click();

		// click on add contact
		UtilityClassObject.getTest().log(Status.INFO, "navigate to create contacts page");

		ContactsPage cp = new ContactsPage(driver);
		cp.getContactBtn().click();

		// add details
		UtilityClassObject.getTest().log(Status.INFO, "create a new contact");

		CreatingNewContactPage cnp = new CreatingNewContactPage(driver);
		cnp.getLastNameEdt().sendKeys(lastname);
		cnp.getOrgaddBtn().click();

		// switch to child window
		wlib.switchToTabOnUrl(driver, "module=Accounts");
		OrganizationSearchPage osp = new OrganizationSearchPage(driver);
		osp.getSearchEdt().sendKeys(organization);
		osp.getSearchBtn().click();
		driver.findElement(By.xpath("//a[text()='" + organization + "']")).click();

		// switch to parent window
		wlib.switchToTabOnUrl(driver, "Contacts&action");

		cnp.getSaveBtn().click();
		UtilityClassObject.getTest().log(Status.INFO,"created a new contact with " + organization );


		// verify organization header
		ContactInformationPage cip = new ContactInformationPage(driver);
		String orgname = cip.getOrgname().getText();
		boolean actOrg = orgname.contains(organization);
		Assert.assertEquals(actOrg, true);
		
		/* if (orgname.contains(organization)) {
			System.out.println(organization + "==verification succesfull==" + "organization matching");
		}

		else {
			System.out.println(organization + "==verification not succesfull==");
		}
       */
	}
}
