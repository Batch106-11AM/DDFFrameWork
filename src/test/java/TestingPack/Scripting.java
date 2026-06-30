package TestingPack;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

public class Scripting extends ReusedMethods {
	
	public void Login() throws IOException {
		  driver.get(obj.getProperty("URL"));
		  xp("XUN").sendKeys(obj.getProperty("UN"));
		  xp("XPWD").sendKeys(obj.getProperty("PWD"));
		  xp("XSUB").click();
		  ss("After Login");
	  }
	
	
	public void addone() throws InterruptedException, AWTException
	{
			t(2);
			Actions A  = new Actions(driver);
			
			A.moveToElement(xp("XPIM")).perform();
			t(1);
			
			xp("XADD").click();
			driver.switchTo().frame(xp("XFRAME"));
			
			t(1);
			
			xp("XID").clear();
			
			t(1);
			
			xp("XID").sendKeys("9966");
			xp("XFIRST").sendKeys("Rose");
			xp("XLAST").sendKeys("Marie Gold");
			xp("XMID").sendKeys("Jasmine");
			xp("XNICK").sendKeys("Flowers");
			
			t(1);
			
			A.moveToElement(xp("XPHOTO")).click().perform();
			t(1);
			StringSelection SS = new StringSelection("C:\\My Personal\\Batches\\Batch106_11AM_Automation\\Images\\LinkedList.jpg");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(SS, null);
			t(1);
			Robot R = new Robot();
			R.keyPress(KeyEvent.VK_CONTROL);
			R.keyPress(KeyEvent.VK_V);
			R.keyRelease(KeyEvent.VK_CONTROL);
			R.keyRelease(KeyEvent.VK_V);
			
			t(1);
			
			R.keyPress(KeyEvent.VK_ENTER);
			R.keyRelease(KeyEvent.VK_ENTER);
			
			t(1);
			
			xp("XSAVE").click();
			
			t(4);
			
			xp("XBACK").click();
	}
	
	
	public void addoneexcel() throws InterruptedException, AWTException, IOException
	{
		
		FileInputStream fis = new FileInputStream("C:\\ApiProject\\Batch106_11AM_OrangeHRM_DDF\\src\\data\\java\\TestData\\OrangeHRMBatch106.xlsx");
		XSSFWorkbook w = new XSSFWorkbook(fis);
		XSSFSheet sht = w.getSheet("CreateEmployee");
		
		//String eid = sht.getRow(1).getCell(0).getStringCellValue();
		int eid = (int) sht.getRow(1).getCell(0).getNumericCellValue();
		String efirst = sht.getRow(1).getCell(1).getStringCellValue();
		String elast = sht.getRow(1).getCell(2).getStringCellValue();
		String emid = sht.getRow(1).getCell(3).getStringCellValue();
		String enick = sht.getRow(1).getCell(4).getStringCellValue();
		
		
			t(2);
			Actions A  = new Actions(driver);
			
			A.moveToElement(xp("XPIM")).perform();
			t(1);
			
			xp("XADD").click();
			driver.switchTo().frame(xp("XFRAME"));
			
			t(1);
			
			xp("XID").clear();
			
			t(1);
			
			xp("XID").sendKeys(String.valueOf(eid));
			xp("XFIRST").sendKeys(efirst);
			xp("XLAST").sendKeys(elast);
			xp("XMID").sendKeys(emid);
			xp("XNICK").sendKeys(enick);
			
			t(1);
			
			A.moveToElement(xp("XPHOTO")).click().perform();
			t(1);
			StringSelection SS = new StringSelection("C:\\My Personal\\Batches\\Batch106_11AM_Automation\\Images\\LinkedList.jpg");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(SS, null);
			t(1);
			Robot R = new Robot();
			R.keyPress(KeyEvent.VK_CONTROL);
			R.keyPress(KeyEvent.VK_V);
			R.keyRelease(KeyEvent.VK_CONTROL);
			R.keyRelease(KeyEvent.VK_V);
			
			t(1);
			
			R.keyPress(KeyEvent.VK_ENTER);
			R.keyRelease(KeyEvent.VK_ENTER);
			
			t(1);
			
			xp("XSAVE").click();
			
			t(4);
			
			xp("XBACK").click();
	}
	
	
	public void addmultipleexcel() throws InterruptedException, AWTException, IOException
	{
		
		FileInputStream fis = new FileInputStream("C:\\ApiProject\\Batch106_11AM_OrangeHRM_DDF\\src\\data\\java\\TestData\\OrangeHRMBatch106.xlsx");
		XSSFWorkbook w = new XSSFWorkbook(fis);
		XSSFSheet sht = w.getSheet("CreateEmployee");
		
		for(int h = 1 ; h <= sht.getLastRowNum() ; h++)
		{
		
		//String eid = sht.getRow(1).getCell(0).getStringCellValue();
		int eid = (int) sht.getRow(h).getCell(0).getNumericCellValue();
		String efirst = sht.getRow(h).getCell(1).getStringCellValue();
		String elast = sht.getRow(h).getCell(2).getStringCellValue();
		String emid = sht.getRow(h).getCell(3).getStringCellValue();
		String enick = sht.getRow(h).getCell(4).getStringCellValue();
		
		
			t(2);
			Actions A  = new Actions(driver);
			
			A.moveToElement(xp("XPIM")).perform();
			t(1);
			
			xp("XADD").click();
			driver.switchTo().frame(xp("XFRAME"));
			
			t(1);
			
			xp("XID").clear();
			
			t(1);
			
			xp("XID").sendKeys(String.valueOf(eid));
			xp("XFIRST").sendKeys(efirst);
			xp("XLAST").sendKeys(elast);
			xp("XMID").sendKeys(emid);
			xp("XNICK").sendKeys(enick);
			
			t(1);
			
			A.moveToElement(xp("XPHOTO")).click().perform();
			t(1);
			StringSelection SS = new StringSelection("C:\\ApiProject\\Batch106_11AM_OrangeHRM_DDF\\Emphotos\\" +efirst +".jpg" );
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(SS, null);
			t(1);
			Robot R = new Robot();
			R.keyPress(KeyEvent.VK_CONTROL);
			R.keyPress(KeyEvent.VK_V);
			R.keyRelease(KeyEvent.VK_CONTROL);
			R.keyRelease(KeyEvent.VK_V);
			
			t(1);
			
			R.keyPress(KeyEvent.VK_ENTER);
			R.keyRelease(KeyEvent.VK_ENTER);
			
			t(1);
			ss(efirst+"_Before Save");
			
			xp("XSAVE").click();
			
			t(4);
			ss(efirst+"_After Save");
			
			xp("XBACK").click();
			t(1);
			ss(efirst+"_After Add");
			System.out.println("The Employee with name " +efirst +", successfully added into the application");
			driver.switchTo().defaultContent();
		} //for loop ends
	}  //method ends
	
	
	

}
