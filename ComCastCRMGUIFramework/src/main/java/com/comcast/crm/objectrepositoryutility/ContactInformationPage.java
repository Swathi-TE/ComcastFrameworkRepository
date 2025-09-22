package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactInformationPage 
{
	WebDriver driver;
	public ContactInformationPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(className =  "dvHeaderText")
	private WebElement getcontactName;
	
	public WebElement getGetcontactName() {
		return getcontactName;
	}
	
	@FindBy(id = "dtlview_Support Start Date")
	private WebElement actSupportDate;
	
	public WebElement getActSupportDate() {
		return actSupportDate;
	}

	public WebElement getActEndDate() {
		return actEndDate;
	}

	@FindBy(id = "dtlview_Support End Date")
	private WebElement actEndDate;
	
	@FindBy(id = "mouseArea_Organization Name")
	private WebElement orgname;
	
	public WebElement getOrgname() {
		return orgname;
	}

}
