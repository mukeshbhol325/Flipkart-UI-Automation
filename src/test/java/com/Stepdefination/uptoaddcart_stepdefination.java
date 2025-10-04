package com.Stepdefination;

import com.BaseClass.Library;
import com.Pages.uptoaddcartpage;
import com.ReusableFunctions.SeleniumReusable;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class uptoaddcart_stepdefination extends Library{

	uptoaddcartpage up;
	SeleniumReusable se;
	
	@Given("User can move to the login link")
	public void user_can_move_to_the_login_link() {
		up=new uptoaddcartpage(driver);
		up.Moveloginlink();
		se=new SeleniumReusable (driver);
		System.out.println("Parentwindow title");
		se.getTitle();
	}

	@When("User can click the flipkart plus link")
	public void user_can_click_the_flipkart_plus_link() {
		up.Moveflipkartplus();
	}

	@When("Mouse move to the Home & Furniture link")
	public void mouse_move_to_the_home_furniture_link() {
		up.movefurniture();
	}

	@When("Going to click the wall lamp")
	public void going_to_click_the_wall_lamp() {
		up.clickwalllamp();
	}

	@When("Scroll down the page and click one particular result")
	public void scroll_down_the_page_and_click_one_particular_result() {
		up.clickoneresult();
	}

	@When("Enter deliver pincode and click the check link")
	public void enter_deliver_pincode_and_click_the_check_link() {
		up.enterpincode();
	}

	@Then("Pincode should be checked and displayed and verify the titles")
	public void pincode_should_be_checked_and_displayed_and_verify_the_titles() {
		up.Clickchecklink();
		System.out.println("Childwindow title");
		se=new SeleniumReusable (driver);
		se.getTitle();
		se.screenShot("src/test/resources/Screenshots/uptoaddcart.png");
	}
}
