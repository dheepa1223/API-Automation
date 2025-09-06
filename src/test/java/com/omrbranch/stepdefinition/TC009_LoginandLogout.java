package com.omrbranch.stepdefinition;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoints.Endpoints;
import com.omrbranch.globaldatas.GlobalDatas;
import com.omrbranch.pojo.logout.Logout_Output_Pojo;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

public class TC009_LoginandLogout extends BaseClass
{
//	@When("User sends POST request to logout endpoint")
//	public void user_sends_post_request_to_logout_endpoint() {
//		addHeader("accept", "application/json");
//		addHeader("Authorization", "Bearer " + GlobalDatas.getLogtoken());
//	}
//	@When("User send {string} request for change profile endpoint")
//	public void user_send_request_for_change_profile_endpoint(String RequestType ) {
//		Response response =  addRequest(RequestType, Endpoints.LOGOUT_URL); 
//		System.out.println(response.asString());
//		
//		GlobalDatas.setResponse(response);
//	}
		@Then("User should verify the logout response message {string}")
		public void user_should_verify_the_logout_response_message(String expectedMessage) 
		{
			Response response = GlobalDatas.getResponse();

		 //   System.out.println("Response Body:\n" + response.prettyPrint());
			    Logout_Output_Pojo output = response.as(Logout_Output_Pojo.class);
			    String actualMessage = output.getMessage();

			    System.out.println("Actual Message: " + actualMessage);

			   
			    Assert.assertEquals("Verify profile picture change success message", expectedMessage, actualMessage);

		}

	}


