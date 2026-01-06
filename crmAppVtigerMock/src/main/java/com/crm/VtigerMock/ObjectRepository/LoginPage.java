package com.crm.VtigerMock.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.VtigerMock.WebDriverUtility.WebDriverUtil;


public class LoginPage extends WebDriverUtil {// Rule 1 - create a separate java class 
		
		
		
		WebDriver driver;
		
		public LoginPage(WebDriver driver) {
			this.driver=driver;
		PageFactory.initElements(driver,this);
		}
		
		
		//Rule 2 object identification
		@FindBy(name="user_name")
		private  WebElement  userEdt;
		
		@FindBy(name="user_password")
		private WebElement  userPswdEdt;
		
		@FindBy(id="submitButton")
		private WebElement  LoginButton;
		
		//encapsulation 
		
		public WebElement getUserEdt() {
			return userEdt;
		}
		public WebElement getUserPswdEdt() {
			return userPswdEdt;
		}
		public WebElement getLoginButton() {
			return LoginButton;
		}
		
		
		//businesss libraraies 
		public void logintoApp(String  Username, String Password) {
			waitForPageToLoad(driver);
			driver.manage().window().maximize();
			userEdt.sendKeys("admin");
			userPswdEdt.sendKeys("admin");
			LoginButton.click();
			
		}

		public void logintoApps(String URL, String Username, String Password) {
			waitForPageToLoad(driver);
			driver.manage().window().maximize();
			driver.get(URL);
			userEdt.sendKeys("admin");
			userPswdEdt.sendKeys("admin");
			LoginButton.click();
			
		}


}
