package TestingPack;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;

public class ReusedMethods extends ExecuteTestCases{
      
	
	WebElement xp(String k)
	{
		return driver.findElement(By.xpath(obj.getProperty(k)));
	}
	
	void t(int h) throws InterruptedException
	{
		int a = h*1000;
		Thread.sleep(a);
	}
	
	void ss(String x) throws IOException
	{
		File Src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File Tgt = new File("C:\\ApiProject\\Batch106_11AM_OrangeHRM_DDF\\TestEvidences\\"+x+".jpg");
		FileHandler.copy(Src, Tgt);
	}
}
