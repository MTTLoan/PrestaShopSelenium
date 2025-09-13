package loan.test;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import loan.pageObjects.AccountPage;
import loan.pageObjects.HomePage;
import loan.pageObjects.ProductDetailPage;
import loan.testComponents.BaseTest;

public class ProductTests extends BaseTest{
	String productName = "Combination Pliers";
	String keyword = "Pliers";
	
	@Test
	public void ProductListingLoads() {
		AccountPage accountPage = loginPage.loginApplication("loan@gmail.com", "Loan307204@");
		HomePage homePage = accountPage.goToHomePage();
		List<WebElement> products = homePage.getProducts();
		Assert.assertTrue(products.size() > 0, "No products were loaded on product listing page");
	}
	
	@Test
    public void ViewProductDetails() {
		AccountPage accountPage = loginPage.loginApplication("loan@gmail.com", "Loan307204@");
		HomePage homePage = accountPage.goToHomePage();
		ProductDetailPage productDetailPage = homePage.goToProductDetail(productName);
		Assert.assertEquals(productDetailPage.getProductName(), productName);
	}
	
	@Test
	public void ProductSearchKeywordMatch() {
        AccountPage accountPage = loginPage.loginApplication("loan@gmail.com", "Loan307204@");
        HomePage homePage = accountPage.goToHomePage();

        List<WebElement> results = homePage.searchProduct(keyword);

        Assert.assertTrue(results.size() > 0, "No products returned for keyword: " + keyword);
        Assert.assertTrue(results.stream().allMatch(name -> name.getText().toLowerCase().contains(keyword.toLowerCase())),
                "Some results do not match the keyword: " + keyword);
    }

}
