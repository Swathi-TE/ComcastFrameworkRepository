package com.comcast.crm.orgtest;

import java.io.FileInputStream;
import java.io.FileReader;
import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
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

public class CreateOrgWithPhoneNoTest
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
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
		
		//login
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();       
		

		//read data from excel
		String num = RandomStringUtils.randomNumeric(3);
		 
		ExcelUtility eu=new ExcelUtility();
		String organization =eu.getDataFromExcel("sheet1", 1, 0) + jlib.getRandonNumber();
		 String phno = eu.getDataFromExcel("Sheet1", 1, 5);
		 System.out.println(organization);  
		 System.out.println(phno);  
		 
		
		driver.findElement(By.xpath("(//a[text()='Organizations'])[1]")).click();
		driver.findElement(By.xpath("//img[@src=\"themes/softed/images/btnL3Add.gif\"]")).click();
		driver.findElement(By.name("accountname")).sendKeys(organization); 
		
		//add phone number
		driver.findElement(By.name("phone")).sendKeys(phno);
	    driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
	    
	    String actualtext = driver.findElement(By.className("dvHeaderText")).getText();
	     String orgname = driver.findElement(By.id("dtlview_Organization Name")).getText();
	     String actualph = driver.findElement(By.id("dtlview_Phone")).getText();
	    
	    //verify organization header
	    if(actualtext.contains(organization))
	    {
	    	System.out.println(organization+ "=======header verification succesfull=========");
	    }
	    
	    else
	    {
	    	System.out.println(organization+ "=======verification not succesfull=========");
	    }
	    
	    //verify organization name
	    if(orgname.equals(organization))
	    {
	    	System.out.println(organization +"=" +orgname  +"matching orgname");
	    }
	    else
	    {
	    	System.out.println("==orgname not matching==");
	    }
	    //verify phonenumber
	    if(phno.equals(actualph))
	    {
	    	System.out.println(phno +"=" +actualph +"matching phno");
	    }
	    else
	    {
	    	System.out.println("==phno not matching==");
	    }
	    driver.quit();
	}
}
