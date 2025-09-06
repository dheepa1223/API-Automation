package com.omrbranch.pages;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.pojo.login.PostmanBasicAuthLogin_Output_Pojo;
import com.omrbranch.pojo.login.UserRole;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class LoginPage extends BaseClass
{
	String logtoken;
	String address_id;
	String address_idd;
	int stateId;
	int productId;
	int categoryId;
	int variationId;
	String cartId;
    int productitemNo;
	String scheduleStatus;
	String order_no;
	int orderID;
	int trackOrderStatus; 
	
	@Test(priority=1)
	public void login() {
		
		System.out.print("hiiii");
		// Set the content type to tell the server we are sending JSON.
		addHeader("Content-Type", "application/json");

		// Add login credentials (like typing your username and password).
		addBasicAuth("dheepav23@gmail.com", "Dheepa@23");

		// Send the request to the website to login.
		Response response = addRequest("POST", "https://www.omrbranch.com/api/postmanBasicAuthLogin");
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);

		// check if login was successfull(expect status code 200).
		Assert.assertEquals(statusCode, 200, "verify status code");

		// Res Body-->asPrettyString()
		String asPrettyString = getResBodyAsPrettyString(response);
		System.out.println(asPrettyString);
		// get the response and to convert into a java object, we can use
		PostmanBasicAuthLogin_Output_Pojo pojoOutput = response.as(PostmanBasicAuthLogin_Output_Pojo.class);
		String first_name = pojoOutput.getData().getFirst_name();
		System.out.println(first_name);

		// Print and check the user details like first name and email:
		Assert.assertEquals(first_name, "Dheepa", "Verify first name");

		String email = pojoOutput.getData().getEmail();
		System.out.println(email);
		Assert.assertEquals(email, "dheepav23@gmail.com", "Verify first name");

		// Get the log token (like a key) to use in the next test:
		logtoken = pojoOutput.getData().getLogtoken();

		// This will store the token in the class-level variable so it can be used in
		// addUserAddress().
		System.out.println(logtoken);

		// Get the user_role list
		ArrayList<UserRole> user_role = pojoOutput.getData().getUser_role();

		// Example: iterate and print each role
		for (UserRole role : user_role) {

			System.out.println("Description: " + role.getPivot().getRole_id());
			Assert.assertEquals(role.getPivot().getRole_id(), 7, "Verify user role");
		}

	}
	
	@Test(priority=2)
	public void profilepic() {

		List<Header> listHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);
		Header h3 = new Header("Content-Type", "multipart/form-data");

		listHeader.add(h1);
		listHeader.add(h2);
		listHeader.add(h3);

		Headers headers = new Headers(listHeader);
		addHeaders(headers);
		addMultiPartFormData("profile_picture", "API.jpeg");
		Response response = addRequest("POST", "https://omrbranch.com/api/changeProfilePic");
		int statusCode = getStatusCode(response);

		System.out.println(statusCode);

	}

}
