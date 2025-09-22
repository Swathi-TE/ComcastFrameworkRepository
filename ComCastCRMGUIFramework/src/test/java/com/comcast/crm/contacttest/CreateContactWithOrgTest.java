package com.comcast.crm.contacttest;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.generic.webdriverutility.JavaUtility;
import com.comcast.generic.webdriverutility.WebdriverUtility;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CreateContactWithOrgTest 
{
	public static void main(String[] args) throws Throwable 
	{
		WebdriverUtility wb=new WebdriverUtility();
		JavaUtility jlib=new JavaUtility();
        FileUtility fl=new FileUtility();
		
		String BROWSER = (String) fl.getDataFromProperties("browser");
		String URL = (String) fl.getDataFromProperties("url");
		String USERNAME = (String) fl.getDataFromProperties("username");
		String PASSWORD = (String) fl.getDataFromProperties("password");
		
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=null; 
		
		if(BROWSER.equals("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(BROWSER.equals("firefox"))
		{
			driver=new FirefoxDriver();
		}
		else if(BROWSER.equals("edge"))
		{
			driver=new EdgeDriver();
		}
		else
		{
			driver=new ChromeDriver();
		}
		driver.manage().window().maximize();
		wb.waitForPageToLoad(driver);
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get(URL);
		
		
		//login
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();       
		
		
		//fetch org from excel
		String num = RandomStringUtils.randomNumeric(3);
		ExcelUtility eu=new ExcelUtility();
		String organization =eu.getDataFromExcel("Sheet1", 1, 0) + jlib.getRandonNumber();
		System.out.println(organization);
		String lastname =eu.getDataFromExcel("contact", 1, 0) + jlib.getRandonNumber();
		System.out.println(lastname);
		
 
		 
		//navigate to organization
		driver.findElement(By.linkText("Organizations")).click();
		driver.findElement(By.xpath("//img[@src=\"themes/softed/images/btnL3Add.gif\"]")).click();
		
		//enter the org name
		driver.findElement(By.name("accountname")).sendKeys(organization);
	    driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
	    Thread.sleep(3000);
	    
	     
	    //navigate to contacts
	    driver.findElement(By.linkText("Contacts")).click();
	    driver.findElement(By.xpath("//img[@title=\"Create Contact...\"]")).click();
         
	    //enter all the details
	    driver.findElement(By.name("lastname")).sendKeys(lastname);
		
		
		driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();
		
		//switch to child window
		wb.switchToTabOnUrl(driver, "module=Accounts");
		
	driver.findElement(By.name("search_text")).sendKeys(organization);
	driver.findElement(By.name("search")).click();  
	Thread.sleep(3000);
	driver.findElement(By.xpath("//a[text()='"+organization+"']")).click();
	
	//switch to parent window
	wb.switchToTabOnUrl(driver, "Contacts&action");
	
	
	    driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
	    
	   
	     String orgname = driver.findElement(By.id("mouseArea_Organization Name")).getText();
	    
	    //verify organization header
	    if(orgname.contains(organization))
	    {
	    	System.out.println(organization+ "==verification succesfull==" + "organization matching");
	    }
	    
	    else
	    {
	    	System.out.println(organization+ "==verification not succesfull==");
	    }
	 
	   
	    
	    driver.quit();
	}
}
