package testpkg;

import basepkg.baseclass;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pagepkg.Productpage;

public class Producttest extends baseclass {
	
	Productpage product;

    @BeforeMethod
    public void openProductPage() {

        driver.get(
            "https://tutorialsninja.com/demo/index.php?route=product/product&product_id=43"
        );

        product = new Productpage(driver);

    }

    @Test(priority=1)
    public void verifyProductPageTitle() {

        String actual = driver.getTitle();

        Assert.assertTrue(actual.contains("MacBook"));

    }

    @Test(priority=2)
    public void verifyProductName() {

        String actual = product.productName();

        Assert.assertEquals(actual, "MacBook");

    }

    @Test(priority=3)
    public void verifyProductImage() {

        Assert.assertTrue(
            product.productImageDisplayed()
        );

    }

    @Test(priority=4)
    public void verifyProductPrice() {

        String actual = product.productPrice();

        Assert.assertTrue(
            actual.contains("$")
        );

    }

    @Test(priority=5)
    public void verifyQuantity() {

        String actual = product.quantityValue();

        Assert.assertEquals(actual, "1");

    }

    @Test(priority=6)
    public void verifyAddToCartButton() {

        Assert.assertTrue(
            product.addtocartbtn.isDisplayed()
        );

        Assert.assertTrue(
            product.addtocartbtn.isEnabled()
        );

    }

    @Test(priority=7)
    public void verifyAddToCartFunctionality() {

        String actual = product.addToCart();

        Assert.assertTrue(
            actual.contains("Success")
        );

    }

    @Test(priority=8)
    public void verifyWishlistButton() {

        Assert.assertTrue(
            product.wishlistDisplayed()
        );

    }

    @Test(priority=9)
    public void verifyCompareButton() {

        Assert.assertTrue(
            product.compareDisplayed()
        );

    }

    @Test(priority=10)
    public void verifyProductDescription() {

        String actual = product.productDescription();

        Assert.assertFalse(
            actual.trim().isEmpty()
        );

    }

    @Test(priority=11)
    public void verifyProductBreadcrumb() {

        Assert.assertTrue(
            product.productBreadcrumb().size() > 0
        );

    }

    @Test(priority=12)
    public void verifyChangeQuantity() {

        product.enterQuantity("2");

        String actual = product.quantityValue();

        Assert.assertEquals(actual, "2");

    

}}
