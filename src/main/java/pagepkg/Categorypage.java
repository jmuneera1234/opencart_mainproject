package pagepkg;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Categorypage {

	 WebDriver driver;

	    @FindBy(css="#content h2")
	    public WebElement categoryheading;

	    @FindBy(css=".breadcrumb")
	    public WebElement breadcrumb;

	    @FindBy(css=".product-thumb")
	    public List<WebElement> productlist;

	    @FindBy(css=".product-thumb .caption h4 a")
	    public List<WebElement> productnames;

	    @FindBy(css=".product-thumb .image img")
	    public List<WebElement> productimages;

	    @FindBy(id="input-sort")
	    public WebElement sortdropdown;

	    @FindBy(id="input-limit")
	    public WebElement limitdropdown;

	    @FindBy(id="list-view")
	    public WebElement listview;

	    @FindBy(id="grid-view")
	    public WebElement gridview;

	    @FindBy(css="#content .category-list a")
	    public List<WebElement> subcategorylinks;

	    @FindBy(css=".product-thumb button[onclick*='cart.add']")
	    public List<WebElement> addtocartbtns;

	    @FindBy(css=".alert-success")
	    public WebElement notification;

	    public Categorypage(WebDriver driver) {

	        this.driver = driver;
	        PageFactory.initElements(driver, this);

	    }

	    public String categoryHeading() {

	        return categoryheading.getText();

	    }

	    public List<String> productNames() {

	        List<String> names = new ArrayList<String>();

	        for(WebElement element : productnames) {

	            names.add(element.getText());

	        }

	        return names;

	    }

	    public boolean productDisplayed() {

	        return productlist.size() > 0;

	    }

	    public boolean productImagesDisplayed() {

	        return productimages.size() > 0
	                && productimages.get(0).isDisplayed();

	    }

	    public void sorting() {

	        Select ob = new Select(sortdropdown);

	        ob.selectByVisibleText("Price (High > Low)");

	    }

	    public void changeLimit() {

	        Select ob = new Select(limitdropdown);

	        ob.selectByVisibleText("25");

	    }

	    public String selectedSortOption() {

	        Select ob = new Select(sortdropdown);

	        return ob.getFirstSelectedOption().getText();

	    }

	    public boolean listViewDisplayed() {

	        return listview.isDisplayed();

	    }

	    public boolean gridViewDisplayed() {

	        return gridview.isDisplayed();

	    }

	    public List<String> subcategoryLinks() {

	        List<String> links = new ArrayList<String>();

	        for(WebElement element : subcategorylinks) {

	            String link = element.getAttribute("href");

	            if(link != null && !link.isEmpty()) {

	                links.add(link);

	            }

	        }

	        return links;

	    }

	    public String addProductToCart() {

	        addtocartbtns.get(0).click();

	        org.openqa.selenium.support.ui.WebDriverWait wait =
	            new org.openqa.selenium.support.ui.WebDriverWait(
	                driver,
	                java.time.Duration.ofSeconds(10)
	            );

	        return wait.until(
	            org.openqa.selenium.support.ui.ExpectedConditions
	            .visibilityOfElementLocated(
	                org.openqa.selenium.By.cssSelector(".alert-success")
	            )
	        ).getText();

	    }

}
