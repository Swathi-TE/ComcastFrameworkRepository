package com.comcast.crm.listenerutility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.support.events.EventFiringWebDriver;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.basetest.BaseClass;
import com.comcast.generic.webdriverutility.UtilityClassObject;

public class ListImp implements ITestListener, ISuiteListener {
	public ExtentSparkReporter spark;
	public static ExtentReports report;
	public static ExtentTest test;
	String time = new Date().toString().replace(" ", "_").replace(":", "_");

	public void onStart(ISuite suite) {

		System.out.println("Report configuration");
		// spark config

		spark = new ExtentSparkReporter("./AdvanceReport/report"+time+".html");
		spark.config().setDocumentTitle("CRM Test Suite Results");
		spark.config().setReportName("CRM Report");
		spark.config().setTheme(Theme.STANDARD);

	      
		// add environment info
		report = new ExtentReports();
		report.attachReporter(spark);

		report.setSystemInfo("OS", "Windows-11");
		report.setSystemInfo("BROWSER", "Chrome-138");
	}

	public void onFinish(ISuite suite) {
		System.out.println("Report bachUP");
		report.flush();
	}

	public void onTestStart(ITestResult result) {
		System.out.println("======" + result.getMethod().getMethodName() + "===START==");
		test = report.createTest(result.getMethod().getMethodName());
		UtilityClassObject.setTest(test);
		test.log(Status.INFO, result.getMethod().getMethodName() + "====>Started<=====");

	}

	public void onTestSuccess(ITestResult result) {
		System.out.println("======" + result.getMethod().getMethodName() + "===END==");
		test.log(Status.PASS, result.getMethod().getMethodName() + "====>Completed<=====");

	}

	public void onTestFailure(ITestResult result) {

		/*
		 * EventFiringWebDriver edriver=new EventFiringWebDriver(BaseClass.sdriver);
		 * String time = new Date().toString().replace(" ", "_").replace(":","_"); File
		 * src = edriver.getScreenshotAs(OutputType.FILE); try { FileUtils.copyFile(src,
		 * new File("./screenshot/"+testName+ "+"+time+ ".png")); } catch (IOException
		 * e) { // TODO Auto-generated catch block e.printStackTrace(); }
		 */

		String testName = result.getMethod().getMethodName();

		// take screenshot
		TakesScreenshot ts = (TakesScreenshot)UtilityClassObject.getDriver();
		String src = ts.getScreenshotAs(OutputType.BASE64);

		

		test.addScreenCaptureFromBase64String(src, testName + "_" + time);
		test.log(Status.FAIL, result.getMethod().getMethodName() + "====>Failed<=====");

	}

}
