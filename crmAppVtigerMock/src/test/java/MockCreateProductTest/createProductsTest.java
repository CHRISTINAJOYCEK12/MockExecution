package MockCreateProductTest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.crm.VtigerMock.ObjectRepository.HomePage;
import com.crm.VtigerMock.ObjectRepository.createProductPage;
import com.crm.VtigerMock.ObjectRepository.productButtonpage;

import BaseClassUtility.Baseclass;

public class createProductsTest  extends Baseclass{
	
	@Test 
	public void createProductTest() throws EncryptedDocumentException, IOException {
		
		
		String prdctname =el.getDataFromExcel("ProductsM", 1, 0)+jl.generateRandomNumber();;
		String PrdctCatgry= el.getDataFromExcel("ProductsM", 1, 1);
		System.out.println(PrdctCatgry);
		String Price=el.getDataFromExcel("ProductsM", 1, 2);
		System.out.println(Price);
		String price = Price.trim();
		price = price.replace(".0", "");
		price = price.replace(",", "");

		String Qty=el.getDataFromExcel("ProductsM", 1, 3);
		System.out.println(Qty);
		
		String qtyIndmnd= el.getDataFromExcel("ProductsM", 1, 4);
		
		HomePage hp = new HomePage(driver);	
		hp.ClickonProductlink(driver);
		
		productButtonpage pb = new productButtonpage(driver);
		pb.productButtonClick(driver);
		
		createProductPage pp = new createProductPage(driver);
		pp.createProduct(driver,prdctname,PrdctCatgry, price,Qty,qtyIndmnd);

		
	}

}
