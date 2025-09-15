package loan.testComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.bonigarcia.wdm.WebDriverManager;
import loan.pageObjects.LoginPage;

public class BaseTest {
	public WebDriver driver;
	public LoginPage loginPage;

	@BeforeMethod(alwaysRun = true)
	public LoginPage lauchApplication() throws IOException {
		driver = initializeDriver();
		loginPage = new LoginPage(driver);
		loginPage.goTo();
		return loginPage;
	}
	
	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		driver.close();
	}
	
	public WebDriver initializeDriver() throws IOException {
		//properties class
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "//src//main//java//loan//resources//GlobalData.properties");
		prop.load(fis);
		// Kiểm tra xem có tham số browser được truyền từ Maven command không
		String browserName = System.getProperty("browser") != null 
		                        ? System.getProperty("browser") 
		                        : prop.getProperty("browser");

		if(browserName.contains("chrome")) {
			ChromeOptions options = new ChromeOptions();
			WebDriverManager.chromedriver().setup();
			 if (browserName.contains("headless")) {
		        options.addArguments("--headless=new"); // ✅ new flag for Chrome 109+
		        // trong chế độ headless: driver.manage().window().maximize(); không có tác dụng
		        options.addArguments("--window-size=1920,1080"); // ✅ Ensure full-size rendering
		        driver = new ChromeDriver(options);
		    } else {
		        driver = new ChromeDriver();
		    }
		}
		else if (browserName.equalsIgnoreCase("firefox")) {
			//firefox
			WebDriverManager.firefoxdriver().setup();
			driver=new FirefoxDriver(); 
		}
		else if (browserName.equalsIgnoreCase("edge")) {
			//Edge
			WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();
		}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		return driver;
	}
	
	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException {
        // read json to string
        String jsonContent = FileUtils.readFileToString(
        		new File(System.getProperty("user.dir") + "//src//test//java//loan//data//PurchaseOrder.json"),
        		StandardCharsets.UTF_8);

        // use Jackson Databind
        // Convert JSON string -> List<HashMap<String, String>>
        ObjectMapper mapper = new ObjectMapper();
        List<HashMap<String, String>> data = mapper.readValue(
            jsonContent,
            new TypeReference<List<HashMap<String, String>>>() {}
        );

        return data;
    }
	
	public String getScreenshot(String testCaseName, WebDriver driver) throws IOException {
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir") + "//reports//" + testCaseName +".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
	}
	
	
}
