package pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Checkoutpage {
	

    WebDriver driver;

    @FindBy(id="input-payment-firstname")
    public WebElement firstname;

    @FindBy(id="input-payment-lastname")
    public WebElement lastname;

    @FindBy(id="input-payment-email")
    public WebElement email;

    @FindBy(id="input-payment-telephone")
    public WebElement telephone;

    @FindBy(id="input-payment-address-1")
    public WebElement address;

    @FindBy(id="input-payment-city")
    public WebElement city;

    @FindBy(id="input-payment-postcode")
    public WebElement postcode;

    @FindBy(id="input-payment-country")
    public WebElement country;

    @FindBy(id="input-payment-zone")
    public WebElement region;

    @FindBy(id="button-account")
    public WebElement accountcontinue;

    @FindBy(id="button-guest")
    public WebElement guestcontinue;

    @FindBy(id="button-shipping-method")
    public WebElement shippingcontinue;

    @FindBy(id="button-payment-method")
    public WebElement paymentcontinue;

    @FindBy(id="button-confirm")
    public WebElement confirmorder;

    @FindBy(css=".alert-danger")
    public WebElement warning;

    @FindBy(css="#content h1")
    public WebElement heading;

    @FindBy(name="account")
    public WebElement guestoption;

    @FindBy(name="agree")
    public WebElement agree;

    public Checkoutpage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    public String pageHeading() {

        return heading.getText();

    }

    public void selectGuestCheckout() {

        driver.findElement(
            org.openqa.selenium.By.cssSelector(
                "input[name='account'][value='guest']"
            )
        ).click();

        accountcontinue.click();

    }

    public void enterBillingDetails(
        String fname, String lname, String mail,
        String phone, String addr, String town,
        String pin) {

        firstname.sendKeys(fname);
        lastname.sendKeys(lname);
        email.sendKeys(mail);
        telephone.sendKeys(phone);
        address.sendKeys(addr);
        city.sendKeys(town);
        postcode.sendKeys(pin);

    }

    public void selectCountryAndRegion(
        String countryName, String regionName) {

        new org.openqa.selenium.support.ui.Select(country)
            .selectByVisibleText(countryName);

        WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(region));

        new org.openqa.selenium.support.ui.Select(region)
            .selectByVisibleText(regionName);

    }

    public void continueGuestCheckout() {

        guestcontinue.click();

    }

    public void continueShipping() {

        shippingcontinue.click();

    }

    public void acceptTermsAndContinuePayment() {

        WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(agree));

        if(!agree.isSelected()) {
            agree.click();
        }

        paymentcontinue.click();

    }

    public void confirmOrder() {

        WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(
            ExpectedConditions.elementToBeClickable(confirmorder)
        ).click();

    }

    public String warningMessage() {

        WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(10));

        return wait.until(
            ExpectedConditions.visibilityOf(warning)
        ).getText();

    }

}
