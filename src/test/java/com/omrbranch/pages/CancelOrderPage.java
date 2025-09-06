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
import com.omrbranch.pojo.categorylist.CategoryList_Output_Pojo;
import com.omrbranch.pojo.categorylist.ChildCatList;
import com.omrbranch.pojo.categorylist.Datum;
import com.omrbranch.pojo.createorder.CreateOrder_Input_Pojo;
import com.omrbranch.pojo.createorder.CreateOrder_Output_Pojo;
import com.omrbranch.pojo.login.PostmanBasicAuthLogin_Output_Pojo;
import com.omrbranch.pojo.login.UserRole;
import com.omrbranch.pojo.orderstatus.CancelOrder_Input_Pojo;
import com.omrbranch.pojo.orderstatus.CancelOrder_Output_Pojo;
import com.omrbranch.pojo.productcategorylist.DatumCategory;
import com.omrbranch.pojo.productcategorylist.ProductListC_Input_Pojo;
import com.omrbranch.pojo.productcategorylist.ProductListC_Output_Pojo;
import com.omrbranch.pojo.productcategorylist.Variation;
import com.omrbranch.pojo.productcategorylist.VariationOption;
import com.omrbranch.pojo.setaddress.SetAddress_Input_Pojo;
import com.omrbranch.pojo.setaddress.SetAddress_Output_Pojo;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class CancelOrderPage extends BaseClass
{
	String logtoken;
	int categoryListId;
	int productCatId;
	int varientCatId;
	String cartId;
	String address_idd;
	String order_no;
	int orderID;
	String scheduleStatus;
	String productitemNo;
	int trackOrderStatus;

	@Test(priority = 1)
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
	
	@Test(priority = 3)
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
	
	@Test(priority = 4)
	public void categoryList() {

		addHeader("accept", "application/json");

		// Send the request to the website to login.
		Response response = addRequest("GET", "https://omrbranch.com/api/categoryList");
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);

		// check if login was successfull(expect status code 200).
		Assert.assertEquals(statusCode, 200, "verify status code");

		// Res Body-->asPrettyString()

		// get the response and to convert into a java object, we can use
		CategoryList_Output_Pojo categoryListOutput = response.as(CategoryList_Output_Pojo.class);
		ArrayList<Datum> categoryList = categoryListOutput.getData();

		for (Datum datum : categoryList) {
			ArrayList<ChildCatList> childList = datum.child_cat_list;

			for (ChildCatList child : childList) {
				//
				if (child.id == 4) {
					System.out.println("Found category:");
					System.out.println("ID: " + child.id);
					System.out.println("Name: " + child.name);
					categoryListId = child.id;
				}

			}

		}
		System.out.println("categoryList 1 :" + categoryListId);

	}

	@Test(priority = 5)
	public void addProductDetails() {
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");
		lstHeader.add(h1);
		lstHeader.add(h2);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

		ProductListC_Input_Pojo cartInputPojo = new ProductListC_Input_Pojo(String.valueOf(categoryListId), "0");

		addPayload(cartInputPojo);

		// Send a request to add the address:
		Response response = addRequest("POST", "https://omrbranch.com/api/productList");
		int statusCode = getStatusCode(response);

		// Check the response is OK:
		Assert.assertEquals(statusCode, 200, "Verify Status Code");
		ProductListC_Output_Pojo cartOutputPojo = response.as(ProductListC_Output_Pojo.class);
		ArrayList<DatumCategory> variation = cartOutputPojo.getData();

		for (DatumCategory variation_id : variation) {
			ArrayList<Variation> variations = variation_id.getVariations();
			for (Variation varientId : variations) {
				ArrayList<VariationOption> variation_option = varientId.getVariation_option();

				if (variation_option == null)
					break;
				for (VariationOption varprodId : variation_option) {

					if (varprodId.getProduct_id() == 37 && varprodId.getVariation_id() == 53) {
						productCatId = varprodId.getProduct_id();
						varientCatId = varprodId.getVariation_id();
						System.out.println("Matched Product and Variation:");
						System.out.println("Product ID   : " + varprodId.getProduct_id());
						System.out.println("Variation ID : " + varprodId.getVariation_id());
					}
				}

			}

		}

	}
	@Test(priority = 7)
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
		AddToCart_Input_Pojo cartInputPojo = new AddToCart_Input_Pojo(String.valueOf(productCatId),
				String.valueOf(varientCatId), "plus");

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

	@Test(priority = 8)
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

	@Test(priority = 9)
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
		AddUserAddress_Input_Pojo inputPojo = new AddUserAddress_Input_Pojo("Dheepa", "V", "8072196545", "Adyar", 33,
				3378, 101, "600093", "64/63 partap nagar", "home");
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

	@Test(priority = 10)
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

	@Test(priority = 11)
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
	
	@Test(priority = 17)
	public void cancelOrder() {
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);
		Header h3 = new Header("Content-Type", "application/json");
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

		CancelOrder_Input_Pojo itemInputPojo = new CancelOrder_Input_Pojo(String.valueOf(orderID));

		addPayload(itemInputPojo);

		// Send a request to add the address:
		Response response = addRequest("POST", "https://omrbranch.com/api/cancelOrder");
		int statusCode = getStatusCode(response);
		System.out.println("Response: " + response.getStatusCode());

		// Check the response is OK:
		Assert.assertEquals(statusCode, 200, "Verify Status Code");
		CancelOrder_Output_Pojo itemOutputPojo = response.as(CancelOrder_Output_Pojo.class);
		String message = itemOutputPojo.getMessage();
		System.out.println("CancelMessage: " + message);
	}

}
