package com.crm.VtigerMock.ObjectRepository;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.VtigerMock.GenericFileUtility.ExcelUtility;
import com.crm.VtigerMock.WebDriverUtility.WebDriverUtil;

public class selectContactforTicketPage {
	
	
WebDriver driver;
	
	public selectContactforTicketPage(WebDriver driver) {
		this .driver=driver;
		PageFactory.initElements(driver, this);
	}

	
	
	@FindBy(xpath="//input[@name='search_text']")
	private WebElement searchText;
	@FindBy(xpath="//input[@name='search']")
	private WebElement searchButton;
	@FindBy(xpath="//a[@id='1']")
	private WebElement selectfirstSearcedContact;
	@FindBy(xpath= "(//input[@title='Save [Alt+S]'])[1]")
	private WebElement saveButton;
	
	
	
	
	
	public WebElement getSearchText() {
		return searchText;
	}
	public WebElement getSearchButton() {
		return searchButton;
	}
	public WebElement getSelectfirstSearcedContact() {
		return selectfirstSearcedContact;
	}
	public WebElement getSaveButton() {
		return saveButton;
	}
	
	
	public void selectContactdata(String Contactlastname) {
		searchText.sendKeys(Contactlastname);
		searchButton.click();
		selectfirstSearcedContact.click();

	}

}




