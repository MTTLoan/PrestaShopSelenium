package loan.pageObjects;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import loan.abstractComponents.AbstractComponent;
public class LoginPage extends AbstractComponent {
	WebDriver driver;

	public LoginPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "email")
	WebElement userEmail;
	
	@FindBy(id = "password")
	WebElement userPassword;
	
	@FindBy(css = ".btnSubmit")
	WebElement submit;
	
	@FindBy(css = "#email-error div")
	WebElement emailErrorMessage;
	
	@FindBy(css = "#password-error div")
	WebElement passwordErrorMessage;
	
	@FindBy(css = ".help-block")
	WebElement loginErrorMessage;

	public void goTo() throws IOException {
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "//src//main//java//loan//resources//GlobalData.properties");
		prop.load(fis);
		driver.get(prop.getProperty("baseUrl"));
	}
	
	public AccountPage loginApplication(String email, String pwd) {
	    userEmail.sendKeys(email);
	    userPassword.sendKeys(pwd);
	    submit.click();
	    AccountPage accountPage = new AccountPage(driver);
	    return accountPage;
	}
	
	public String getEmailErrorMessage() {
		waitForWebElementToAppear(emailErrorMessage);
		return emailErrorMessage.getText();
	}
	
	public String getPasswordErrorMessage() {
		waitForWebElementToAppear(passwordErrorMessage);
		return passwordErrorMessage.getText();
	}
	
	public String getLoginErrorMessage() {
		waitForWebElementToAppear(loginErrorMessage);
		return loginErrorMessage.getText();
	}
}
