package com.omrbranch.stepdefinition;
import java.util.ArrayList;
import java.util.List;
import org.junit.Assert;
import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoints.Endpoints;
import com.omrbranch.globaldatas.GlobalDatas;
import com.omrbranch.pojo.address.AddUserAddress_Input_Pojo;
import com.omrbranch.pojo.address.DeleteUserAddress_Input_Pojo;
import com.omrbranch.pojo.address.GetUserAddress_Output_Pojo;
import com.omrbranch.pojo.address.UpdateUserAddress_Input_Pojo;
import com.omrbranch.pojo.address.UpdateUserAddress_Output_Pojo;
import com.omrbranch.pojo.city.CityList;
import com.omrbranch.pojo.city.CityList_Input_Pojo;
import com.omrbranch.pojo.city.CityList_Output_Pojo;
import com.omrbranch.pojo.city.StateList;
import com.omrbranch.pojo.city.StateList_Output_Pojo;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

public class TC002_Address extends BaseClass
{
	

	@Given("User add header  for to get CityList")
	public void user_add_header_for_to_get_city_list() {
	    addHeader("accept","application/json");
	    addHeader("Content-Type","application/json");
	    
	}
	@When("User add request body state id for  get city list")
	public void user_add_request_body_state_id_for_get_city_list() {
		CityList_Input_Pojo payload = new CityList_Input_Pojo(String.valueOf(GlobalDatas.stateId));
	    addPayload(payload);
	}
	    
	
	@When("User send {string} request for CityList endpoint")
	public void user_send_request_for_city_list_endpoint(String RequestType) {
		 Response response = addRequest(RequestType, Endpoints.CITY_URL);
		 GlobalDatas.setResponse(response);
	    
	}

	
	@Then("User verify the cityList response message matches {string} and saved city id")
	public void user_verify_the_city_list_response_message_matches_and_saved_city_id(String expectedCityName) {
	    CityList_Output_Pojo cityListOutput = response.as(CityList_Output_Pojo.class);

	    // Optional: Check API message is OK
	    String actualMessage = cityListOutput.getMessage();
	    Assert.assertEquals("Verify message", "OK", actualMessage);

	    // Find expected city in data
	    List<CityList> cityList = cityListOutput.getData();
	    boolean found = false;

	    for (CityList eachCity : cityList) {
	        if (eachCity.getName().equals(expectedCityName)) {
	            GlobalDatas.cityId = eachCity.getId();
	            System.out.println("Saved City ID: " + GlobalDatas.cityId);
	            found = true;
	            break;
	        }
	    }

	    // Assert city found
	    Assert.assertTrue("Expected city not found in the response", found);
	}

	

	@Given("User add headers for to StateList")
	public void user_add_headers_for_to_state_list() {
	    
	    addHeader("accept","application/json");
	}
	@When("User send {string} request for StateList endpoint")
	public void user_send_request_for_state_list_endpoint(String RequestType) {
		Response response = addRequest(RequestType, Endpoints.STATELIST_URL);
		GlobalDatas.setResponse(response);
	}

	@Then("User should verify the stateList response message matches {string} and saved state id")
	public void user_should_verify_the_state_list_response_message_matches_and_saved_state_id(String expectedStateName) {
	    StateList_Output_Pojo stateListOutput = response.as(StateList_Output_Pojo.class);

	    // Optional: Still verify message is OK if needed
	    String actualMessage = stateListOutput.getMessage();
	    Assert.assertEquals("Verify message", "OK", actualMessage);

	    // Loop to find the expected state name
	    ArrayList<StateList> stateList = stateListOutput.getData();
	    boolean found = false;

	    for (StateList eachStateList : stateList) {
	        String stateName = eachStateList.getName();
	        if (stateName.equals(expectedStateName)) {
	            GlobalDatas.stateId = eachStateList.getId();
	            System.out.println("Saved State ID: " + GlobalDatas.stateId);
	            found = true;
	            break;
	        }
	    }

	    // Assert that state was found
	    Assert.assertTrue("Expected state not found in the response", found);
	}


	

