package pagepkg;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Productpage {
	
	 WebDriver driver;

	    @FindBy(css="#content h1")
	    public WebElement productname;

	    @FindBy(css=".thumbnails img")
	    public List<WebElement> productimages;

	    @FindBy(css="#content .price")
	    public WebElement productprice;

	    @FindBy(id="input-quantity")
	    public WebElement quantity;

	    @FindBy(id="button-cart")
	    public WebElement addtocartbtn;

	    @FindBy(id="button-wishlist")
	    public WebElement wishlistbtn;

	    @FindBy(id="button-compare")
	    public WebElement comparebtn;

	    @FindBy(id="tab-description")
	    public WebElement description;

	    @FindBy(css=".alert-success")
	    public WebElement notification;

	    @FindBy(css="#content .breadcrumb")
	    public WebElement breadcrumb;

	    public Productpage(WebDriver driver) {

	        this.driver = driver;
	        PageFactory.initElements(driver, this);

	    }

	    public String productName() {

	        return productname.getText();

	    }

	    public boolean productImageDisplayed() {

	        return productimages.size() > 0
	                && productimages.get(0).isDisplayed();

	    }

	    public String productPrice() {

	        return productprice.getText();

	    }

	    public String quantityValue() {

	        return quantity.getAttribute("value");

	    }

	    public void enterQuantity(String qty) {

	        quantity.clear();
	        quantity.sendKeys(qty);

	    }

	    public String addToCart() {

	        addtocartbtn.click();

	        WebDriverWait wait =
	            new WebDriverWait(driver, Duration.ofSeconds(10));

	        return wait.until(
	            ExpectedConditions.visibilityOf(notification)
	        ).getText();

	    }

	    public boolean wishlistDisplayed() {

	        return wishlistbtn.isDisplayed();

	    }

	    public boolean compareDisplayed() {

	        return comparebtn.isDisplayed();

	    }

	    public String productDescription() {

	        return description.getText();

	    }

	    public List<String> productBreadcrumb() {

	        List<String> names = new ArrayList<String>();

	        List<WebElement> links =
	            breadcrumb.findElements(By.tagName("a"));

	        for(WebElement element : links) {

	            names.add(element.getText());

	        }

	        return names;

	    }

}
