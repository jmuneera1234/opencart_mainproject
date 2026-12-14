package testpkg;

import basepkg.baseclass;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pagepkg.Checkoutpage;

public class Checkouttest extends baseclass {
	
	  Checkoutpage check;

	    @BeforeMethod
	    public void setupCheckout() {

	        // Open MacBook product page
	        driver.get(
	            "https://tutorialsninja.com/demo/index.php?route=product/product&product_id=43"
	        );

	        // Add product to cart
	        driver.findElement(By.id("button-cart")).click();

	        WebDriverWait wait =
	            new WebDriverWait(driver, Duration.ofSeconds(10));

	        wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                By.cssSelector(".alert-success")
	            )
	        );

	        // Open checkout page
	        driver.get(
	            "https://tutorialsninja.com/demo/index.php?route=checkout/checkout"
	        );

	        check = new Checkoutpage(driver);

	    }

	    @Test(priority=1)
	    public void verifyCheckoutPageTitle() {
	    	  driver.get(
	  	            "https://tutorialsninja.com/demo/index.php?route=checkout/checkout"
	  	        );
	        String actual = driver.getTitle();

	        Assert.assertTrue(actual.contains("Checkout"));

	    }

	    @Test(priority=2)
	    public void verifyGuestCheckoutOption() {
	    	  driver.get(
	  	            "https://tutorialsninja.com/demo/index.php?route=checkout/checkout"
	  	        );
	        Assert.assertTrue(
	            driver.findElement(
	                By.cssSelector(
	                    "input[name='account'][value='guest']"
	                )
	            ).isDisplayed()
	        );

	    }

	    @Test(priority=3)
	    public void verifyGuestCheckoutBillingDetails() {
	    	  driver.get(
	  	            "https://tutorialsninja.com/demo/index.php?route=checkout/checkout"
	  	        );
	        check.selectGuestCheckout();

	        Assert.assertTrue(check.firstname.isDisplayed());
	        Assert.assertTrue(check.lastname.isDisplayed());
	        Assert.assertTrue(check.email.isDisplayed());
	        Assert.assertTrue(check.telephone.isDisplayed());
	        Assert.assertTrue(check.address.isDisplayed());
	        Assert.assertTrue(check.city.isDisplayed());
	        Assert.assertTrue(check.postcode.isDisplayed());

	    }

	    @Test(priority=4)
	    public void verifyBillingDetailsAndContinue() {
	    	  driver.get(
	  	            "https://tutorialsninja.com/demo/index.php?route=checkout/checkout"
	  	        );
	        check.selectGuestCheckout();

	        check.enterBillingDetails(
	            "Muneera",
	            "J",
	            "muneera@example.com",
	            "9876543210",
	            "Kochi",
	            "Kochi",
	            "682001"
	        );

	        check.selectCountryAndRegion("India", "Kerala");

	        check.continueGuestCheckout();

	        WebDriverWait wait =
	            new WebDriverWait(driver, Duration.ofSeconds(10));

	        wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                By.id("button-shipping-method")
	            )
	        );

	        Assert.assertTrue(
	            driver.findElement(By.id("button-shipping-method"))
	                  .isDisplayed()
	        );

	    }
	    
	    @Test(priority=5)
	    public void verifyCompleteCheckout() {
	    	  driver.get(
	  	            "https://tutorialsninja.com/demo/index.php?route=checkout/checkout"
	  	        );
	        // Select Guest Checkout
	        check.selectGuestCheckout();

	        // Enter billing details
	        check.enterBillingDetails(
	            "Muneera",
	            "J",
	            "muneera@example.com",
	            "9876543210",
	            "Kochi",
	            "Kochi",
	            "682001"
	        );

	        // Select Country and Region
	        check.selectCountryAndRegion("India", "Kerala");

	        // Continue billing details
	        check.continueGuestCheckout();

	        WebDriverWait wait =
	            new WebDriverWait(driver, Duration.ofSeconds(10));

	        // Continue shipping method
	        wait.until(
	            ExpectedConditions.elementToBeClickable(
	                By.id("button-shipping-method")
	            )
	        );

	        check.continueShipping();

	        // Accept terms and continue payment
	        check.acceptTermsAndContinuePayment();

	        // Confirm order
	        wait.until(
	            ExpectedConditions.elementToBeClickable(
	                By.id("button-confirm")
	            )
	        );

	        check.confirmOrder();

	        wait.until(
	            ExpectedConditions.urlContains("route=checkout/success")
	        );

	        Assert.assertTrue(
	            driver.getCurrentUrl().contains("route=checkout/success")
	        );


}}
