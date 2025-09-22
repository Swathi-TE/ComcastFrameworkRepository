package com.comcast.crm.orgtest;

import java.time.Duration;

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

public class CreateOrganizationTest 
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
	driver.get(URL);
//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	
	driver.findElement(By.name("user_name")).sendKeys(USERNAME);
	driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
	driver.findElement(By.id("submitButton")).click();       
	
    //read data from excel
	//String num = RandomStringUtils.randomNumeric(3);
	ExcelUtility eu=new ExcelUtility();
	String organization =eu.getDataFromExcel("sheet1", 1, 0) + jlib.getRandonNumber();
	System.out.println(organization);
	
	driver.findElement(By.xpath("(//a[text()='Organizations'])[1]")).click();
	driver.findElement(By.xpath("//img[@src=\"themes/softed/images/btnL3Add.gif\"]")).click();
	driver.findElement(By.name("accountname")).sendKeys(organization);
    driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
    
    String actualtext = driver.findElement(By.className("dvHeaderText")).getText();
     String orgname = driver.findElement(By.id("dtlview_Organization Name")).getText();
    
    //verify organization header
    if(actualtext.contains(organization))
    {
    	System.out.println(organization+ "======= header verification succesfull=========");
    }
    
    else
    {
    	System.out.println(organization+ "=======verification not succesfull=========");
    }
    
    //verify organization name
    if(orgname.equals(organization))
    {
    	System.out.println(organization +"=" +orgname);
    }
    else
    {
    	System.out.println("==not matching==");
    }
    
    driver.quit();
}
}
