package testpkg;

import basepkg.baseclass;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pagepkg.Categorypage;

public class Categorytest extends baseclass{
	
	 Categorypage cat;

	    @BeforeMethod
	    public void openCategoryPage() {

	        driver.get(
	            "https://tutorialsninja.com/demo/index.php?route=product/category&path=20"
	        );

	        cat = new Categorypage(driver);

	    }

	    @Test(priority=1)
	    public void verifyCategoryPageTitle() {

	        String actual = driver.getTitle();

	        Assert.assertTrue(actual.contains("Desktops"));

	    }

	    @Test(priority=2)
	    public void verifyCategoryHeading() {

	        String actual = cat.categoryHeading();

	        Assert.assertEquals(actual, "Desktops");

	    }

	    @Test(priority=3)
	    public void verifyBreadcrumb() {

	        String actual = cat.breadcrumb.getText();

	        Assert.assertTrue(actual.contains("Desktops"));

	    }

	    @Test(priority=4)
	    public void verifyProductList() {

	        Assert.assertTrue(cat.productDisplayed());

	    }

	    @Test(priority=5)
	    public void verifyProductNames() {

	        Assert.assertTrue(
	            cat.productNames().size() > 0
	        );

	    }

	    @Test(priority=6)
	    public void verifyProductImages() {

	        Assert.assertTrue(
	            cat.productImagesDisplayed()
	        );

	    }

	    @Test(priority=7)
	    public void verifySortDropdown() {

	        Assert.assertTrue(
	            cat.sortdropdown.isDisplayed()
	        );

	        Assert.assertTrue(
	            cat.sortdropdown.isEnabled()
	        );

	    }

	    @Test(priority=8)
	    public void verifySorting() {

	        cat.sorting();

	        String actual = cat.selectedSortOption();

	        Assert.assertEquals(
	            actual, "Price (High > Low)"
	        );

	    }

	    @Test(priority=9)
	    public void verifyLimitDropdown() {

	        Assert.assertTrue(
	            cat.limitdropdown.isDisplayed()
	        );

	    }

	    @Test(priority=10)
	    public void verifyListView() {

	        Assert.assertTrue(
	            cat.listViewDisplayed()
	        );

	    }

	    @Test(priority=11)
	    public void verifyGridView() {

	        Assert.assertTrue(
	            cat.gridViewDisplayed()
	        );

	    }

	    @Test(priority=12)
	    public void verifyAddToCart() {

	        String actual = cat.addProductToCart();

	        Assert.assertTrue(
	            actual.contains("Success")
	        );

	    }


}
