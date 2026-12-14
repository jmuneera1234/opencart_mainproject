package pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Registerpage {
    WebDriver driver;

    @FindBy(id="input-firstname")
    public WebElement firstname;

    @FindBy(id="input-lastname")
    public WebElement lastname;

    @FindBy(id="input-email")
    public WebElement email;

    @FindBy(id="input-telephone")
    public WebElement telephone;

    @FindBy(id="input-password")
    public WebElement password;

    @FindBy(id="input-confirm")
    public WebElement confirmpassword;

    @FindBy(name="newsletter")
    public WebElement newsletter;

    @FindBy(name="agree")
    public WebElement agree;

    @FindBy(xpath="//input[@value='Continue']")
    public WebElement continuebtn;

    @FindBy(css=".alert-danger")
    public WebElement warning;

    @FindBy(css="#content h1")
    public WebElement heading;

    public Registerpage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    public String pageHeading() {

        return heading.getText();

    }

    public void enterFirstname(String fname) {

        firstname.sendKeys(fname);

    }

    public void enterLastname(String lname) {

        lastname.sendKeys(lname);

    }

    public void enterEmail(String mail) {

        email.sendKeys(mail);

    }

    public void enterTelephone(String phone) {

        telephone.sendKeys(phone);

    }

    public void enterPassword(String pwd) {

        password.sendKeys(pwd);

    }

    public void enterConfirmPassword(String pwd) {

        confirmpassword.sendKeys(pwd);

    }

    public void selectNewsletter() {

        if(!newsletter.isSelected()) {
            newsletter.click();
        }

    }

    public void selectPrivacyPolicy() {

        if(!agree.isSelected()) {
            agree.click();
        }

    }

    public void clickContinue() {

        continuebtn.click();

    }

    public String warningMessage() {

        WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(10));

        return wait.until(
            ExpectedConditions.visibilityOf(warning)
        ).getText();

    }

    public void registerAccount(String fname, String lname,
            String mail, String phone, String pwd) {

        firstname.sendKeys(fname);
        lastname.sendKeys(lname);
        email.sendKeys(mail);
        telephone.sendKeys(phone);
        password.sendKeys(pwd);
        confirmpassword.sendKeys(pwd);

        selectPrivacyPolicy();

        continuebtn.click();

    }

}


