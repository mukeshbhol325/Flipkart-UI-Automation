package com.ReusableFunctions;

import java.io.File;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.BaseClass.Library;



public class SeleniumReusable extends Library{

	WebDriver driver;
	Actions act;
	public SeleniumReusable(WebDriver driver) {
		this.driver=driver;
	}
	//Enters the Text 
	public void EnterValue(WebElement element,String Text) {
		
		try {
			element.sendKeys(Text);
			logger.info("********************************************Values Entered***************************************");
		}
		catch(Exception e) {
			System.out.println("No such Element Exception");
		}
		
	}
	//Click the Element
	public void click(WebElement element) {
		try {
			element.click();
			logger.info("********************************************Element Clicked***************************************");
		}
		catch(Exception e) {
			System.out.println("No such elementException");
		}
	}
	//Gets the Title of the page
	public void getTitle() {
		try {
			System.out.println(driver.getTitle());
		}
		catch(Exception e){
			System.out.println("Could not get the title");
		}
	}
	//Takes Screenshot of the page
	public void screenShot(String path) {
		TakesScreenshot ts=(TakesScreenshot)driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		try {
			FileUtils.copyFile(source, new File(path));
		}
		catch(Exception e) {
			System.out.println("Screenshot not Available");
		}
	}
	
	public void MultipleGettext(List<WebElement> element) {
		List<WebElement> text=element;
		System.out.println(text.size());
		
		for(WebElement textcount:text) {
			String Totallist=textcount.getText();
			System.out.println("*****************");
			System.out.println(Totallist);
		}
	}
	
	public void getValue(WebElement element) {
		String text=element.getText();
		System.out.println(text);
	}
	
	public void dropdown(WebElement element,String Text) {
		Select drp=new Select(element);
		drp.selectByVisibleText(Text);
	}
	
	public void Scrooldown(WebElement element) {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click",element);
	}
	
	public void waits() throws InterruptedException {
		Thread.sleep(2000);
	}
	public void waitUntilVisible(WebElement element, int timeout) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
	    wait.until(ExpectedConditions.visibilityOf(element));
	}
	public void Mousehover(WebElement element) {
		act=new Actions(driver);
		act.moveToElement(element).build().perform();
	}
	
	public void moveelement(WebElement element) {
		act.moveToElement(element).click().build().perform();
	}
	
	public void windowhandling(WebElement element) {
		String parrentwindow=driver.getWindowHandle();
		element.click();
		System.out.println(parrentwindow);
		Set<String> allwindow=driver.getWindowHandles();
		System.out.println(allwindow.size());
		for(String Childwindow:allwindow) {
			driver.switchTo().window(Childwindow);
			System.out.println(Childwindow);
		}
	}
	
	public void closeup() {
		driver.close();
		System.out.println("Driver Closed");
	}
	
	public void navigateback() {
		driver.navigate().back();
	}
}
