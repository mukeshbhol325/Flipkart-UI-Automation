package com.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.BaseClass.Library;
import com.ReusableFunctions.SeleniumReusable;

public class Filter_page extends Library{

	public Filter_page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	SeleniumReusable se;
	
	@FindBy(xpath="(//select[@class='Gn+jFg'])[1]")
	WebElement Minimum;

	@FindBy(xpath="(//select[@class='Gn+jFg'])[2]")
	WebElement MaximumAmount;

	
	@FindBy(xpath="//div[contains(text(),'Google')]")
	WebElement Brand;
	
	@FindBy(xpath="//div[@title='8 GB and Above']//div[@class='XqNaEv']")
	WebElement Ram;
	
	@FindBy(xpath="//div[contains(text(),'Battery Capacity')]")
	WebElement BatteryArrow;
	
	@FindBy(xpath="//div[@class='_6i1qKy'][normalize-space()='4000 - 4999 mAh']")
	WebElement BatteryCapacity;
	
	public void Min() {
		se=new SeleniumReusable(driver);
		se.dropdown(Minimum, "₹20000");
	}
	public void max() {
		se.dropdown(MaximumAmount, "₹30000+");
	}
	public void brand() {
		se.click(Brand);
	}
	public void ram() {
		se.Scrooldown(Ram);
		se.click(Ram);
	}
	public void clickBatteryCapacity() {
		se.Scrooldown(BatteryArrow);
		se.click(BatteryArrow);
		se.click(BatteryCapacity);
	}
	
}
