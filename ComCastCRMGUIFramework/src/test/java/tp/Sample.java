package tp;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Sample
{
	@Test
	public void m1() {
		Date dateObj=new Date();
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
		String date = sdf.format(dateObj);		   
		System.out.println(date);

		
		Calendar cal=sdf.getCalendar();   
		//Calendar cal=Calendar.getInstance();
		cal.add(Calendar.DAY_OF_MONTH,20);
		String reqDate = sdf.format(cal.getTime());
		System.out.println(reqDate);
	}
}
