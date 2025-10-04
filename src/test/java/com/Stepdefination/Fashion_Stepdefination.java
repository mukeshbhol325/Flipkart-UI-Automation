package com.Stepdefination;

import com.BaseClass.Library;
import com.Pages.Fashion_Page;
import com.ReusableFunctions.SeleniumReusable;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Fashion_Stepdefination extends Library{

	Fashion_Page fp;
	SeleniumReusable se;
	@Given("User to move the Fashion link")
	public void user_to_move_the_fashion_link() {
		se=new SeleniumReusable(driver);
		System.out.println("Before Clicking Fashion ");
		se.getTitle();
		fp=new Fashion_Page(driver);
		
		fp.movefashionlink();
	}

	@When("Curser to move to the kids link")
	public void curser_to_move_to_the_kids_link() {
		fp.movekidslink();
	}

	@When("Move to girls dress and click")
	public void move_to_girls_dress_and_click() {
		fp.clickgirlslink();
	}

	@When("Click the price high to low link")
	public void click_the_price_high_to_low_link() {
		fp.clickprice();
	}

	@Then("It should display the relevant details and title")
	public void it_should_display_the_relevant_details_and_title() {
		System.out.println("After Clicking fashion Link ");
		se.getTitle();
	}

}
