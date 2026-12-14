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
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;


public class homepage
{
    WebDriver driver;

    // log verification 
    @FindBy(xpath="//*[@id=\"logo\"]/h1/a")
    public WebElement logo;

   @FindBy(name="search")
    public WebElement searchbox;

    @FindBy(xpath="//button[contains(@class,'btn-default')]")
    public WebElement searchbtn;

    @FindBy(xpath="//div[@id='top-links']//a")
    public List<WebElement> headerlinks;

    @FindBy(xpath="//ul[@class='nav navbar-nav']/li/a")
    public List<WebElement> categorylinks;

    @FindBy(xpath="//button[contains(@onclick,'cart.add')]")
    public List<WebElement> cartbtns;

    @FindBy(id="cart")
    public WebElement cart;

    @FindBy(css=".product-thumb .caption h4 a")
    public List<WebElement> productnames;

    @FindBy(css=".product-thumb")
    public List<WebElement> productdetails;

    @FindBy(id="input-sort")
    public WebElement sortdropdown;

    public homepage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    

	public WebElement logoverification()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	    wait.until(ExpectedConditions.visibilityOf(logo));
		return logo;
	}

public String searchbuttonclickable() {
		
		if(searchbtn.isDisplayed()&& searchbtn.isEnabled())
		{
			return "Clickable";
		}
		else
		{
			return "Not clickable";
		}
}


    public void searchproducts() {
        searchbox.clear();
        searchbox.sendKeys("iPhone");
        searchbtn.click();
    }

    

    public List<String> headerlinks() {

        List<String> links = new ArrayList<String>();

        for(WebElement element : headerlinks) {
            String link = element.getAttribute("href");

            if(link != null && !link.isEmpty()) {
                links.add(link);
            }
        }

        return links;
    }

    public List<String> categorylinks() {

        List<String> links = new ArrayList<String>();

        for(WebElement element : categorylinks) {
            String link = element.getAttribute("href");

            if(link != null && !link.isEmpty()) {
                links.add(link);
            }
        }

        return links;
    }

    public String addProductToCart() {

        cartbtns.get(0).click();

        WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement notification = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".alert-success")
            )
        );

        return notification.getText();
    }

    public List<String> productdetails() {

        List<String> products = new ArrayList<String>();

        for(WebElement element : productnames) {
            products.add(element.getText());
        }

        return products;
    }

    public void sorting() {

        Select ob = new Select(sortdropdown);

        ob.selectByVisibleText("Price (High - Low)");

    




	



	
	}
}
