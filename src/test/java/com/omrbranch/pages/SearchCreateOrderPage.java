package com.omrbranch.pages;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.pojo.address.AddUserAddress_Input_Pojo;
import com.omrbranch.pojo.address.AddUserAddress_Output_Pojo;
import com.omrbranch.pojo.cartitems.AddToCart_Input_Pojo;
import com.omrbranch.pojo.cartitems.AddToCart_Output_Pojo;
import com.omrbranch.pojo.cartitems.CartDetails;
import com.omrbranch.pojo.cartitems.ClearCart_Output_Pojo;
import com.omrbranch.pojo.cartitems.GetCartItems_Output_Pojo;
import com.omrbranch.pojo.createorder.CreateOrder_Input_Pojo;
import com.omrbranch.pojo.createorder.CreateOrder_Output_Pojo;
import com.omrbranch.pojo.login.PostmanBasicAuthLogin_Output_Pojo;
import com.omrbranch.pojo.login.UserRole;
import com.omrbranch.pojo.searchproduct.Datum;
import com.omrbranch.pojo.searchproduct.GetSearchResult_Input_Pojo;
import com.omrbranch.pojo.searchproduct.GetSearchResult_Output_Pojo;
import com.omrbranch.pojo.searchproduct.OptionVar;
import com.omrbranch.pojo.searchproduct.SearchProduct;
import com.omrbranch.pojo.searchproduct.SearchProduct_Input_Pojo;
import com.omrbranch.pojo.searchproduct.SearchProduct_Output_Pojo;
import com.omrbranch.pojo.searchproduct.Variation;
import com.omrbranch.pojo.setaddress.SetAddress_Input_Pojo;
import com.omrbranch.pojo.setaddress.SetAddress_Output_Pojo;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class SearchCreateOrderPage extends BaseClass
{
	String logtoken;
	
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
	@Test(priority=2)
	public void clearCart() {
		Header h1 = new Header("Accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);

		List<Header> listHeader = new ArrayList<>();
		listHeader.add(h1);
		listHeader.add(h2);

		Headers headers = new Headers(listHeader);
		addHeaders(headers);

		// AddReqType

		Response response = addRequest("GET", "https://omrbranch.com/api/clearCart");
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);
		ClearCart_Output_Pojo cartidOutputPojo = response.as(ClearCart_Output_Pojo.class);
		String message = cartidOutputPojo.getMessage();
		System.out.println(message);
	}
	
	@Test(priority = 8)
	public void searchProduct() {
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");
		lstHeader.add(h1);
		lstHeader.add(h2);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
		// 2.payload
		// Make an address object with name, phone, state, city, etc.
		SearchProduct_Input_Pojo searchInputPojo = new SearchProduct_Input_Pojo();
		searchInputPojo.setText("nuts");
		addPayload(searchInputPojo);

		// 3. Req type
		// Send a request to add the address:
		Response response = addRequest("POST", "https://omrbranch.com/api/searchProduct");
		int statusCode = getStatusCode(response);

		// Check the response is OK:
		Assert.assertEquals(statusCode, 200, "Verify Status Code");
		SearchProduct_Output_Pojo outputPojo = response.as(SearchProduct_Output_Pojo.class);
		ArrayList<SearchProduct> search = outputPojo.getData();
		for (SearchProduct product : search) {
			if (product.getText().contains("Tata Sampann")) {
				productId = product.getId();
				categoryId = product.getCategory_id();

				System.out.println("Tata Sampann ID 1: " + productId);
				System.out.println("Tata Sampann Category ID 1: " + categoryId);
				break;
			}
		}

	}

	@Test(priority = 9)
	public void getSearchResult() {
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);
		Header h3 = new Header("Content-Type", "application/json");
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

		GetSearchResult_Input_Pojo resultInputPojo = new GetSearchResult_Input_Pojo(String.valueOf(categoryId),
				String.valueOf(productId), "category");

		addPayload(resultInputPojo);

		// Send a request to add the address:
		Response response = addRequest("POST", "https://omrbranch.com/api/getSearchResult");
		int statusCode = getStatusCode(response);

		// Check the response is OK:
		Assert.assertEquals(statusCode, 200, "Verify Status Code");
		GetSearchResult_Output_Pojo resultOutputPojo = response.as(GetSearchResult_Output_Pojo.class);
		ArrayList<Datum> result = resultOutputPojo.getData();
		for (Datum proId : result) {
			String name = proId.getName();

			if (name.contains("Tata Sampann")) {
				// productId = proId.getId();
				ArrayList<Variation> variations = proId.getVariations();
				for (Variation variantId : variations) {
					if ("1 kg".equals(variantId.getSpecifications())) {

						ArrayList<OptionVar> options = variantId.getOptions();

						for (OptionVar option : options) {
							productId = option.getProduct_id();
							variationId = option.getVariation_id();
						}
						break;

					}

				}
				break;
			}

		}
		System.out.println("Variation ID for Tata Sampann 1 kg: " + variationId);
	}

	@Test(priority = 10)
	public void addToCart() {
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);
		Header h3 = new Header("Content-Type", "application/json");
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

		System.out.println(logtoken);
		AddToCart_Input_Pojo cartInputPojo = new AddToCart_Input_Pojo(String.valueOf(productId),
				String.valueOf(variationId), "plus");

		addPayload(cartInputPojo);

		// Send a request to add the address:
		Response response = addRequest("POST", "https://omrbranch.com/api/addToCart");
		int statusCode = getStatusCode(response);

		// Check the response is OK:
		Assert.assertEquals(statusCode, 200, "Verify Status Code");
		AddToCart_Output_Pojo cartOutputPojo = response.as(AddToCart_Output_Pojo.class);
		String message = cartOutputPojo.getMessage();
		System.out.println("Add to Cart Response Message: " + message);
		// Check the message says "Address added successfully".
		Assert.assertEquals(message, "Product added in cart", "Verify Address added Successfully");

	}

	@Test(priority = 11)
	public void getCartItems() {
		Header h1 = new Header("Accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);

		List<Header> listHeader = new ArrayList<>();
		listHeader.add(h1);
		listHeader.add(h2);

		Headers headers = new Headers(listHeader);
		addHeaders(headers);

		// AddReqType
		Response response = addRequest("GET", "https://omrbranch.com/api/getCartItems");
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);
		GetCartItems_Output_Pojo cartidOutputPojo = response.as(GetCartItems_Output_Pojo.class);

		ArrayList<CartDetails> cartid = cartidOutputPojo.getData();
		for (CartDetails cartDetails : cartid) {
			cartId = String.valueOf(cartDetails.getCart_id());

		}
		System.out.println("Cart ID: " + cartId);
		
	}

	
	@Test(priority = 12)
	public void addUserAddressDetails() {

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
		AddUserAddress_Input_Pojo inputPojo = new AddUserAddress_Input_Pojo("Dheepa", "V", "8072196545", "Adyar", 33, 3378,
				101, "600093", "64/63 partap nagar", "home");
		addPayload(inputPojo);

		// 3. Req type
		// Send a request to add the address:
		Response response = addRequest("POST", "https://omrbranch.com/api/addUserAddress");
		int statusCode = getStatusCode(response);
		
		System.out.println(statusCode);

		// Check the response is OK:
		Assert.assertEquals(statusCode, 200, "Verify Status Code");
		AddUserAddress_Output_Pojo outputPojo = response.as(AddUserAddress_Output_Pojo.class);
		String message = outputPojo.getMessage();
	
		address_idd = String.valueOf(outputPojo.address_id);
		
		// Check the message says "Address added successfully".
		Assert.assertEquals(message, "Address added successfully", "Verify Address added Successfully");

	}

	
	
	@Test(priority = 13)
	public void setAddress() {
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);
		Header h3 = new Header("Content-Type", "application/json");
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

		SetAddress_Input_Pojo cartInputPojo = new SetAddress_Input_Pojo(address_idd, cartId);

		addPayload(cartInputPojo);

		// Send a request to add the address:
		Response response = addRequest("POST", "https://omrbranch.com/api/setAddress");
		int statusCode = getStatusCode(response);

		// Check the response is OK:
		Assert.assertEquals(statusCode, 200, "Verify Status Code");
		SetAddress_Output_Pojo cartOutputPojo = response.as(SetAddress_Output_Pojo.class);
		String message = cartOutputPojo.getMessage();
		Assert.assertEquals(message, "Cart updated successfully", "Verify cart updated successfully");
	}

	@Test(priority = 14)
	public void createOrderDetails() {
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);
		Header h3 = new Header("Content-Type", "application/json");
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

		CreateOrder_Input_Pojo cartInputPojo = new CreateOrder_Input_Pojo("debit_card", "5555555555552222", "visa",
				"2025", "05", "123");

		addPayload(cartInputPojo);

		// Send a request to add the address:
		Response response = addRequest("POST", "https://omrbranch.com/api/createOrder");
		int statusCode = getStatusCode(response);
		System.out.println("Response: " + response.getStatusCode());
		System.out.println("Body: " + response.asString());

		// Check the response is OK:
		Assert.assertEquals(statusCode, 200, "Verify Status Code");
		CreateOrder_Output_Pojo cartOutputPojo = response.as(CreateOrder_Output_Pojo.class);
		String message = cartOutputPojo.getMessage();
		System.out.println(message);
		Assert.assertEquals(message, "Order created successfully", "Verify Order Created Successsfully");
		order_no = String.valueOf(cartOutputPojo.getData().getOrder_no());
		 System.out.println(order_no);
		 }
	
	
}
