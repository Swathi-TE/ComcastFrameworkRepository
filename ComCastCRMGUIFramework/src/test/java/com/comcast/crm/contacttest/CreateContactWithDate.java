package com.comcast.crm.contacttest;

import java.io.FileInputStream;
import java.io.FileReader;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.generic.webdriverutility.JavaUtility;
import com.comcast.generic.webdriverutility.WebdriverUtility;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CreateContactWithDate 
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
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		
		//login to module
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();       
		
		//read data from excel
				String num = RandomStringUtils.randomNumeric(3);
				ExcelUtility eu=new ExcelUtility();
				String lastname =eu.getDataFromExcel("contact", 1, 0) + jlib.getRandonNumber();
				System.out.println(lastname);
		 
		//navigate to contact
		driver.findElement(By.xpath("(//a[text()='Contacts'])[1]")).click();
		
		
		driver.findElement(By.xpath("//img[@title=\"Create Contact...\"]")).click();
		
		
		//enter all the details
		String startdate = jlib.getSystemDateYYYYDDMM();
		String enddate =jlib.getRequiredDateYYYYDDMM(30);
	
		System.out.println(startdate);
		
		
		//String enddate = sim.format(cal.getTime());
		System.out.println(enddate);
		
		driver.findElement(By.name("lastname")).sendKeys(lastname);
	
		
		//startdate
		driver.findElement(By.name("support_start_date")).clear();
		driver.findElement(By.name("support_start_date")).sendKeys(startdate);
		
		//enddate
		driver.findElement(By.name("support_end_date")).clear();
		driver.findElement(By.name("support_end_date")).sendKeys(enddate);
		
		//save button
	    driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
	    
	    String ln = driver.findElement(By.id("dtlview_Last Name")).getText();
	     String header = driver.findElement(By.className("dvHeaderText")).getText();
	     String actualsd = driver.findElement(By.id("dtlview_Support Start Date")).getText();
	     String actualed = driver.findElement(By.id("dtlview_Support End Date")).getText();
	    
	    //verify contact header
	    if(header.contains(lastname))
	    {
	    	System.out.println(lastname+ "=======contact header verification succesfull=========");
	    }
	    
	    else
	    {
	    	System.out.println(lastname+ "=======verification not succesfull=========");
	    }
	    
	    //verify lastname
	    if(ln.equals(lastname))
	    {
	    	System.out.println(lastname +"=" +ln +"lastname matching");
	    }
	    else
	    {
	    	System.out.println("==not matching==");
	    }
	    
	    //verify startdate
	    if(actualsd.equals(startdate))
	    {
	    	System.out.println(actualsd +"=" +startdate + "startdate matching");
	    }
	    else
	    {
	    	System.out.println("==not matching==");
	    }
	    
	    //verify endate
	    if(actualed.equals(enddate))
	    {
	    	System.out.println(actualed +"=" +enddate +"enddate matching");
	    }
	    else
	    {
	    	System.out.println("==not matching==");
	    }
	    
	    driver.quit();
	}

}
