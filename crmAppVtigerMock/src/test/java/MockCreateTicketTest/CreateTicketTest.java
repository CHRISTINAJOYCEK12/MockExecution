package MockCreateTicketTest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.crm.VtigerMock.GenericFileUtility.ExcelUtility;
import com.crm.VtigerMock.ObjectRepository.HomePage;
import com.crm.VtigerMock.ObjectRepository.createTroubleTicket;
import com.crm.VtigerMock.ObjectRepository.selectContactforTicketPage;
import com.crm.VtigerMock.ObjectRepository.selectProductforTicketPage;
import com.crm.VtigerMock.ObjectRepository.troubleTicketButton;
import com.crm.VtigerMock.WebDriverUtility.WebDriverUtil;

import BaseClassUtility.Baseclass;

public class CreateTicketTest extends Baseclass {

@Test
	public void  createTroubleTicketOneTest() throws EncryptedDocumentException, IOException{
		
		 
		HomePage hp = new HomePage(driver);	
		hp.ClickonTroubleticketlink(driver);
		
		troubleTicketButton tb = new troubleTicketButton(driver);
		tb.troubleTiketButtonclick(driver);
		
		String titletext1= el.getDataFromExcel("TroubleTicketM", 1, 0)+jl.generateRandomNumber();;
		
		String  ContactLastname= el.getDataFromExcel("ContactM", 1, 2)+ jl.generateRandomNumber();

		createTroubleTicket ct = new createTroubleTicket(driver);
		String pparentid = driver.getWindowHandle();
		
		ct.createTroubleTicketMethod(titletext1, ContactLastname);
		
		selectContactforTicketPage sct= new selectContactforTicketPage(driver);
		sct.selectContactdata(ContactLastname);
		
		WebDriverUtil wl = new WebDriverUtil();
		wl.switchBackToParentWindow(driver, pparentid);
		wb.waitForPageToLoad(driver);
		
		String prdctname =el.getDataFromExcel("ProductsM", 1, 0)+jl.generateRandomNumber();
		
		ct.createproductTroubleTicketMethod();
		selectProductforTicketPage sp= new selectProductforTicketPage(driver);
		sp.selectProduct(prdctname);
		wl.switchBackToParentWindow(driver, pparentid);
		
		sct.getSaveButton().click();	
	}
	
/*
	@Test
	public void  createTroubleTicketTwoTest() throws EncryptedDocumentException, IOException{
		
		 
		HomePage hp = new HomePage(driver);	
		hp.ClickonTroubleticketlink(driver);
		
		troubleTicketButton tb = new troubleTicketButton(driver);
		tb.troubleTiketButtonclick(driver);
		
		String titletext2= el.getDataFromExcel("TroubleTicketM", 2, 0)+jl.generateRandomNumber();;
		
		String  ContactLastname= el.getDataFromExcel("ContactM", 1, 2)+ jl.generateRandomNumber();

		createTroubleTicket ct = new createTroubleTicket(driver);
		String pparentid = driver.getWindowHandle();
		
		ct.createTroubleTicketMethod(titletext2, ContactLastname);
		
		selectContactforTicketPage sct= new selectContactforTicketPage(driver);
		sct.selectContactdata(ContactLastname);
		
		WebDriverUtil wl = new WebDriverUtil();
		wl.switchBackToParentWindow(driver, pparentid);
		wb.waitForPageToLoad(driver);
		
		
		String prdctname =el.getDataFromExcel("ProductsM", 1, 0)+jl.generateRandomNumber();
		
		ct.createproductTroubleTicketMethod();
		selectProductforTicketPage sp= new selectProductforTicketPage(driver);
		sp.selectProduct(prdctname);
		wl.switchBackToParentWindow(driver, pparentid);
		
		sct.getSaveButton().click();	
	}
*/
}
