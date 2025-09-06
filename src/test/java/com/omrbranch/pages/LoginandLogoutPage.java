package com.omrbranch.pages;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.pojo.login.PostmanBasicAuthLogin_Output_Pojo;

import io.restassured.response.Response;

public class LoginandLogoutPage extends BaseClass{
	String logtoken;
	@Test
	public void login()
	{
		//Set the content type to tell the server we are sending JSON.
		addHeader("Content-Type", "application/json");
		
		//Add login credentials (like typing your username and password).
		addBasicAuth("dheepav23@gmail.com", "Dheepa@23");
		
		//Send the request to the website to login.
		Response response = addRequest("POST","https://www.omrbranch.com/api/postmanBasicAuthLogin");
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);
		
		//check if login was successfull(expect status code 200).
		Assert.assertEquals(statusCode, 200,"verify status code");
		
		
		//get the response and to convert into a java object, we can use
		PostmanBasicAuthLogin_Output_Pojo pojoOutput = response.as(PostmanBasicAuthLogin_Output_Pojo.class);
		String first_name = pojoOutput.getData().getFirst_name();
		System.out.println(first_name);
		
		//Print and check the user details like first name and email:
		Assert.assertEquals(first_name, "Dheepa","Verify first name");
		
		
		String email = pojoOutput.getData().getEmail();
		System.out.println(email);
		Assert.assertEquals(email, "dheepav23@gmail.com","Verify first name");
		
		//Get the log token (like a key) to use in the next test:
		 logtoken = pojoOutput.getData().getLogtoken();	
		
		 
		//This will store the token in the class-level variable so it can be used in addUserAddress().
		System.out.println(logtoken);
		
		}
	@Test
	
	public void logout()
	{
		addHeader("Content-Type", "application/json");
		addHeader("Authorization", "Bearer "+logtoken);
		Response response = addRequest("POST","https://omrbranch.com/api/logout");
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);
		Assert.assertEquals(statusCode, 200,"verify status code");
	}
	
}
