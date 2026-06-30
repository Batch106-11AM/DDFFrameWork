package BasePack;

import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

public class BaseClass {
  public static WebDriver driver;
  public static Properties obj;
  @BeforeClass
  public void openBro() throws IOException {
	  System.setProperty("webdriver.chrome.driver", "C:\\ApiProject\\Batch106_11AM_OrangeHRM_DDF\\MyDriver\\chromedriver.exe");
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  
	  FileInputStream ff = new FileInputStream("C:\\ApiProject\\Batch106_11AM_OrangeHRM_DDF\\src\\data\\java\\TestData\\OrangeHRMData");
	  obj = new Properties();
	  obj.load(ff);
	  //System.out.println(P.getProperty("R"));
	  
	  	  
	  
  
  }
  
   

  @AfterMethod
  public void closeBro() throws InterruptedException {
	  
	  Thread.sleep(2000);
	  System.out.println("Program executed succesfully");
	 // driver.quit();
  }

}
