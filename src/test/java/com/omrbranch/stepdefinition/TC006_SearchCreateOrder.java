package com.omrbranch.stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TC006_SearchCreateOrder {
	
	@Given("User add header and bearer authorization for accessing clear cart endpoints")
	public void user_add_header_and_bearer_authorization_for_accessing_clear_cart_endpoints() {
	    
	    
	}
	@When("User send {string} request for clear cart endpoint")
	public void user_send_request_for_clear_cart_endpoint(String string) {
	    
	    
	}
	@Then("User should verify the response message {string}")
	public void user_should_verify_the_response_message(String string) {
	    
	    
	}

	

	@Given("User add headers for search product")
	public void user_add_headers_for_search_product() {
	    
	    
	}
	@When("User add request body for search product {string}")
	public void user_add_request_body_for_search_product(String string) {
	    
	    
	}
	@When("User send {string} request for search product endpoint")
	public void user_send_request_for_search_product_endpoint(String string) {
	    
	    
	}
	@Then("User should verify the search product response message matches {string} and save category id and product id with category name {string}")
	public void user_should_verify_the_search_product_response_message_matches_and_save_category_id_and_product_id_with_category_name(String string, String string2) {
	    
	    
	}



	@Given("User add header and bearer authorization for accessing get search product List endpoints")
	public void user_add_header_and_bearer_authorization_for_accessing_get_search_product_list_endpoints() {
	    
	    
	}
	@When("User add request body for get search product")
	public void user_add_request_body_for_get_search_product() {
	    
	    
	}
	@When("User send {string} request for get search product List endpoint")
	public void user_send_request_for_get_search_product_list_endpoint(String string) {
	    
	    
	}
	@Then("User should verify the get search product response message matches {string} with product id and save variant id with specifications {string}")
	public void user_should_verify_the_get_search_product_response_message_matches_with_product_id_and_save_variant_id_with_specifications(String string, String string2) {
	    
	    
	}

	

	@Given("User add header and bearer authorization for accessing add to cart endpoints")
	public void user_add_header_and_bearer_authorization_for_accessing_add_to_cart_endpoints() {
	    
	   
	}
	@When("User add request body for add to cart")
	public void user_add_request_body_for_add_to_cart() {
	    
	   
	}
	@When("User send {string} request for add to cart endpoint")
	public void user_send_request_for_add_to_cart_endpoint(String string) {
	    
	   
	}
	@Then("User should verify the add to cart response message matches {string}")
	public void user_should_verify_the_add_to_cart_response_message_matches(String string) {
	    
	   
	}

	

	@Given("User add header and bearer authorization for accessing get cart endpoints")
	public void user_add_header_and_bearer_authorization_for_accessing_get_cart_endpoints() {
	    
	    
	}
	@When("User send {string} request for get cart endpoint")
	public void user_send_request_for_get_cart_endpoint(String string) {
	    
	    
	}
	@Then("User should verify the get cart response message matches {string} and save the cart id")
	public void user_should_verify_the_get_cart_response_message_matches_and_save_the_cart_id(String string) {
	    
	    
	}

	

	@When("User add request body for add new address {string},{string},{string},{string},{string},{string},{string},{string},{string},and {string}")
	public void user_add_request_body_for_add_new_address_and(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10) {
	    
	    
	}
	@When("User send {string} request for addUserAddress endpoint")
	public void user_send_request_for_add_user_address_endpoint(String string) {
	    
	    
	}
	@Then("User should verify the addUserAddress response message matches {string}")
	public void user_should_verify_the_add_user_address_response_message_matches(String string) {
	    
	    
	}



	@Given("User add header and bearer authorization for accessing set address endpoints")
	public void user_add_header_and_bearer_authorization_for_accessing_set_address_endpoints() {
	    
	    
	}
	@When("User add request body for set address product")
	public void user_add_request_body_for_set_address_product() {
	    
	    
	}
	@When("User send {string} request for set address endpoint")
	public void user_send_request_for_set_address_endpoint(String string) {
	    
	    
	}
	@Then("User should verify the set address response message matches {string}")
	public void user_should_verify_the_set_address_response_message_matches(String string) {
	    
	    
	}



	@Given("User add header and bearer authorization for accessing create order endpoints")
	public void user_add_header_and_bearer_authorization_for_accessing_create_order_endpoints() {
	    
	    
	}
	@When("User add request body for create order product")
	public void user_add_request_body_for_create_order_product(io.cucumber.datatable.DataTable dataTable) {
	    
	    // For automatic transformation, change DataTable to one of
	    // E, List<E>, List<List<E>>, List<Map<K,V>>, Map<K,V> or
	    // Map<K, List<V>>. E,K,V must be a String, Integer, Float,
	    // Double, Byte, Short, Long, BigInteger or BigDecimal.
	    //
	    // For other transformations you can register a DataTableType.
	    
	}
	@When("User send {string} request for create order endpoint")
	public void user_send_request_for_create_order_endpoint(String string) {
	    
	    
	}
	@Then("User should verify the create order response message matches {string}")
	public void user_should_verify_the_create_order_response_message_matches(String string) {
	    
	    
	}







}
