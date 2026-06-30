package TestingPack;

import java.awt.AWTException;
import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import BasePack.BaseClass;

public class ExecuteTestCases extends BaseClass{
	  @Test
	  public void DDFTesting() throws InterruptedException, AWTException, IOException
	  {
		  Scripting S = new Scripting();
		  S.Login();
		 //S.addone();
		 // S.addoneexcel();
		  S.addmultipleexcel();
	  }
}
