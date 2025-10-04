package com.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.BaseClass.Library;
import com.ReusableFunctions.SeleniumReusable;

public class Fashion_Page extends Library{

	SeleniumReusable se;
	
	public Fashion_Page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//span[text()='Fashion']")
	WebElement Fashionlink;

	
	@FindBy(xpath="//a[normalize-space()='Kids']")
	WebElement kids;
	
	@FindBy(xpath="//a[normalize-space()='Girls Dresses']")
	WebElement girlDresslink;
	
	@FindBy(xpath="//div[normalize-space()='Price -- Low to High']")
	WebElement Pricelowtohigh;
	
	
	public void movefashionlink() {
		se=new SeleniumReusable(driver);
		se.waitUntilVisible(Fashionlink, 10);
		se.Mousehover(Fashionlink);
	}
	
	public void movekidslink() {
		se.Mousehover(kids);
	}
	public void clickgirlslink() {
		se.moveelement(girlDresslink);
	}
	
	public void clickprice() {
		se.click(Pricelowtohigh);
	}
}
