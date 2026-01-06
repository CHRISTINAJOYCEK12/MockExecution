package com.crm.VtigerMock.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class createProductPage {
	
WebDriver driver;
	
	public  createProductPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	
	@FindBy(xpath="//input[@name='productname']")
	private WebElement productName;

	@FindBy(xpath="//select[@name='productcategory']")
	private WebElement productcategory;
	
	@FindBy(xpath="//a[text()='more currencies »']")
	private WebElement moreCurrencieslink;

	@FindBy(xpath="//input[@name='unit_price']")
	private WebElement unitPrice;
	
	@FindBy(xpath="//input[@id='qty_per_unit']")
	private WebElement quantity;
	
	@FindBy(xpath="//input[@name='qtyindemand']")
	private WebElement qtyindemand;
	
	
	@FindBy(xpath="(//input[@title='Save [Alt+S]'])[2]")
	private WebElement saveButton;

	public WebElement getProductName() {
		return productName;
	}

	public WebElement getProductcategory() {
		return productcategory;
	}

	public WebElement getUnitPrice() {
		return unitPrice;
	}


	public WebElement getMoreCurrencieslink() {
		return moreCurrencieslink;
	}

	
	public WebElement getQuantity() {
		return quantity;
	}

	public WebElement getQtyindemand() {
		return qtyindemand;
	}
	
	public WebElement getSaveButton() {
		return saveButton;
	}

	
public void createProduct(WebDriver driver, String prdctname, String PrdctCatgry, String Price, String Qty, String qtyIndmnd) {
	
	productName.sendKeys(prdctname);
	
	
	
	Select sel = new Select(productcategory);
	sel.selectByVisibleText("Hardware");
	
	unitPrice.clear();
	//moreCurrencieslink.click();
	//driver.switchTo().alert().sendKeys(Price);
	unitPrice.sendKeys(Price);
	
	quantity.clear();
	quantity.sendKeys(Qty);
	
	
	qtyindemand.clear();
	qtyindemand.sendKeys(qtyIndmnd);
	
	saveButton.click();
}
	
}


