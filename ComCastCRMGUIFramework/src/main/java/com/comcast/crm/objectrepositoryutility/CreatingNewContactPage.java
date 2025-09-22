package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreatingNewContactPage
{
	 WebDriver driver;

	public CreatingNewContactPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "lastname")
	private WebElement lastNameEdt;
	
	public WebElement getLastNameEdt() {
		return lastNameEdt;
	}
	
	@FindBy(xpath = "(//input[@title=\"Save [Alt+S]\"])[1]")
	private WebElement saveBtn;

	public WebElement getSaveBtn() {
		return saveBtn;
	}
	
	
	@FindBy(name = "support_start_date")
	private WebElement sdDate;
	
	public WebElement getSdDate() {
		return sdDate;
	}

	public WebElement getEdDate() {
		return edDate;
	}

	@FindBy(name = "support_end_date")
	private WebElement edDate;
	
	@FindBy(xpath = "//input[@name='account_name']/following-sibling::img")
	private WebElement orgaddBtn;

	public WebElement getOrgaddBtn() {
		return orgaddBtn;
	}
	
}
