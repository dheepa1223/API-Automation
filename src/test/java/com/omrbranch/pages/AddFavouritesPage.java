package com.omrbranch.pages;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.pojo.categorylist.CategoryList_Output_Pojo;
import com.omrbranch.pojo.categorylist.ChildCatList;
import com.omrbranch.pojo.categorylist.Datum;
import com.omrbranch.pojo.favourite.GetUserFavourites_Output_Pojo;
import com.omrbranch.pojo.favourite.ManageUserFavourite_Input_Pojo;
import com.omrbranch.pojo.favourite.ManageUserFavourite_Output_Pojo;
import com.omrbranch.pojo.login.PostmanBasicAuthLogin_Output_Pojo;
import com.omrbranch.pojo.login.UserRole;
import com.omrbranch.pojo.productcategorylist.DatumCategory;
import com.omrbranch.pojo.productcategorylist.ProductListC_Input_Pojo;
import com.omrbranch.pojo.productcategorylist.ProductListC_Output_Pojo;
import com.omrbranch.pojo.productcategorylist.Variation;
import com.omrbranch.pojo.productcategorylist.VariationOption;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class AddFavouritesPage extends BaseClass{
	String logtoken;
	int productCatId;
	int varientCatId;
	int categoryListId;
	
  
//	@Test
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
	@Test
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
	@Test(priority=6)
	public void manageUserFavourite()
	{
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);
		Header h3 = new Header("Content-Type", "application/json");
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
		System.out.println("productCatId: " + productCatId);
		System.out.println("variantCatId: " + varientCatId);

		ManageUserFavourite_Input_Pojo inputPojo = new ManageUserFavourite_Input_Pojo(String.valueOf(productCatId),
				String.valueOf(varientCatId));

		addPayload(inputPojo);

		// Send a request to add the address:
		Response response = addRequest("POST", "https://omrbranch.com/api/manageUserFavourite");
		int statusCode = getStatusCode(response);
		String asPrettyString = getResBodyAsPrettyString(response);
		System.out.println(asPrettyString);

		// Check the response is OK:
		Assert.assertEquals(statusCode, 200, "Verify Status Code");
		ManageUserFavourite_Output_Pojo outputPojo = response.as(ManageUserFavourite_Output_Pojo.class);
		String message = outputPojo.getMessage();
		System.out.println("Response Message: " + message);
		// Check the message says "Address added successfully".
		//Assert.assertEquals(message, "Product added in your favorites", "Verify fav product added Successfully");

	}
	
	@Test(priority=7)
	public void getUserFavourite()
	{
		Header h1 = new Header("Accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);

		List<Header> listHeader = new ArrayList<>();
		listHeader.add(h1);
		listHeader.add(h2);

		Headers headers = new Headers(listHeader);
		addHeaders(headers);

		// AddReqType

		Response response = addRequest("GET", "https://omrbranch.com/api/getUserFavourites");
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);
		GetUserFavourites_Output_Pojo cartidOutputPojo = response.as(GetUserFavourites_Output_Pojo.class);
		String message = cartidOutputPojo.getMessage();
		System.out.println("fetch"+message);
	}

}
