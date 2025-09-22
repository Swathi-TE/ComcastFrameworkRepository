package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationInfoPage 
{
	
	WebDriver driver;
	public OrganizationInfoPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
@FindBy(className = "dvHeaderText")
private WebElement getHeaderMsg;

public WebElement getInd() {
	return ind;
}

public WebElement getType() {
	return type;
}
@FindBy(id = "dtlview_Organization Name")
private WebElement getOrgName;

@FindBy(id = "dtlview_Industry")
private WebElement ind;

@FindBy(id="dtlview_Type")
private WebElement type;

@FindBy(id = "dtlview_Phone")
private WebElement phno;

public WebElement getPhno() {
	return phno;
}

public WebElement getGetOrgName() {
	return getOrgName;
}

public WebElement getGetHeaderMsg() {
	return getHeaderMsg;
}

}
