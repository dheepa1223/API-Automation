package com.omrbranch.stepdefinition;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoints.Endpoints;
import com.omrbranch.globaldatas.GlobalDatas;
import com.omrbranch.pojo.profile.ProfilePicture_Output_Pojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

public class TC003_ChangeProfilePicture extends BaseClass {
	

	@Given("User add header and bearer authorization for accessing change profile picture endpoints")
	public void user_add_header_and_bearer_authorization_for_accessing_change_profile_picture_endpoints() {
		addHeader("accept", "application/json");
		addHeader("Authorization", "Bearer " + GlobalDatas.getLogtoken());
		addHeader("Content-Type", "multipart/form-data");

	    
	}
	@When("User add request body for change profile picture")
	public void user_add_request_body_for_change_profile_picture() {
		addMultiPartFormData("profile_picture", "API.jpeg");
	    
	}
	@When("User send {string} request for change profile endpoint")
	public void user_send_request_for_change_profile_endpoint(String RequestType ) {
		Response response =  addRequest(RequestType, Endpoints.PROFILE_URL); 
		System.out.println(response.asString());
		
		GlobalDatas.setResponse(response);
	    
	}
	@Then("User should verify the change profile picture response message matches {string}")
	public void user_should_verify_the_change_profile_picture_response_message_matches(String expectedMessage) {

		    Response response = GlobalDatas.getResponse();

		    
		 //   System.out.println("Response Body:\n" + response.prettyPrint());

		   
		    ProfilePicture_Output_Pojo output = response.as(ProfilePicture_Output_Pojo.class);
		    String actualMessage = output.getMessage();

		    System.out.println("Actual Message: " + actualMessage);

		   
		    Assert.assertEquals("Verify profile picture change success message", expectedMessage, actualMessage);
		}


	}
	    
	



	
