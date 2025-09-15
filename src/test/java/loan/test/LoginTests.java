package loan.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import loan.pageObjects.AccountPage;
import loan.pageObjects.HomePage;
import loan.testComponents.BaseTest;

public class LoginTests extends BaseTest{
	@Test
	public void LoginSuccess() {
		AccountPage accountPage = loginPage.loginApplication("loan1@gmail.com", "Loan307204@");
        String header = accountPage.getAccountHeader();
        Assert.assertTrue(header.contains("My account") || header.contains("account"),
                "Không vào trang Account. Thực tế: " + header);
	}
	
	@Test(groups = {"ErrorHandling"})
	public void LoginErrorWithEmailNull() {
		loginPage.loginApplication("", "Loan307204@");
		String emailErrorMessage = loginPage.getEmailErrorMessage();
		Assert.assertEquals(emailErrorMessage, "Email is required");
	}
	
	@Test(groups = {"ErrorHandling"})
	public void LoginErrorWithPasswordNull() {
		loginPage.loginApplication("loannnn@gmail.com", "");
		String passwordErrorMessage = loginPage.getPasswordErrorMessage();
		Assert.assertEquals(passwordErrorMessage, "Password is required");
	}
	
	@Test(groups = {"ErrorHandling"})
	public void LoginIncorrect() {
		loginPage.loginApplication("loannnn@gmail.com", "Loan307204@");
		String passwordErrorMessage = loginPage.getLoginErrorMessage();
		Assert.assertEquals(passwordErrorMessage, "Invalid email or password");
	}
	
}
