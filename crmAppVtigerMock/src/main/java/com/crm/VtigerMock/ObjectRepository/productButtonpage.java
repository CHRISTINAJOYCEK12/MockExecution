package com.crm.VtigerMock.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class productButtonpage {
	
	WebDriver driver;
	
	public  productButtonpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//img[@title='Create Product...']")
	private	WebElement productButton ;

	public WebElement getProductButton() {
		return productButton;
	}
	
public void productButtonClick(WebDriver driver) {
	productButton.click();
}

	

}
