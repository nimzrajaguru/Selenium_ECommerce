package tests;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import utilities.ExtentManager;

public class BaseTest {

	public WebDriver driver;
	public Properties prop;
	public ExtentReports extent;
	public ExtentTest test;
	
	@BeforeClass
	public void loadConfig() throws IOException {
		
		prop = new Properties();
		FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
		prop.load(fis);
	}
	
	@BeforeMethod
	@Parameters("browser")
	public void setUp(@Optional("chrome") String browser) {
		
		if(browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if(browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else if(browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(prop.getProperty("url"));
		
		extent = ExtentManager.getInstance();
		
	}
	
	@AfterMethod
	public void tearDown(ITestResult result) {
		
		test = extent.createTest(result.getMethod().getMethodName());
		
		if(result.getStatus()==ITestResult.FAILURE) {
			String screenshotPath = takeScreenshot(result.getMethod().getMethodName());
			test.fail(result.getThrowable()).addScreenCaptureFromPath(screenshotPath);
			
		} else if (result.getStatus()== ITestResult.SUCCESS) {
			test.pass("Test passed successfully");
			
		} else if (result.getStatus()==ITestResult.SKIP) {
			test.skip("Test skipped");
		}
		
		
		
		driver.quit();
	}
	
	
	public String takeScreenshot(String testName) {
		
		File screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String path = "test-output/screenshots/" + testName + ".png";
		File destination = new File(path);
		
		try {
			Files.createDirectories(destination.getParentFile().toPath());
			Files.copy(screenshot.toPath(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING);
			
		}catch(IOException e) {
			e.printStackTrace();
		}
		
		
		return path;
	}
	
	
	@AfterSuite
	public void flushReport() {
		if(extent != null) {
			extent.flush();
		}
	}
	
}
