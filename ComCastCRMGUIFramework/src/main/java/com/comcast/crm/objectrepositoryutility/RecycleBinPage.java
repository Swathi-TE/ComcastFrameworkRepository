package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RecycleBinPage 
{
	WebDriver driver;
	public RecycleBinPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
@FindBy(className = "txtBox")
private WebElement rcsearchEdt;

@FindBy(name = "search_field")
private WebElement rcsearchDD;

public WebElement getRcsearchEdt() {
	return rcsearchEdt;
}

public WebElement getRcsearchDD() {
	return rcsearchDD;
}

@FindBy(xpath = "//input[@value=\" Search Now \"]")
private WebElement rcsearchBtn;
public WebElement getRcsearchBtn() {
	return rcsearchBtn;
}
}
