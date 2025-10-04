package com.Stepdefination;

import org.openqa.selenium.By;

import com.BaseClass.Library;
import com.Pages.titleprice_page;
import com.ReusableFunctions.SeleniumReusable;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class titleprice_stepdefination extends Library{

	
	titleprice_page tp;
	SeleniumReusable se;
	
	@Given("Enter the search text in the search field")
	public void enter_the_search_text_in_the_search_field() {
		tp=new titleprice_page(driver);
		tp.entersearch("Shirts");
	}

	@When("Click the search icon")
	public void click_the_search_icon() {
		tp.clicksearchicon();
	}

	@Then("It should run and show the search result")
	public void it_should_run_and_show_the_search_result() {
		se=new SeleniumReusable(driver);
		se.MultipleGettext(driver.findElements(By.xpath("(//div[@class='hCKiGj'])")));
	}
}
