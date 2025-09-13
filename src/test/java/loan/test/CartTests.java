package loan.test;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import loan.pageObjects.AccountPage;
import loan.pageObjects.HomePage;
import loan.pageObjects.ProductDetailPage;
import loan.pageObjects.CartPage;
import loan.testComponents.BaseTest;

public class CartTests extends BaseTest {
	
	String productName = "Pliers";
	int count = 2;
	int countUpdate = 3;
	
	@Test
    public void AddProductToCart() throws InterruptedException {
        AccountPage accountPage = loginPage.loginApplication("loan@gmail.com", "loan307204@");
        HomePage homePage = accountPage.goToHomePage();
        int cartCountBegin = homePage.getCartCount();

        // Add 1 product
        ProductDetailPage productDetailPage = homePage.goToProductDetail(productName);
        productDetailPage.addProductToCart(count);
        
        // Go to cart
        CartPage cartPage = productDetailPage.goToCartPage();
        int cartCountEnd = cartPage.getCartCount();

        // Verify
        Boolean match = cartPage.verifyProductDisplay(productName);
		Assert.assertTrue(match, "Added product to Cart");
        Assert.assertEquals(cartCountEnd, cartCountBegin + count, "Cart badge count is incorrect after adding product");
    }
	
	@Test
    public void UpdateProductQuantityInCart() {
        AccountPage accountPage = loginPage.loginApplication("loan@gmail.com", "loan307204@");
        HomePage homePage = accountPage.goToHomePage();

        // Add 1 product
        ProductDetailPage productDetailPage = homePage.goToProductDetail(productName);
        productDetailPage.addProductToCart(count);

        // Go to cart
        CartPage cartPage = productDetailPage.goToCartPage();
        Assert.assertTrue(cartPage.verifyProductDisplay(productName), "Product not found in cart after adding");
        
        //Update
        cartPage.updateQuantity(productName, countUpdate);
        Assert.assertEquals(cartPage.getToastMessage(), "Product quantity updated.");
    }
	
	@Test
    public void RemoveProductFromCart() {
        AccountPage accountPage = loginPage.loginApplication("loan@gmail.com", "loan307204@");
        HomePage homePage = accountPage.goToHomePage();

        // Add 1 product
        ProductDetailPage productDetailPage = homePage.goToProductDetail(productName);
        productDetailPage.addProductToCart(count);

        // Go to cart
        CartPage cartPage = productDetailPage.goToCartPage();
        Assert.assertTrue(cartPage.verifyProductDisplay(productName), "Product not found in cart after adding");
        
        //Remove
        cartPage.removeProduct(productName);
        Assert.assertEquals(cartPage.getToastMessage(), "Product deleted.");
    }
}
