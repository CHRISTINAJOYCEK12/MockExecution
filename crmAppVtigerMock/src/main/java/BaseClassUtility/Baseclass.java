package BaseClassUtility;

import java.io.IOException;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.crm.VtigerMock.GenericFileUtility.ExcelUtility;
import com.crm.VtigerMock.GenericFileUtility.FileUtility;
import com.crm.VtigerMock.ObjectRepository.HomePage;
import com.crm.VtigerMock.ObjectRepository.LoginPage;
import com.crm.VtigerMock.WebDriverUtility.JavaUtility;
import com.crm.VtigerMock.WebDriverUtility.WebDriverUtil;

public class Baseclass {

	 public   WebDriver driver = null;

	public FileUtility fl = new FileUtility();
	public WebDriverUtil wb = new WebDriverUtil();
	public ExcelUtility el = new ExcelUtility();
	public JavaUtility jl = new JavaUtility();
	
	

	@BeforeSuite
	public void configBS() {
		System.out.println("connect to DB , Report Config");
	}

	@BeforeClass
	public void configBC() throws IOException {
		String Browser =fl.getDataFromPorperties("browser");
		
		if (Browser.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (Browser.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (Browser.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}
	}

	@BeforeMethod
	public void configBM() throws IOException {
		
	
		
		String URL = fl.getDataFromPorperties("url");
	    String Username = fl.getDataFromPorperties("username");
	    String Password = fl.getDataFromPorperties("password");

	    driver.get(URL);
	    wb.MaximizeWindow(driver);
	    wb.waitForPageToLoad(driver);
	  
	       
	    LoginPage lp = new LoginPage(driver);
	    lp.logintoApp(Username, Password);
	}
	

	@AfterMethod
	public void configAM() throws InterruptedException {
		HomePage hp =new HomePage(driver);
		wb.waitForPageToLoad(driver);
		Thread.sleep(3000);
		hp.signout(driver);
}
	

	@AfterClass
	public void configAC() {
		driver.quit();
	}
	
	

	@AfterSuite
	public void configAS() {
	System.out.println(" Close connection to DB , Report Backup");
		
	}

}
