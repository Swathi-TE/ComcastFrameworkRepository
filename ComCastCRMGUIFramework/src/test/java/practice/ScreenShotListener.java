package practice;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.events.EventFiringWebDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ScreenShotListener 
{
@Test

public void amazonTest() throws Throwable
{
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	driver.get("http://amazon.com");
	
	EventFiringWebDriver edriver=new EventFiringWebDriver(driver);
	File src = edriver.getScreenshotAs(OutputType.FILE);
	FileUtils.copyFile(src, new File("./screenshot/test.png"));
}
}
