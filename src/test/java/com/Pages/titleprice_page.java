package com.Pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.BaseClass.Library;
import com.ReusableFunctions.SeleniumReusable;

public class titleprice_page extends Library{

	
	SeleniumReusable se;
	
	public titleprice_page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@name='q']")
	WebElement Search;
	
	public void entersearch(String text) {
		se=new SeleniumReusable (driver);
		se.EnterValue(Search, text);
	}
	
	public void clicksearchicon() {
		Search.sendKeys(Keys.ENTER);
	}
}
