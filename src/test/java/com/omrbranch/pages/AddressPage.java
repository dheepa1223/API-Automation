package com.omrbranch.pages;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.pojo.address.AddUserAddress_Input_Pojo;
import com.omrbranch.pojo.address.AddUserAddress_Output_Pojo;
import com.omrbranch.pojo.address.DeleteUserAddress_Input_Pojo;
import com.omrbranch.pojo.address.UpdateUserAddress_Input_Pojo;
import com.omrbranch.pojo.city.CityList;
import com.omrbranch.pojo.city.CityList_Input_Pojo;
import com.omrbranch.pojo.city.CityList_Output_Pojo;
import com.omrbranch.pojo.city.StateList;
import com.omrbranch.pojo.city.StateList_Output_Pojo;
import com.omrbranch.pojo.login.PostmanBasicAuthLogin_Output_Pojo;
import com.omrbranch.pojo.login.UserRole;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class AddressPage extends BaseClass {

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
	
	
	@Test(priority = 2)
	public void addUserAddress() {

		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);
		Header h3 = new Header("Content-Type", "application/json");
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
		// 2.payload
		// Make an address object with name, phone, state, city, etc.
		AddUserAddress_Input_Pojo inputPojo = new AddUserAddress_Input_Pojo("Mani", "V", "8072196545", "AK", 33, 3378,
				101, "600093", "64/63 partap nagar", "home");
		addPayload(inputPojo);

		// 3. Req type
		// Send a request to add the address:
		Response response = addRequest("POST", "https://omrbranch.com/api/addUserAddress");
		int statusCode = getStatusCode(response);
		
		// Check the response is OK:
		Assert.assertEquals(statusCode, 200, "Verify Status Code");
		AddUserAddress_Output_Pojo outputPojo = response.as(AddUserAddress_Output_Pojo.class);
		String message = outputPojo.getMessage();
		address_id = String.valueOf(outputPojo.address_id);
		// Check the message says "Address added successfully".
		Assert.assertEquals(message, "Address added successfully", "Verify Address added Successfully");

	}

	@Test(priority = 3)
	public void updateAddress() {
		// Add Headers
		Header h1 = new Header("Accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");
		Header h3 = new Header("Authorization", "Bearer " + logtoken);
		List<Header> listHeader = new ArrayList<>();
		listHeader.add(h1);
		listHeader.add(h2);
		listHeader.add(h3);
		Headers headers = new Headers(listHeader);
		addHeaders(headers);
		// Add Payload
		UpdateUserAddress_Input_Pojo updateAddress = new UpdateUserAddress_Input_Pojo(address_id, "Dheepa", "M",
				"8072196588", "GT", 33, 3378, 101, "202020", "64/63 partab nagar", "home");
		addPayload(updateAddress);
		// AddReqType
		Response response = addRequest("PUT", "https://www.omrbranch.com/api/updateUserAddress");
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);
		Assert.assertEquals(statusCode, 200, "Verify Status Code");

	}

	@Test(priority = 4)
	public void getUserAddress() {
		// Add Headers
		Header h1 = new Header("Accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);

		List<Header> listHeader = new ArrayList<>();
		listHeader.add(h1);
		listHeader.add(h2);

		Headers headers = new Headers(listHeader);
		addHeaders(headers);

		// AddReqType
		Response response = addRequest("GET", "https://omrbranch.com/api/getUserAddress");
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);
		Assert.assertEquals(statusCode, 200, "Verify Status Code");
		response.prettyPrint();

		List<Integer> addressIds = response.jsonPath().getList("data.id");
		List<String> types = response.jsonPath().getList("data.address_type");

		// Loop and print only "home" addresses
		for (int i = 0; i < addressIds.size(); i++) {
			if ("home".equalsIgnoreCase(types.get(i))) {
				System.out.println("Address ID (home): " + addressIds.get(i));
			}
		}

//				  List<Integer> addressIds = response.jsonPath().getList("data.id");
//				    List<String> types = response.jsonPath().getList("data.address_type");
//
//				    // Loop and print only "home" addresses
//				    for (int i = 0; i < addressIds.size(); i++) {
//				        if ("home".equalsIgnoreCase(types.get(i))) {
//				            System.out.println("Address ID (home): " + addressIds.get(i));
//				        }
//				    }

	}

	@Test(priority = 5)
	public void deleteAddress() {
		// Add Headers
		Header h1 = new Header("Accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);
		Header h3 = new Header("Content-Type", "application/json");
		List<Header> listHeader = new ArrayList<>();
		listHeader.add(h1);
		listHeader.add(h2);
		listHeader.add(h3);

		Headers headers = new Headers(listHeader);
		addHeaders(headers);
		// Add Payload
		DeleteUserAddress_Input_Pojo deleteAddress = new DeleteUserAddress_Input_Pojo(address_id);
		addPayload(deleteAddress);
		// AddReqType
		Response response = addRequest("DELETE", "https://omrbranch.com/api/deleteAddress");
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);
		Assert.assertEquals(statusCode, 200, "Verify Status Code");
		response.prettyPrint();
		System.out.println("Status Code: " + response.getStatusCode());
	}

	@Test(priority = 6)
	public void getStateList() {
		addHeader("accept", "application/json");

		// Send the request to the website to login.
		Response response = addRequest("GET", "https://omrbranch.com/api/stateList");
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);

		// check if login was successfull(expect status code 200).
		Assert.assertEquals(statusCode, 200, "verify status code");

		// Res Body-->asPrettyString()

		// get the response and to convert into a java object, we can use
		StateList_Output_Pojo stateListOutput = response.as(StateList_Output_Pojo.class);

		ArrayList<StateList> stateList = stateListOutput.getData();

		for (StateList eachStateList : stateList) {
			String stateName = eachStateList.getName();
			if (stateName.equals("Tamil Nadu")) {
				stateId = eachStateList.getId();
				System.out.println(stateId);
				break;
				// System.out.println(stateI);
			}
		}

	}

	@Test(priority = 7)
	public void getCityList() {
		// Add Headers
		List<Header> listHeader = new ArrayList<>();

		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");

		listHeader.add(h1);
		listHeader.add(h2);

		Headers headers = new Headers(listHeader);
		addHeaders(headers);

		CityList_Input_Pojo cityInputPojo = new CityList_Input_Pojo(String.valueOf(stateId));
		addPayload(cityInputPojo);

		// AddReqType
		Response response = addRequest("POST", "https://omrbranch.com/api/cityList");
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);
		Assert.assertEquals(statusCode, 200, "Verify Status Code");

		CityList_Output_Pojo cityListOutput = response.as(CityList_Output_Pojo.class);
		ArrayList<CityList> cityList = cityListOutput.getData();
		for (CityList eachCityList : cityList) {
			String cityName = eachCityList.getName();
			if (cityName.equals("Yercaud")) {
				int cityId = eachCityList.getId();
				System.out.println(cityId);
				break;
			}

		}
	}
}
