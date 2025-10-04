package com.Stepdefination;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import com.BaseClass.Library;
import com.Pages.SearchPage;
import com.ReusableFunctions.SeleniumReusable;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SearchWithExcel_Stepdefination extends Library{

	SearchPage sp;
	SeleniumReusable se;
	
	@Given("Enter Search text In the Search Fiels")
	public void enter_search_text_in_the_search_fiels() throws EncryptedDocumentException, IOException, InterruptedException {
		sp=new SearchPage(driver);
		sp.Searchwithexcel();
		
	}

	@When("Click search Icon")
	public void click_search_icon() {
		se=new SeleniumReusable(driver);
		se.screenShot("src/test/resources/Screenshots/excelsearch.png");
	}

	@Then("It Should Display The Relevant Result")
	public void it_should_display_the_relevant_result() {
		se.getTitle();
	}
}
