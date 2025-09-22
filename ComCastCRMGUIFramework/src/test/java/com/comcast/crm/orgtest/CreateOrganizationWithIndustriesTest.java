package com.comcast.crm.orgtest;

import java.io.FileInputStream;
import java.io.FileReader;
import java.time.Duration;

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
import org.openqa.selenium.support.ui.Select;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.generic.webdriverutility.JavaUtility;
import com.comcast.generic.webdriverutility.WebdriverUtility;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CreateOrganizationWithIndustriesTest 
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
		//String num = RandomStringUtils.randomNumeric(3);
		 
		ExcelUtility eu=new ExcelUtility();
		String organization =eu.getDataFromExcel("sheet1", 1, 0) + jlib.getRandonNumber();
		String industry=eu.getDataFromExcel("Sheet1", 1, 3);
		String type = eu.getDataFromExcel("Sheet1", 1, 4);
		System.out.println(organization);
		System.out.println(industry);
		System.out.println(type);
		
		driver.findElement(By.xpath("(//a[text()='Organizations'])[1]")).click();
		driver.findElement(By.xpath("//img[@src=\"themes/softed/images/btnL3Add.gif\"]")).click();
		driver.findElement(By.name("accountname")).sendKeys(organization);
		
		//add  industry
		WebElement i = driver.findElement(By.name("industry"));
		wb.select(i, industry);
		//Select sindustry=new Select(i);
		//sindustry.selectByVisibleText(industry);
		
		
		//add type
		WebElement t = driver.findElement(By.name("accounttype"));
		wb.select(t, type);
		//Select stype=new Select(t);
		//stype.selectByVisibleText(type);
		
	    driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
	    
	    String actualindustry = driver.findElement(By.id("dtlview_Industry")).getText();
	     String actualtype = driver.findElement(By.id("dtlview_Type")).getText();
	    
	    //verify organization header
	    if(actualindustry.equals(industry))
	    {
	    	System.out.println(actualindustry+ "=" +industry);
	    }
	    
	    else
	    {
	    	System.out.println(actualindustry+ "=======verification not succesfull=========");
	    }
	    
	    //verify organization name
	    if(actualtype.equals(type))
	    {
	    	System.out.println(actualtype +"=" +type);
	    }
	    else
	    {
	    	System.out.println("==not matching==");
	    }
	    
	    driver.quit();
	}
}
