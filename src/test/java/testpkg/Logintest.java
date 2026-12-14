package testpkg;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Utilitiespkg.Excelutil;
import basepkg.Reporterclass;
import basepkg.baseclass;
import pagepkg.Loginpage;

public class Logintest extends baseclass{
Loginpage log;
	
	@DataProvider(name="loginData")
	public Object[][] getData() throws Exception 
	{
		
		String path="C:\\Users\\MUNEERA\\Downloads\\opencartdata.xlsx";
		return Excelutil.getTestData(path, "Sheet1");
	}
	
	@Test(dataProvider="loginData",priority=1)
	public void logintest(String user,String pass) throws InterruptedException, IOException 
		{
			driver.get(url);
			
			test = extent.createTest("Login Test - " + user);
			log= new Loginpage (driver);
			
			log.logindata(user,pass);
			
			System.out.println("Executed for: " + user);
			
			String currenturl=driver.getCurrentUrl();
			if(currenturl.equals("https://tutorialsninja.com/demo/index.php?route=account/login"))
			{
				test.pass("Login successful for: "+user);
				
			}
			else
			{
				String screenshotname ="LoginFailed_" + user;
				Reporterclass.screenshotMethod(driver, screenshotname);
				test.addScreenCaptureFromPath("C:\\Users\\MUNEERA\\eclipse\\java-2026-09\\demoopencart\\reports"+screenshotname+".png");
			
				test.fail("Login failed for: " + user);
				Assert.fail("Login failed for: "+user);
			}
		}
	
//	 @Test(priority=1)
//	public void loginpagenavigation() throws IOException
//	{
//		 driver.get(url);
//
//		 test = extent.createTest("Login Page Navigation Test");
//		 log = new Loginpage(driver);
//		 log.loginlink.click();
//
//		 String actual = driver.getTitle();
//
//		 if (actual.contains("Login"))
//		 {
//			 System.out.println("Login page navigation successful");
//				test.pass("Login page navigation passed");
//		 }
//		 else {
//		     String screenshotname = "Login_Page_Navigation";
//		     Reporterclass.screenshotMethod(driver, screenshotname);
//			 test.addScreenCaptureFromPath("C:\\Users\\MUNEERA\\eclipse\\java-2026-09\\demoopencart\\reports"+screenshotname+".png");
//		     test.fail("Login page navigation failed " + actual);
//
//		     Assert.fail("Login Page Navigation Failed");
//		 }
//			 
//	}
//	 
//	 @Test(priority=3)
//	  
//	  public void buttontextvalidation() throws IOException 
//	 {
//		 driver.get(url);		
//		 test = extent.createTest("Button Text Validation Test");
//			log= new Loginpage (driver);
//			log.loginlink.click();
//			driver.navigate().refresh();
//			String text=log.loginbtn.getDomAttribute("value");
//			
//			if (text.equals("Log in"))
//			{
//				test.pass("Button text is Log in");
//			} 
//			else 
//			{
//				String screenshotname="button_text_validation";
//				Reporterclass.screenshotMethod(driver, screenshotname);
//				test.addScreenCaptureFromPath("C:\\Users\\MUNEERA\\eclipse\\java-2026-09\\demoopencart\\reports"+screenshotname+".png");
//				test.fail("Button text is not Log in");
//				Assert.fail("Button text is not Log in");
//			}
//				
//	}
	 
//	 @Test(priority=4)
//	 public void EmptyLogin() throws IOException
//	 {
//		 driver.get(url);		
//		 test = extent.createTest(" Login With Null Validation Test");
//		 log= new Loginpage (driver);
//		 log.loginlink.click();
//		 log.loginbtn.click();
//		 
//		 if(log.errormsg.isDisplayed())
//		 {
//			 test.pass("Error displayed : Login With Null Validation Test successfull  "); 
//		 }
//		 else 
//		 {
//			String screenshotname="LoginWithNull";
//			Reporterclass.screenshotMethod(driver, screenshotname);
//			test.addScreenCaptureFromPath("C:\\Users\\MUNEERA\\eclipse\\java-2026-09\\demoopencart\\reports"+screenshotname+".png");
//			test.fail("Login With Null Values");
//			Assert.fail("Login With Null Validation Test failed");
//			}
//		 
//		 
//		 
//	 }
//	

}
