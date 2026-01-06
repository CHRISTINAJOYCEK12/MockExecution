package com.crm.VtigerMock.ObjectRepository;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.VtigerMock.GenericFileUtility.ExcelUtility;
import com.crm.VtigerMock.WebDriverUtility.JavaUtility;

public class createContactPage {
	
	
public 	WebDriver driver;
	public createContactPage(WebDriver driver ) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	

@FindBy(xpath ="//input[@name='lastname']")
private WebElement LastnameEdt;

@FindBy(xpath ="//input[@name='mobile']")
private WebElement mobile;


@FindBy(xpath ="//select[@name='leadsource']")
private WebElement leadSource;

@FindBy(xpath="//input[@name='title']")
private WebElement title;
 
@FindBy(xpath="(//input[@title='Save [Alt+S]'])[1]")
private WebElement SaveBtn;



public WebElement getLastnameEdt() {
	return LastnameEdt;
}
public WebElement getMobile() {
	return mobile;
}
public WebElement getLeadSource() {
	return leadSource;
}
public WebElement getTitle() {
	return title;
}
public WebElement getSaveBtn() {
	return SaveBtn;
}




public void   createcontactdetail( WebDriver driver, String contactname, String mobileNumbr, String leadSourcer, String titleinform)
{
	LastnameEdt.sendKeys(contactname);
	mobile.sendKeys(mobileNumbr);
	leadSource.sendKeys(leadSourcer);
	title.sendKeys(titleinform);
	SaveBtn.click();

	
	}
}


	