	@Given("User add Headers and Bearer authorization for accessing Get address endpoints")
	public void user_add_headers_and_bearer_authorization_for_accessing_get_address_endpoints() {
		addHeader("accept", "application/json");
		addHeader("Authorization", "Bearer " + GlobalDatas.getLogtoken());
		
	    
	}
	@When("User Send {string} request for GetUserAddress endpoint")
	public void user_send_request_for_get_user_address_endpoint(String RequestType) {
	    Response response = addRequest(RequestType,Endpoints.GETADDRESS_URL);
	    GlobalDatas.setResponse(response);
	}
	@Then("User verify the GetUserAddress response message matches {string}")
	public void user_verify_the_get_user_address_response_message_matches(String expectedMessage) {
		  Response response = GlobalDatas.getResponse();

		    
			 //   System.out.println("Response Body:\n" + response.prettyPrint());

			   
			    GetUserAddress_Output_Pojo outputUserAddress = response.as(GetUserAddress_Output_Pojo.class);
			    String actualMessage = outputUserAddress.getMessage();

			    System.out.println("Actual Message: " + actualMessage);

			   
			    Assert.assertEquals("Verify success message", expectedMessage, actualMessage);
			    List<String> types = response.jsonPath().getList("data.address_type");
			    List<Integer> ids = response.jsonPath().getList("data.id");

			    for (int i = 0; i < types.size(); i++) {
			        if ("home".equalsIgnoreCase(types.get(i))) {
			            GlobalDatas.address_idd = String.valueOf(ids.get(i));
			            break;
			        }
			    }
			    System.out.println("Saved Address ID: " + GlobalDatas.address_idd);
	    
	}




	@Given("User add header and bearer authorization for accessing address endpoints")
	public void user_add_header_and_bearer_authorization_for_accessing_address_endpoints() {
		addHeader("accept", "application/json");
        addHeader("Content-Type", "application/json");
        addHeader("Authorization", "Bearer " + GlobalDatas.logtoken);

	    
	}
	@When("User add request body for address id")
	public void user_add_request_body_for_address_id() {
		 DeleteUserAddress_Input_Pojo payload = new DeleteUserAddress_Input_Pojo(GlobalDatas.address_idd);
		    addPayload(payload);
	    
	}
	@When("User Send {string} request for DeleteAddress endpoint")
	public void user_send_request_for_delete_address_endpoint(String RequestType) {
		 Response response = addRequest(RequestType,Endpoints.DELETE_URL);
		    GlobalDatas.setResponse(response);
	    
	}
	@Then("User verify the DeleteAddress response message matches {string}")
	public void user_verify_the_delete_address_response_message_matches(String expectedMessage) {
	    
		String message = response.jsonPath().getString("message");
	    Assert.assertEquals("Verify delete message",expectedMessage,message);

	    System.out.println("Deleted Address ID: " + GlobalDatas.address_idd);
	}



	@When("User add request body to update new address {string},{string},{string},{string},{string},{string},{string},{string},{string},and \"Home\"")
	public void user_add_request_body_to_update_new_address_and_home(String first_name, String last_name, String mobile,
	                                                                  String state, String city, String country,
	                                                                  String zipcode, String address,
	                                                                  String address_type) {
	    UpdateUserAddress_Input_Pojo input = new UpdateUserAddress_Input_Pojo(
	        GlobalDatas.getAddress_idd(),    
	        first_name,
	        last_name,
	        mobile,
	        state,
	        GlobalDatas.getStateId(),        
	        GlobalDatas.getCityId(),          
	        Integer.parseInt(country),       
	        zipcode,
	        address,
	        address_type
	    );
	    addPayload(input);  
	}

	@When("User send {string} request for update addUserAddress endpoint")
	public void user_send_request_for_update_add_user_address_endpoint(String requestType) {
		Response response = addRequest(requestType, Endpoints.UPDATEADDRESS_URL);
	    GlobalDatas.setResponse(response);
	}
	@Then("User verify the update address response message matches {string}")
	public void user_verify_the_update_address_response_message_matches(String expectedMessage) 
	{
		UpdateUserAddress_Output_Pojo output = response.as(UpdateUserAddress_Output_Pojo.class);
	  
		 String actualMessage =  output.getMessage();
		    System.out.println("Response Message: " + actualMessage);
		    Assert.assertEquals(actualMessage, expectedMessage, "Verify update address message");
	}



	@When("User add request body for add new address {string},{string},{string},{string},{string},{string},{string},{string},{string},{string}")
	public void user_add_request_body_for_add_new_address(String first_name, String last_name, String mobile, String apartment,
	                                                      String state, String city, String country, String zipcode,
	                                                      String address, String address_type) {
	    // Convert country to int (assuming it comes as a string number like "101")
	   

	    // Construct input pojo using IDs from GlobalDatas for state and city
	    AddUserAddress_Input_Pojo addAddressInput = new AddUserAddress_Input_Pojo(
	            first_name,
	            last_name,
	            mobile,
	            apartment,
	            GlobalDatas.getStateId(),  
	            GlobalDatas.getCityId(),   
	            Integer.parseInt(country),
	            zipcode,
	            address,
	            address_type
	    );

	    // Add the payload to request
	    addPayload(addAddressInput);
	}








}
