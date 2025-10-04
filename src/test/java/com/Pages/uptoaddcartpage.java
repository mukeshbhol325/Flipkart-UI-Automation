package com.Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.BaseClass.Library;
import com.ReusableFunctions.SeleniumReusable;

public class uptoaddcartpage extends Library{

	
	SeleniumReusable se;
	public uptoaddcartpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[normalize-space()='Login']")
	WebElement login;
	
	@FindBy(xpath="//li[normalize-space()='Flipkart Plus Zone']")
	WebElement Flipkartpluszone;
	
	@FindBy(xpath="//span[normalize-space()='Home & Furniture']")
	WebElement Homefurniturelink;
	
	@FindBy(xpath="//a[@title='Wall Lamp']")
	WebElement walllamp;
	
	@FindBy(xpath="//div[@class='DOjaWF gdgoEp']//div[2]//div[1]//div[3]//div[1]//a[2]")
	WebElement clickonelamp;
	
	@FindBy(id="pincodeInputId")
	WebElement Pincode;
	
	@FindBy(xpath="//span[text()='Check']")
	WebElement checklink;
	
	public void Moveloginlink() {
		se=new SeleniumReusable(driver);
		se.Mousehover(login);
	}
	public void Moveflipkartplus() {
		se.moveelement(Flipkartpluszone);
	}
	public void movefurniture() {
		se.Mousehover(Homefurniturelink);
	}
	public void clickwalllamp() {
		se.moveelement(walllamp);
	}
	public void clickoneresult() {
		se.Scrooldown(clickonelamp);
	}
	
	public void enterpincode() {
		    se.windowhandling(clickonelamp);

		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    WebElement pinField = wait.until(
		        ExpectedConditions.visibilityOfElementLocated(By.id("pincodeInputId"))
		    );
		    pinField.sendKeys("756045");
		

	}
	public void Clickchecklink() {
		se.click(checklink);
	}
}
