package testpkg;

import basepkg.baseclass;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pagepkg.Registerpage;

public class Registertest extends baseclass {

    Registerpage reg;

    @BeforeMethod
    public void openRegisterPage() {

        driver.get(
            "https://tutorialsninja.com/demo/index.php?route=account/register"
        );

        reg = new Registerpage(driver);

    }

    @Test(priority=1)
    public void verifyRegisterPageTitle() {

        String actual = driver.getTitle();

        String expected = "Register Account";

        Assert.assertEquals(actual, expected);

    }

    @Test(priority=2)
    public void verifyRegisterHeading() {

        String actual = reg.pageHeading();

        Assert.assertEquals(actual, "Register Account");

    }

    @Test(priority=3)
    public void verifyFirstNameField() {

        Assert.assertTrue(reg.firstname.isDisplayed());

    }

    @Test(priority=4)
    public void verifyLastNameField() {

        Assert.assertTrue(reg.lastname.isDisplayed());

    }

    @Test(priority=5)
    public void verifyEmailField() {

        Assert.assertTrue(reg.email.isDisplayed());

    }

    @Test(priority=6)
    public void verifyTelephoneField() {

        Assert.assertTrue(reg.telephone.isDisplayed());

    }

    @Test(priority=7)
    public void verifyPasswordField() {

        Assert.assertTrue(reg.password.isDisplayed());

    }

    @Test(priority=8)
    public void verifyConfirmPasswordField() {

        Assert.assertTrue(reg.confirmpassword.isDisplayed());

    }

    @Test(priority=9)
    public void verifyContinueButton() {

        Assert.assertTrue(reg.continuebtn.isDisplayed());

        Assert.assertTrue(reg.continuebtn.isEnabled());

    }

    @Test(priority=10)
    public void verifyEmptyRegistration() {

        reg.clickContinue();

        String actual = reg.warningMessage();

        Assert.assertTrue(
            actual.contains("Warning")
        );

    }

    @Test(priority=11)
    public void verifyPasswordMismatch() {

        reg.enterFirstname("Muneera");
        reg.enterLastname("J");
        reg.enterEmail("muneera123@example.com");
        reg.enterTelephone("9876543210");
        reg.enterPassword("Test@123");
        reg.enterConfirmPassword("Test@456");

        reg.selectPrivacyPolicy();

        reg.clickContinue();

        String actual = reg.warningMessage();

        Assert.assertTrue(
            actual.contains("confirmation")
        );

    }

    @Test(priority=12)
    public void verifySuccessfulRegistration() {

        String uniqueEmail =
            "muneera" + System.currentTimeMillis() + "@example.com";

        reg.registerAccount(
            "Muneera",
            "J",
            uniqueEmail,
            "9876543210",
            "Test@123"
        );

        Assert.assertTrue(
            driver.getCurrentUrl().contains("route=account/success")
        );

    }

	
	 

}
