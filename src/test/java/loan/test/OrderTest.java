package loan.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import loan.pageObjects.AccountPage;
import loan.pageObjects.CartPage;
import loan.pageObjects.CheckoutPage;
import loan.pageObjects.HomePage;
import loan.pageObjects.InvoicesPage;
import loan.pageObjects.ProductDetailPage;
import loan.testComponents.BaseTest;

public class OrderTest extends BaseTest{
	String productName = "Pliers";
	int count = 2;
	int countUpdate = 3;
	String invoiceId;
	
	@Test
    public void AddProductToCart() throws InterruptedException {
        AccountPage accountPage = loginPage.loginApplication("loan1@gmail.com", "Loan307204@");
        String header = accountPage.getAccountHeader();
        Assert.assertTrue(header.contains("My account") || header.contains("account"),
                "Không vào trang Account. Thực tế: " + header);
        HomePage homePage = accountPage.goToHomePage();

        // Add 1 product
        ProductDetailPage productDetailPage = homePage.goToProductDetail(productName);
        productDetailPage.addProductToCart(count);
        
        // Go to cart
        CartPage cartPage = productDetailPage.goToCartPage();
        Assert.assertTrue(cartPage.verifyProductDisplay(productName), "Product not in cart");

        // Go to checkout
        CheckoutPage checkoutPage = cartPage.goToCheckoutPage();
        checkoutPage.fillCheckoutForm("123 Main St", "Brooklyn", "New York", "America", "700000");
        checkoutPage.choicePaymentMethod();
        Assert.assertTrue(checkoutPage.getAlertSuccess().contains("Payment was successful"));
        invoiceId = checkoutPage.getInvoiceId();
        System.out.println(invoiceId);
    }
	
	@Test(dependsOnMethods = {"AddProductToCart"})
    public void VerifyOrderInHistory() {
		AccountPage accountPage = loginPage.loginApplication("loan1@gmail.com", "Loan307204@");
        String header = accountPage.getAccountHeader();
        Assert.assertTrue(header.contains("My account") || header.contains("account"),
                "Không vào trang Account. Thực tế: " + header);

        // Go to order history (Invoices page)
        InvoicesPage invoicesPage = accountPage.goToInvoicesPage();
        boolean found = invoicesPage.verifyInvoiceDisplay(invoiceId);

        Assert.assertTrue(found, "Invoice ID " + invoiceId + " không có trong Order History");
    }
}
