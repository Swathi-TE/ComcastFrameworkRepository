package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DocumentsPage 
{
	WebDriver driver;
	public DocumentsPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//img[@alt=\"Create Document...\"]")
	private WebElement docAddBtn;
	
	@FindBy(xpath = "//input[@value='Add Folder']")
	private WebElement folderBtn;
	
	@FindBy(id = "folder_name")
	private WebElement fnameEdt;
	
	public WebElement getDocAddBtn() {
		return docAddBtn;
	}

	public WebElement getFolderBtn() {
		return folderBtn;
	}

	public WebElement getFnameEdt() {
		return fnameEdt;
	}

	public WebElement getFsave() {
		return fsave;
	}

	@FindBy(name = "save")
	private WebElement fsave;
}
