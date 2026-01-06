package com.crm.VtigerMock.ObjectRepository;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.VtigerMock.GenericFileUtility.ExcelUtility;
import com.crm.VtigerMock.WebDriverUtility.WebDriverUtil;

public class createTroubleTicket {
	
WebDriver driver;
	
	public createTroubleTicket(WebDriver driver) {
		this .driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//textarea[@name='ticket_title']")
	private WebElement titleTextArea;
	
	@FindBy(xpath="(//img[@src='themes/softed/images/select.gif'])[1]")
	private WebElement selectContactButton;
	
	@FindBy(xpath="(//img[@src='themes/softed/images/select.gif'])[2]")
	private WebElement selectProductButton;
	
	@FindBy(xpath="(//input[@title='Save [Alt+S]'])[1]")
	private WebElement saveButton;
	
	

public String  createTroubleTicketMethod(String titletext, String ContactLastname)  {
	
	titleTextArea.sendKeys(titletext);
	selectContactButton.click();
	
	WebDriverUtil wl = new WebDriverUtil();
	String parentid = wl.switchToNewWindow(driver);
return 	parentid;
}

public String  createproductTroubleTicketMethod( )  {
	selectProductButton.click();
	WebDriverUtil wl = new WebDriverUtil();
	String productparentid = wl.switchToNewWindow(driver);
return 	productparentid;
}



}
