package com.omrbranch.stepdefinition.commonsteps;

import org.junit.Assert;

import com.omrbranch.globaldatas.GlobalDatas;
import com.omrbranch.stepdefinition.TC001_Login;

import io.cucumber.java.en.Then;
import io.restassured.response.Response;

public class CommonSteps {

	@Then("User should verify the status code is {int}")
	public void user_should_verify_the_status_code_is(int expectedStatusCode) {

		Response response = GlobalDatas.getResponse();
		int actualStatusCode = response.getStatusCode();
		Assert.assertEquals(expectedStatusCode, actualStatusCode);

	}


}
