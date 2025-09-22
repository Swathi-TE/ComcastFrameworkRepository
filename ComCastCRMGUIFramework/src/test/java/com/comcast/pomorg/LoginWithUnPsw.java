package com.comcast.pomorg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.PageFactory;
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
import com.comcast.generic.webdriverutility.JavaUtility;
import com.comcast.generic.webdriverutility.UtilityClassObject;
import com.comcast.generic.webdriverutility.WebdriverUtility;

import io.github.bonigarcia.wdm.WebDriverManager;
    
/**
 * @author Swathi
 */

public class LoginWithUnPsw extends BaseClass
{
	@Test(groups = "smokeTest")
	public void createOrgTest() throws Throwable 
	{    
		UtilityClassObject.getTest().log(Status.INFO, "read the data from excel");
	    //read data from excel
		//String num = RandomStringUtils.randomNumeric(3);
		String organization =elib.getDataFromExcel("sheet1", 1, 0) + jlib.getRandonNumber();
		System.out.println(organization);
		
		
		//navigate to organization
		UtilityClassObject.getTest().log(Status.INFO, "navigate to org page");
		HomePage hp=new HomePage(driver);
		hp.getOrgLink().click();
		
		//driver.findElement(By.xpath("(//a[text()='Organizations'])[1]")).click();
		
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
		 
		
		/*if(actualtext.contains(organization))
	    {
	    	System.out.println(organization+ "======= header verification succesfull=========");
	    }
	    
	    else
	    {
	    	System.out.println(organization+ "=======verification not succesfull=========");
	    }
		*/
	   
	    //verify organization name
		
		 String orgname = opi.getGetOrgName().getText();
		 Assert.assertEquals(orgname, organization);
	    
	    if(orgname.equals(organization))
	    {
	    	System.out.println(organization +"=" +orgname);
	    }
	    else
	    {
	    	System.out.println("==not matching==");
	    }
	}
	@Test(groups = "regressionTest")
	public void createOrgWithIndustry() throws Throwable
	{
		UtilityClassObject.getTest().log(Status.INFO, "read the data from excel");

		 //read data from excel
		String organization =elib.getDataFromExcel("sheet1", 1, 0) + jlib.getRandonNumber();
		String industry=elib.getDataFromExcel("Sheet1", 1, 3);
		String type = elib.getDataFromExcel("Sheet1", 1, 4);
		System.out.println(organization);
		
		
		//navigate to organization
		UtilityClassObject.getTest().log(Status.INFO, "navigate to organization page");

		HomePage hp=new HomePage(driver);
		hp.getOrgLink().click();
				
		//click on organization btn
		UtilityClassObject.getTest().log(Status.INFO, "navigate to create organization page");

		OrganizationsPage op=new OrganizationsPage(driver);
		op.getCreateNewOrgBtn().click();
		
		
		//enter all the details and click on save
		UtilityClassObject.getTest().log(Status.INFO, "create a new org");

		CreatingNewOrganizationPage ct=new CreatingNewOrganizationPage(driver);
		ct.getOrgNameEdt().sendKeys(organization);
		wlib.select(ct.getIndDD(), industry);
		wlib.select(ct.getTypeDD(), type);
		ct.getSaveBtn().click();
		UtilityClassObject.getTest().log(Status.INFO, organization + "created with" +industry +"and" + type);

		
		
		OrganizationInfoPage opi=new OrganizationInfoPage(driver);
		String actualindustry = opi.getInd().getText();
		String actualtype = opi.getType().getText();
		
		
		 //verify industry
		Assert.assertEquals(actualindustry, industry);
		
	    /*    if(actualindustry.equals(industry))
	    {
	    	System.out.println(actualindustry+ "=" +industry);
	    }
	    
	    else
	    {
	    	System.out.println(actualindustry+ "=======verification not succesfull=========");
	    }
	    */
		
		
	    //verify type
		Assert.assertEquals(actualtype, type);
		
	 /*   if(actualtype.equals(type))
	    {
	    	System.out.println(actualtype +"=" +type);
	    }
	    else
	    {
	    	System.out.println("==not matching==");
	    }
	   */ 
	}
	
		
		
	@Test(groups = "regressionTest")
	public void createOrgWithPhno() throws Throwable
	{
		UtilityClassObject.getTest().log(Status.INFO, "read the data from excel");

		 //read data from excel
		String organization =elib.getDataFromExcel("sheet1", 1, 0) + jlib.getRandonNumber();
		String phno = elib.getDataFromExcel("Sheet1", 1, 5);
		System.out.println(organization);
		
		
		//navigate to organization
		UtilityClassObject.getTest().log(Status.INFO, "navigate to organization page");

		HomePage hp=new HomePage(driver);
		hp.getOrgLink().click();
				
		//click on organization btn
		UtilityClassObject.getTest().log(Status.INFO, "navigate to create organization page");
		OrganizationsPage op=new OrganizationsPage(driver);
		op.getCreateNewOrgBtn().click();
		
		
		//enter all the details and click on save
		UtilityClassObject.getTest().log(Status.INFO, "create a new org");
		CreatingNewOrganizationPage ct=new CreatingNewOrganizationPage(driver);
		ct.getOrgNameEdt().sendKeys(organization);
		ct.getPh().sendKeys(phno);
		ct.getSaveBtn().click();
		
		UtilityClassObject.getTest().log(Status.INFO, organization +"created with" +phno);

		
		OrganizationInfoPage opi=new OrganizationInfoPage(driver);
		 String actualph = opi.getPhno().getText();
		
		 //verify phone number
		 Assert.assertEquals(actualph, phno);
	  /*  if(phno.equals(actualph))
	    {
	    	System.out.println(phno +"=" +actualph +"matching phno");
	    }
	    else
	    {
	    	System.out.println("==phno not matching==");
	    }
		*/		 
	}
	}


