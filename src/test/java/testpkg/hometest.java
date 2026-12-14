package testpkg;

import basepkg.baseclass;
import pagepkg.homepage;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;


import basepkg.Reporterclass;

public class hometest extends baseclass{
	
	homepage hom;
	
	@Test(priority=1)
	
	public void logoverification() throws IOException, InterruptedException 
	{
      driver.get(url);
    		
		test = extent.createTest("Logo validation Test");
		
		hom= new homepage (driver);
		
		WebElement L = hom.logoverification();
		
		if(L.isDisplayed())
		{
			System.out.println("Logo is displayed");
			test.pass("Logo displayed");
		}
		else 
		{
			
			String screenshotname="logo_validation";
			Reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\MUNEERA\\eclipse\\java-2026-09\\demoopencart\\reports"+screenshotname+".png");
			test.fail("Logo not displayed ");
			Assert.fail("Logo not displayed");
		}
	}

	@Test(priority=2)
	public void fetchtitle() throws IOException, InterruptedException
	{
		 driver.get(url);
		 //Thread.sleep(3000);
		test = extent.createTest("Title Validation Test");
		String act= driver.getTitle();
		String exp= "Your Store";
		if (exp.equals(act)) 
		{
			  System.out.println("Title validation successful");
			  test.pass("Title validation passed");
		} 
		else 
		{
			  String screenshotname="title_validation";
				Reporterclass.screenshotMethod(driver, screenshotname);
				test.addScreenCaptureFromPath("C:\\Users\\MUNEERA\\eclipse\\java-2026-09\\demoopencart\\reports"+screenshotname+".png");
				test.fail("Title validation failed ");
				Assert.assertEquals(exp,act);
			}
		  
	}
	@Test(priority=3)
	public void searchbtnfunctionality() throws IOException
	{
		test = extent.createTest("Search button clickable Test");
		hom= new homepage (driver);
		if(hom.searchbuttonclickable().equals("Clickable"))
		{
			test.pass("Search button functionality test passed");	
		}
		else 
		{
			    String screenshotname="searchbutton_validation";
				Reporterclass.screenshotMethod(driver, screenshotname);
				test.addScreenCaptureFromPath("C:\\Users\\MUNEERA\\eclipse\\java-2026-09\\demoopencart\\reports"+screenshotname+".png");
				test.fail("Search button is not clickable  ");
				Assert.fail("button not clickable or enabled");
		}
		  
		
	}
	@Test(priority=4)
	public void searchproducts() throws IOException
	{
		driver.get(url);
		test = extent.createTest("Search functionality Test");
		hom= new homepage (driver);
		hom.searchproducts();
		String act= driver.getCurrentUrl();
		
		if (act.contains("search")) 
		{
			  System.out.println("Search successfully");
			  test.pass("Search functionality test passed");
		} 
		else 
		{
			   String screenshotname="search_validation";
				Reporterclass.screenshotMethod(driver, screenshotname);
				test.addScreenCaptureFromPath("C:\\Users\\MUNEERA\\eclipse\\java-2026-09\\demoopencart\\reports"+screenshotname+".png");
				test.fail("Search functionality failed ");
				Assert.assertEquals(act,"search failed");
			}
		  
	}
	@Test(priority=5)
	public void navigatelinks() throws IOException
	{
		driver.get(url);
		test = extent.createTest("Headers Links Navigation Test");
		hom= new homepage (driver);
		List<String> links=hom.headerlinks();
		int count=0;
		for(String link : links )
		{
			System.out.println("expected url"+link);
			driver.navigate().to(link);
			
			String act=driver.getCurrentUrl();
			System.out.println("actual url"+act);
			
			if(act.equals(link))
			{
				count++;
				System.out.println("pass");
			}
			else
			{
				System.out.println("fail");
			}
		}
		System.out.println("total links = "+links.size());
		System.out.println("successfully navigated links = "+count);
		
		if(count == links.size() && links.size()>0)
		{
			test.pass("All HeaderLinks are Navigated Successfully");	
		}
		else 
		{
			   String screenshotname="headerlinks_navigation";
				Reporterclass.screenshotMethod(driver, screenshotname);
				test.addScreenCaptureFromPath("C:\\Users\\MUNEERA\\eclipse\\java-2026-09\\demoopencart\\reports"+screenshotname+".png");
				test.fail("Some headerlinks navigation failed ");
				Assert.fail("header links navigation failed");
		}
		
	}
		@Test(priority=6)
		public void categorylinks() throws IOException
		{
			driver.get(url);
		    test = extent.createTest("Category Links Navigation Test");

		    hom = new homepage(driver);

		    List<String> links = hom.categorylinks();

		    int pass = 0, fail = 0;

		    for(String link : links)
		    {
		        driver.navigate().to(link);

		        String actualurl = driver.getCurrentUrl();

		        if(actualurl.equals(link))
		        {
		            test.pass(link + " - Navigation successful");
		            pass++;
		        }
		        else
		        {
		        	String screenshotname="catogorylinks_navigation";
					Reporterclass.screenshotMethod(driver, screenshotname);
					test.addScreenCaptureFromPath("\\Users\\MUNEERA\\eclipse\\java-2026-09\\demoopencart\\reports"+screenshotname+".png");
		            test.fail(link + " - Navigation failed");
		            fail++;
		        }
		    }

		    System.out.println("Total Passed: " + pass);
		    System.out.println("Total Failed: " + fail);

		    if(fail == 0)
		    {
		        test.pass("All category links are working");
		    }
		    else
		    {
		        Assert.fail("Some category links are not working");
		    }
		
//		@Test(priority=7)
//		public void addProductToCart() throws IOException
//		{
//		    test = extent.createTest("Add Product to Cart Without Login Test");
//
//		    driver.navigate().to("https://tutorialsninja.com/demo/");
//
//		    hom = new homepage(driver);
//
//		    String actual = hom.addProductToCart();
//
//		    if(actual.contains("The product has been added"))
//		    {
//		        test.pass("Product added to cart successfully without login");
//		    }
//		    else
//		    {
//		    	String screenshotname="catogorylinks_navigation";
//				Reporterclass.screenshotMethod(driver, screenshotname);
//				test.addScreenCaptureFromPath("\\Users\\MUNEERA\\eclipse\\java-2026-09\\demoopencart\\reports"+screenshotname+".png");
//
//		        test.fail("Product was not added to cart");
//		        Assert.fail("Add to cart functionality failed");
//		    }
//		}
//		
//		@Test(priority=8)
//		public void productdetails() throws IOException
//		{
//			test = extent.createTest(" Product Details Navigation Test");
//
//		    driver.navigate().to("https://tutorialsninja.com/demo/");
//		    hom=new homepage(driver);
//		    
//		    List<String> links = hom.productdetails();
//		     
//		    WebElement detail=hom.pdtdetailpage();
//
//		    for(String link : links)
//		    {
//		        driver.navigate().to(link);
//
//		        if(detail.isDisplayed())
//		        {
//		            test.pass("Product navigation successful: " + link);
//		        }
//		        else
//		        {
//		        	String screenshotname="ProductDetails_navigation";
//					Reporterclass.screenshotMethod(driver, screenshotname);
//					test.addScreenCaptureFromPath("\\Users\\MUNEERA\\eclipse\\java-2026-09\\demoopencart\\reports"+screenshotname+".png");
//		            test.fail("Product navigation failed: " + link);
//		            Assert.fail("Product navigation failed");
//		        }
//		    }
//		    
//		}
		
//		@Test(priority=9)
//		public void verifyProductSorting() throws IOException
//		{
//		    test = extent.createTest("Product Sorting Test");
//		    driver.navigate().to("https://demowebshop.tricentis.com/desktops");
//		    hom = new homepage(driver);
//		    hom.sorting();
//		    String actual =hom.sortdropdown.getAttribute("value");
//		    String expected = "https://demowebshop.tricentis.com/desktops?orderby=11";
//			if(actual.equals(expected))
//			{
//			  test.pass("Price High to Low sorting selected successfully");
//			}
//			else
//			{
//				String screenshotname="price_sorting";
//				Reporterclass.screenshotMethod(driver, screenshotname);
//				test.addScreenCaptureFromPath("C:\Users\MUNEERA\eclipse\java-2026-09\demoopencart\reports"+screenshotname+".png");
//				test.fail("Price sorting failed");
//				Assert.fail("Sorting verification failed");
//			}
//		}
////		
//		@Test(priority=10)
//		public void newslettersubscription() throws IOException
//		{
//			test = extent.createTest("Newsletter Subscription Test");
//			driver.get(url);
//			hom=new homepage(driver);
//			hom.newsletter("abc123@gmail.com");
//			String actual = hom.newslettermessage();
//			String expected = "Thank you for signing up! A verification email has been sent. We appreciate your interest.";
//			System.out.println(actual);
//			if(actual.equals(expected))
//			{
//			    test.pass("Newsletter subscription successful");
//			}
//			else
//			{
//			    String screenshotname="Newsletter_subscription";
//				Reporterclass.screenshotMethod(driver, screenshotname);
//				test.addScreenCaptureFromPath("C:\Users\MUNEERA\eclipse\java-2026-09\demoopencart\reports"+screenshotname+".png");
//			    test.fail("Newsletter subscription failed"+actual);
//			    Assert.fail("Newsletter subscription verification failed");
//			}
//		}
		
//		@Test(priority=11)
//		public void verifyNewsletterInvalidEmail() throws IOException
//		{
//		    test = extent.createTest("Invalid Newsletter Email Test");
//
//		    driver.get(url);
//		    hom=new homepage(driver);
//			hom.newsletter("abc123");
//			String actual = hom.newslettermessage();
//		   
//			if(actual.contains("valid email"))
//		    {
//		        test.pass("Invalid email validation displayed");
//		    }
//		    else
//		    {
//		    	String screenshotname="Invalid_Newsletter_subscription";
//				Reporterclass.screenshotMethod(driver, screenshotname);
//				test.addScreenCaptureFromPath("C:\Users\MUNEERA\eclipse\java-2026-09\demoopencart\reports"+screenshotname+".png");
//		        test.fail("Invalid email validation not displayed");
//		        Assert.fail("Invalid email validation failed");
//		    }
//		}
//		@Test(priority=12)
//		public void verifyNewsletterPlaceholder() throws IOException
//		{
//		    test = extent.createTest("Newsletter subScription Placeholder Verification Test");
//		    driver.get(url);
//		    hom = new homepage(driver);
//
//		    String actual = hom.placeholder();
//
//		    if(actual != null && !actual.isEmpty())
//		    {
//		        test.pass("Newsletter placeholder is displayed");
//		    }
//		    else
//		    {
//		    	String screenshotname="Newsletter_subscription_placeholder";
//				Reporterclass.screenshotMethod(driver, screenshotname);
//				test.addScreenCaptureFromPath("C:\Users\MUNEERA\eclipse\java-2026-09\demoopencart\reports"+screenshotname+".png");
//		        test.fail("Newsletter placeholder is missing");
//		        Assert.fail("Newsletter placeholder is missing");
//		    }
//		}
//		
//		@Test(priority=13)
//		public void verifyTricentisPageContent() throws IOException
//		{
//		    test = extent.createTest("Tricentis Page Content Verification Test");
//		    driver.get(url);
//		    hom = new homepage(driver);
//
//		    String heading = hom.tricentisHeading();
//		    String content = hom.tricentisContent();
//
//		    if(heading.equals("Tricentis") && !content.trim().equals("Tricentis"))
//		    {
//		        test.pass("Manufacturer page content is displayed");
//		    }
//		    else
//		    {
//		    	String screenshotname="TricentisContentMissing";
//				Reporterclass.screenshotMethod(driver, screenshotname);
//				test.addScreenCaptureFromPath("C:\Users\MUNEERA\eclipse\java-2026-09\demoopencart\reports"+screenshotname+".png");
//		        test.fail("Only page heading is displayed!!Content is missing.");
//		        Assert.fail("Manufacturer page content is missing");
//		    }
//		

		}}
