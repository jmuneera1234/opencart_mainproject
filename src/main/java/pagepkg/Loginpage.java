package pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Loginpage {
	
WebDriver driver;
WebDriverWait wait;

@FindBy(xpath="//*[@id='top-links']/ul/li[2]/a") public WebElement loginlink;
@FindBy(id="input-email") public WebElement email;
@FindBy(id="input-password") public WebElement password;
@FindBy(xpath="//input[@value='Login']")public WebElement loginbtn;

public Loginpage(WebDriver driver)
{
    this.driver=driver;
    PageFactory.initElements(driver, this);
    wait=new WebDriverWait(driver, Duration.ofSeconds(20));
}

public void logindata(String user, String pass)
{
    wait.until(ExpectedConditions.elementToBeClickable(loginlink)).click();

    wait.until(ExpectedConditions.visibilityOf(email)).sendKeys(user);

    wait.until(ExpectedConditions.visibilityOf(password)).sendKeys(pass);

    wait.until(ExpectedConditions.elementToBeClickable(loginbtn)).click();
}
	
	

}
