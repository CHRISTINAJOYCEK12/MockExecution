package MocKCreateContactTest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.crm.VtigerMock.ObjectRepository.HomePage;
import com.crm.VtigerMock.ObjectRepository.LoginPage;
import com.crm.VtigerMock.ObjectRepository.createContactPage;
import com.crm.VtigerMock.ObjectRepository.createContactPageButton;
import com.crm.VtigerMock.ObjectRepository.selectContactforTicketPage;

import BaseClassUtility.Baseclass;

public class contactCreateTest extends Baseclass {
	
	@Test
	public void createContactMethodTest() throws EncryptedDocumentException, IOException {
		
		String  ContactLastname= el.getDataFromExcel("ContactM", 1, 2)+ jl.generateRandomNumber();
		String mobileNum =el.getDataFromExcel("ContactM", 1,3);
		String LeadSourcedp =el.getDataFromExcel("ContactM", 1,4);
		String Titleinfo =el.getDataFromExcel("ContactM", 1,5);
		
	//WebElement createdcontct=	driver.findElement(By.xpath("//span[text()='ContactLastname']"));
		

		HomePage hp = new HomePage(driver);
		hp.ClickonContactLink(driver);
		
	createContactPageButton cb = new createContactPageButton(driver);
	cb.contactButton();
	
	createContactPage cp = new createContactPage(driver);
	cp.createcontactdetail(driver,ContactLastname, mobileNum, LeadSourcedp, Titleinfo);

	
	}
}
