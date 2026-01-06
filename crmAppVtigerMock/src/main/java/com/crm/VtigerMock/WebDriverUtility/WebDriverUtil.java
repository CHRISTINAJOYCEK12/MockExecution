package com.crm.VtigerMock.WebDriverUtility;

import java.awt.AWTException;
import java.awt.Robot;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.io.Files;

public class WebDriverUtil {

private Object keyEvent;
/* IMPLICIT WAIT*/
	public void waitForPageToLoad(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	
	/* EXPLICIT WAIT*/
	public void waitForElementPresent(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));
}
	

	//maximize window 
	public void MaximizeWindow(WebDriver driver) {
		driver.manage().window().maximize();
	}
	

	/* switchToNewWindow*/
	
	public String switchToNewWindow(WebDriver driver) {
	    String parentId = driver.getWindowHandle(); // stores parent window ID
	    for (String id : driver.getWindowHandles()) {
	        if (!id.equals(parentId)) {
	            driver.switchTo().window(id);// switches to child window
	            break;
	        }
	    }
	    return parentId;  // return parent window handle
	    
	    
	}
	
	/*switchBackToParentWindow*/
	public void switchBackToParentWindow(WebDriver driver, String parentId) {
	    driver.switchTo().window(parentId);
	}
	
	
	/*switchToNewTabOnUrl*/
	public void switchToNewTabOnUrl(WebDriver driver, String partialURL) {
		Set<String> set = driver.getWindowHandles();
		Iterator<String> it = set.iterator();

		while (it.hasNext()) {
			String windowID = it.next();
			driver.switchTo().window(windowID);

			String actUrl = driver.getCurrentUrl();
			if (actUrl.contains(partialURL)) {
				break;
			}
		}
	}
	/*switchToTabOnTitle*/
	public void switchToTabOnTitle(WebDriver driver, String partialTitle) {
		Set<String> set = driver.getWindowHandles();
		Iterator<String> it = set.iterator();

		while (it.hasNext()) {
			String windowID = it.next();
			driver.switchTo().window(windowID);

			String actUrl = driver.getTitle();
			if (actUrl.contains(partialTitle)) {
				break;
			}
		}
	}

	/*switchToFrameByIndex*/
	public void switchToFrame(WebDriver driver, int index) {
	}
	
	/*switchToFrameByName*/
	public void switchToFrame(WebDriver driver, String nameID) {
		driver.switchTo().frame(nameID);
	}
	
	/*switchToFrameByelement*/
	public void switchToFrame(WebDriver driver, WebElement  element) {
		driver.switchTo().frame(element);
	}
	
	
	
	/*Alert methods*/
	public void AlertAndAccept(WebDriver driver) {
		driver.switchTo().alert().accept();
	}
	
	public void AlertAndCancel(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}
	
	public void AlertGetText(WebDriver driver) {
	String text=	driver.switchTo().alert().getText();
	}
	
	public void AlertSendTetx(WebDriver driver, String text) {
		driver.switchTo().alert().sendKeys(text);
	}
	
	public void disablenotificationPopUp(WebDriver driver) {
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--disable notification");
		}
	
	public void launchBrowserinIncognito(WebDriver driver) {
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--incognito");
		}
	
	
	/*Drpodown select*/
	public void select(WebElement element, String text) {
		Select sel = new Select(element);
		sel.selectByVisibleText(text);
		
	}
	
	public void select(WebElement element, int index) {
		Select sel = new Select(element);
		sel.selectByIndex(index);
		}
	
	public void select(String value,WebElement element) {
		Select sel = new Select(element);
		sel.selectByValue(value);
	}

	public void deselect(WebElement element,String text) {
		Select sel = new Select(element);
		sel.deselectByVisibleText(text);
	}
	
	public void deselect(String Value,WebElement element) {
		Select sel = new Select(element);
		sel.deselectByValue(Value);
	}
	
	public void deselect(WebElement element, int x) {
		Select sel = new Select(element);
		sel.deselectByIndex(x);
	}
	
	public void deselect(WebElement element) {
		Select sel = new Select(element);
		sel.deselectAll();
	}
	
	public void checkSingleSelect(WebElement element ) {
		Select sel = new Select(element);
		boolean check =sel.isMultiple();
	}
	
	public void  dropdownOption(WebElement element) {
		Select sel = new Select(element);
		List<WebElement> dropdownoption=sel.getOptions();
		}
	
	public void PageScreenShot(WebDriver driver) throws IOException {
		TakesScreenshot  ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./src/main/Screenshots");
		Files.copy(src, dest);
		}
	
	public void elementScreenShot(WebDriver driver, WebElement element) throws IOException {
		File src = element.getScreenshotAs(OutputType.FILE);
		File dest = new File("./src/main/Screenshots");
		Files.copy(src, dest);
		}
	

	public void mouseMoveToElement(WebDriver driver,WebElement element) {
		Actions a = new Actions(driver);
		a.moveToElement(element);
	}
	
	
	
	public void doubleClick(WebDriver driver,WebElement element) {
		Actions a = new Actions(driver);
		a.doubleClick(element);
	}
	public void rightClick(WebDriver driver,WebElement element) {
		Actions a = new Actions(driver);
		a.contextClick(element);
	}
	
	public void clickAndHold(WebDriver driver,WebElement element) {
		Actions a = new Actions(driver);
		a.clickAndHold(element);
	}
	
	public void release(WebDriver driver,WebElement element) {
		Actions a = new Actions(driver);        
	}
	public void DragAndDrop(WebDriver driver,WebElement element,WebElement element1) {
		Actions a = new Actions(driver);
		a.dragAndDrop(element, element1);
	}
	
	public void DragAndDropBy(WebDriver driver,WebElement element, int x , int y) {
		Actions a = new Actions(driver);
		a.dragAndDropBy(element, x, y);
		
	}
	
	public void scrollToElement(WebDriver driver, WebElement Elemnet) {
		Actions a = new Actions(driver);
		a.scrollToElement(Elemnet);
	}
	public void scrollByAmount(WebDriver driver, int x, int y) {
		Actions a = new Actions(driver);
		a.scrollByAmount(x, y);
	}
	
}
