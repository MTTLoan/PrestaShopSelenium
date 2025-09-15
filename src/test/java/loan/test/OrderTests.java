package loan.test;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import loan.pageObjects.AccountPage;
import loan.pageObjects.CartPage;
import loan.pageObjects.CheckoutPage;
import loan.pageObjects.HomePage;
import loan.pageObjects.InvoicesPage;
import loan.pageObjects.ProductDetailPage;
import loan.testComponents.BaseTest;
import loan.testComponents.Retry;

public class OrderTests extends BaseTest{
	// Map lưu email -> invoiceId
	private static Map<String, String> invoiceMap = new HashMap<>();
	
    @Test(dataProvider = "getData", retryAnalyzer = Retry.class)
    public void AddProductToCart(HashMap<String, String> input) throws InterruptedException {
        AccountPage accountPage = loginPage.loginApplication(input.get("email"), input.get("password"));
        String header = accountPage.getAccountHeader();
        Assert.assertTrue(header.contains("My account") || header.contains("account"),
                "Không vào trang Account. Thực tế: " + header);

        HomePage homePage = accountPage.goToHomePage();

        // Add product
        ProductDetailPage productDetailPage = homePage.goToProductDetail(input.get("product"));
        productDetailPage.addProductToCart(Integer.parseInt(input.get("count")));

        // Go to cart
        CartPage cartPage = productDetailPage.goToCartPage();
        Assert.assertTrue(cartPage.verifyProductDisplay(input.get("product")), "Product not in cart");

        // Go to checkout
        CheckoutPage checkoutPage = cartPage.goToCheckoutPage();
        checkoutPage.fillCheckoutForm(
                input.get("street"),
                input.get("city"),
                input.get("state"),
                input.get("country"),
                input.get("postalCode")
        );

        checkoutPage.choicePaymentMethod();
        Assert.assertTrue(checkoutPage.getAlertSuccess().contains("Payment was successful"),
                "Thanh toán thất bại!");

        // Lưu invoiceId theo email
        String invoiceId = checkoutPage.getInvoiceId();
        invoiceMap.put(input.get("email"), invoiceId);
        System.out.println("Email: " + input.get("email") + " -> Invoice ID: " + invoiceId);
    }

    @Test(dependsOnMethods = {"AddProductToCart"}, dataProvider = "getData")
    public void VerifyOrderInHistory(HashMap<String, String> input) {
        AccountPage accountPage = loginPage.loginApplication(input.get("email"), input.get("password"));
        String header = accountPage.getAccountHeader();
        Assert.assertTrue(header.contains("My account") || header.contains("account"),
                "Không vào trang Account. Thực tế: " + header);

        // Lấy invoiceId tương ứng email
        String invoiceId = invoiceMap.get(input.get("email"));
        Assert.assertNotNull(invoiceId, "Không tìm thấy invoiceId cho email: " + input.get("email"));

        // Go to order history
        InvoicesPage invoicesPage = accountPage.goToInvoicesPage();
        boolean found = invoicesPage.verifyInvoiceDisplay(invoiceId);

        Assert.assertTrue(found, "Invoice ID " + invoiceId + " không có trong Order History cho email " + input.get("email"));
    }
    
    @DataProvider
	public Object[][] getData() throws IOException {
		List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir") + "//src//test//java//loan//data//PurchaseOrder.json");
		return new Object[][] {
			{data.get(0)},
			{data.get(1)}
		};
    }
}