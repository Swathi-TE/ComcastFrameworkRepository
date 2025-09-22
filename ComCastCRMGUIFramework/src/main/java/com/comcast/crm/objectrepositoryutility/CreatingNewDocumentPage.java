package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreatingNewDocumentPage
{
	WebDriver driver;
	public CreatingNewDocumentPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "notes_title")
	private WebElement titleEdt;
	
	@FindBy(name = "folderid")
	private WebElement folderDD;
	
	@FindBy(xpath = "(//input[@title=\"Save [Alt+S]\"])[1]")
	private WebElement saveBtn;
	
	public WebElement getTitleEdt() {
		return titleEdt;
	}

	public WebElement getFolderDD() {
		return folderDD;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}
	
}
