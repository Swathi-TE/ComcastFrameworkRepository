package com.comcast.crm.objectrepositoryutility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * @author Swathi
 */
public class HomePage 
{
	
	WebDriver driver;
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
@FindBy(linkText = "Organizations")
private WebElement orgLink;

@FindBy(linkText = "Contacts")
private WebElement contactLink;

@FindBy(linkText = "Campaigns")
private WebElement campaignLink;

@FindBy(linkText = "More")
private WebElement moreLink;

@FindBy(xpath = "//img[@src=\"themes/softed/images/user.PNG\"]")
private WebElement adminImg;

@FindBy(linkText = "Sign Out")
private WebElement signOutLink;

public WebElement getOrgLink() {
	return orgLink;
}

public WebElement getCampaignLink() {
	return campaignLink;
}

public WebElement getMoreLink() {
	return moreLink;
}

public WebElement getContactLink() {
	return contactLink;
}

public void navigateToCampaignPage()
{
	Actions a=new Actions(driver);
	a.moveToElement(moreLink).perform();
    campaignLink.click();	
}

public void signOut()
{
	Actions a=new Actions(driver);
	a.moveToElement(adminImg).perform();
	signOutLink.click();
}

@FindBy(linkText = "Email")
private WebElement emailLink;

public WebElement getEmailLink() {
	return emailLink;
	
}
@FindBy(linkText = "Products")
private WebElement productsLink;

public WebElement getProductsLink() {
	return productsLink;
}

@FindBy(linkText = "Trouble Tickets")
private WebElement troubleLink;

public WebElement getTroubleLink() {
	return troubleLink;
}
@FindBy(linkText = "Recycle Bin")
private WebElement RecycleLink;

public WebElement getRecycleLink() {
	return RecycleLink;
}
public void navigateToRecyclePage()
{
	Actions a=new Actions(driver);
	a.moveToElement(moreLink).perform();
	RecycleLink.click();	
}

@FindBy(linkText = "Documents")
private WebElement docLink;

public WebElement getDocLink() {
	return docLink;
}

}
