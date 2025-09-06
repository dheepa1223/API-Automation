package com.omrbranch.stepdefinition;

import java.io.FileNotFoundException;

import java.io.IOException;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoints.Endpoints;
import com.omrbranch.globaldatas.GlobalDatas;
import com.omrbranch.pojo.login.PostmanBasicAuthLogin_Output_Pojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;


public class TC001_Login extends BaseClass {
	
	//public static  GlobalDatas globalDatas = new GlobalDatas();
	@Given("User add header")
	public void user_add_header() {
	    addHeader("accept","application/json");
	    
	}
	@When("User add basic authentication for login")
	public void user_add_basic_authentication_for_login() throws FileNotFoundException, IOException {
	    addBasicAuth(getPropertyFile("username"),getPropertyFile("password"));
	    
	}
	@When("User send {string} request for login endpoint")
	public void user_send_request_for_login_endpoint(String requestType) {
	    Response response = addRequest(requestType, Endpoints.LOGIN_URL);
	    GlobalDatas.setResponse(response);
	}
	
	@Then("User should verify the login response body firstName present as {string} and get the logtoken saved")
	public void user_should_verify_the_login_response_body_first_name_present_as_and_get_the_logtoken_saved(String expFirstName) {
	    Response response = GlobalDatas.getResponse();
	    PostmanBasicAuthLogin_Output_Pojo pojoAuthLogin = response
				.as(PostmanBasicAuthLogin_Output_Pojo.class);
	    String actualFirstName = pojoAuthLogin.getData().getFirst_name();
	    Assert.assertEquals("verify first name", expFirstName,actualFirstName);
	    String logtoken = pojoAuthLogin.getData().getLogtoken();
	    GlobalDatas.setLogtoken(logtoken); 
	}



}
