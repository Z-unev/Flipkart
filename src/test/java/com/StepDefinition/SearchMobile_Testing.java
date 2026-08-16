package com.StepDefinition;

import java.io.IOException;

import com.Baseclass.Library;
import com.Pages.SearchPage;

import io.cucumber.java.en.*;

public class SearchMobile_Testing extends Library {
	
	public static SearchPage sp;
	
	@Given("Launch the Flipkart")
	public void launch_the_flipkart() throws IOException {
		launchapplication();
	    
	}

	@When("Close the popup")
	public void close_the_popup() {
		sp= new SearchPage(driver);
		sp.handlepopup();
		System.out.println(driver.getTitle());
	    
	}

	@Then("It should navigate to the Home page")
	public void it_should_navigate_to_the_home_page() {
		
		sp.Homescreen();
		
	 
	}

	@Given("User enter the Text in the Search field")
	public void user_enter_the_text_in_the_search_field() {
		
		sp.Search("Mobile");
	    
	}

	@When("Click the search button")
	public void click_the_search_button() {
		
		sp.Clicksearch();
	    
	}

	@Then("It should navigate to the search result page and display the relevant details")
	public void it_should_navigate_to_the_search_result_page_and_display_the_relevant_details() {
		
	    sp.Result();
	}



}
