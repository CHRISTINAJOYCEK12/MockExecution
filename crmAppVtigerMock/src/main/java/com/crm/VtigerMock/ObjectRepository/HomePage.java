package com.crm.VtigerMock.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;
	 public  HomePage(WebDriver driver) {
		  this.driver= driver;
		  PageFactory.initElements(driver, this);
	 }
	
	


@FindBy(xpath="//a[@href='index.php?module=Contacts&action=index']")
private WebElement  ContactLink;

@FindBy(xpath="//a[@href='index.php?module=Products&action=index']")
		 private WebElement  clickonproductLink;


 @FindBy(xpath="//a[@href='index.php?module=HelpDesk&action=index']")
private WebElement Troubleticketlink;

@FindBy(xpath ="//IMG[@src='themes/softed/images/user.PNG']")
private  WebElement signoutImage ;

@FindBy(linkText ="Sign Out")
private  WebElement signoutlink ;




public WebElement getContactLink() {
	return ContactLink;
}

public WebElement getclickonproductLink() {
		return clickonproductLink;
	 }
	 
public WebElement getTrouble_ticket() {
	return Troubleticketlink;
}


public WebElement signoutImage() {
	return signoutImage;
}

public WebElement signoutlink() {
		return signoutlink;
	 }



public void signout(	WebDriver driver) throws InterruptedException {
	 Actions a = new Actions(driver);
	 a.moveToElement(signoutImage).perform();
	a.moveToElement(signoutlink).perform();
	
}

public void  ClickonContactLink(WebDriver driver) {
	 ContactLink.click();
}

public void  ClickonProductlink(WebDriver driver){
	clickonproductLink.click();	
}


public void  ClickonTroubleticketlink(WebDriver driver){
	Troubleticketlink.click();	
}

}

	
