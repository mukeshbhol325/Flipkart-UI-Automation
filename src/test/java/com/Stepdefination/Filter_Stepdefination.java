package com.Stepdefination;

import org.openqa.selenium.By;

import com.BaseClass.Library;
import com.Pages.Filter_page;
import com.ReusableFunctions.SeleniumReusable;

import io.cucumber.java.en.Then;

public class Filter_Stepdefination extends Library{
	
	Filter_page fp;
	SeleniumReusable se;
	
	@Then("Select Minimum and Maximum Amount")
	public void select_minimum_and_maximum_amount() throws InterruptedException {
		fp=new Filter_page(driver);
		String BeforeFilter=driver.findElement(By.xpath("//body[1]/div[1]/div[1]/div[3]/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]/a[1]/div[2]/div[1]")).getText();
		System.out.println("Before Filter :");
		fp.Min();
		se=new SeleniumReusable(driver);
		se.waits();
		fp.max();
		se.waits();
	}

	@Then("Select the Brand")
	public void select_the_brand() throws InterruptedException {

			fp.brand();
			se.waits();
	}

	@Then("Select the Ram")
	public void select_the_ram() throws InterruptedException {
		fp.ram();
		se.waits();
	}

	@Then("Select the Battery Capacity")
	public void select_the_battery_capacity() throws InterruptedException {
		fp.clickBatteryCapacity();
		se.waits();
	}

	@Then("It should display the Relevant result")
	public void it_should_display_the_relevant_result() {
		System.out.println("**************************");
		String AfterFilter=driver.findElement(By.xpath("//body[1]/div[1]/div[1]/div[3]/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]/a[1]/div[2]/div[1]")).getText();
		System.out.println("After Filter :"+ AfterFilter);
	}
	
}
