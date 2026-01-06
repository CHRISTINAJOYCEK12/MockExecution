package com.crm.VtigerMock.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class troubleTicketButton {

	WebDriver driver;
	
	public troubleTicketButton(WebDriver driver) {
		this .driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//img[@src='themes/softed/images/btnL3Add.gif']")
	private WebElement troubleTiketButton;

	public WebElement getTroubleTiketButton() {
		return troubleTiketButton;
	}
	
	public void troubleTiketButtonclick(WebDriver driver) {
		troubleTiketButton.click();
	}
	
}



