package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateNewTicketPage 
{
	WebDriver driver;
	public CreateNewTicketPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "ticket_title")
	private WebElement titleEdt;
	
	public WebElement getTitleEdt() {
		return titleEdt;
	}
	
	@FindBy(xpath = "(//input[@title=\"Save [Alt+S]\"])[1]")
	private WebElement saveBtn;
	
	public WebElement getSaveBtn() {
		return saveBtn;
	}
	
	@FindBy(xpath = "//input[@name='parent_name']/following-sibling::img")
	private WebElement contactaddBtn;
	
	public WebElement getContactaddBtn() {
		return contactaddBtn;
	}
	
}
