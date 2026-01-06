package com.crm.VtigerMock.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class createContactPageButton {
	
	  WebDriver driver;
	
	public  createContactPageButton(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath ="//img[@title='Create Contact...']")
	 private WebElement contactBtn;

		public WebElement getContactBtn() {
		return contactBtn;
	}
	public void  contactButton() {
			contactBtn.click();
		}
	
	
	
}
