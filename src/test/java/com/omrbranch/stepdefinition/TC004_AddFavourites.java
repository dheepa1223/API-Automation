package com.omrbranch.stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TC004_AddFavourites
{
	

	@Given("User add headers for category List")
	public void user_add_headers_for_category_list() {
	    
	    
	}
	@When("User send {string} request for category List endpoint")
	public void user_send_request_for_category_list_endpoint(String string) {
	    
	    
	}
	@Then("User should verify the category List response message matches {string} and get the category id of main category Name {string} and the sub category Name of {string} saved")
	public void user_should_verify_the_category_list_response_message_matches_and_get_the_category_id_of_main_category_name_and_the_sub_category_name_of_saved(String string, String string2, String string3) {
	    
	    
	}

	

	@Given("User add headers for product List")
	public void user_add_headers_for_product_list() {
	    
	    
	}
	@When("User add request body for product list with category_id and page no {string}")
	public void user_add_request_body_for_product_list_with_category_id_and_page_no(String string) {
	    
	    
	}
	@When("User send {string} request for product List endpoint")
	public void user_send_request_for_product_list_endpoint(String string) {
	    
	    
	}
	@Then("User should verify the product List response message matches {string} with product name of {string}  and save variant id with specifications {string}")
	public void user_should_verify_the_product_list_response_message_matches_with_product_name_of_and_save_variant_id_with_specifications(String string, String string2, String string3) {
	    
	    
	}



	@Given("User add header and bearer authorization for accessing manage Favourite List endpoints")
	public void user_add_header_and_bearer_authorization_for_accessing_manage_favourite_list_endpoints() {
	    
	    
	}
	@When("User add request body for manage favorites list")
	public void user_add_request_body_for_manage_favorites_list() {
	    
	    
	}
	@When("User send {string} request for manage favorites List endpoint")
	public void user_send_request_for_manage_favorites_list_endpoint(String string) {
	    
	    
	}
	@Then("User should verify the manage favorites List response message matches {string}")
	public void user_should_verify_the_manage_favorites_list_response_message_matches(String string) {
	    
	    
	}


	@Given("User add header and bearer authorization for accessing get Favourite List endpoints")
	public void user_add_header_and_bearer_authorization_for_accessing_get_favourite_list_endpoints() {
	    
	    
	}
	@When("User send {string} request for favourite List endpoint")
	public void user_send_request_for_favourite_list_endpoint(String string) {
	    
	    
	}
	@Then("User should verify the get favourite List response message matches {string}")
	public void user_should_verify_the_get_favourite_list_response_message_matches(String string) {
	    
	    
	}


	}

