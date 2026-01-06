package com.crm.VtigerMock.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class selectProductforTicketPage {
	
	
WebDriver driver;
	
	public selectProductforTicketPage(WebDriver driver) {
		this .driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@id='search_txt']")
	private WebElement  serachtextPrdct;
	
	@FindBy(xpath="//input[@type='button']")
	private WebElement  searchButtonPrdct;
	
	@FindBy(xpath="//a[@id='1']")
	private WebElement  selectSearchedproduct;



public void selectProduct(String productname) {
	serachtextPrdct.sendKeys(productname);
	searchButtonPrdct.click();
	selectSearchedproduct.click();

}
}
