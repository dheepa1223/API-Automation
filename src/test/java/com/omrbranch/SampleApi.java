package com.omrbranch;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;


public class SampleApi {
//	  // GET API Test
//    @Test
//    public void testGetHotels() {
//        RestAssured.baseURI = "https://jsonplaceholder.typicode.com/users";
//
//        Response res = RestAssured.given()
//                .queryParam("location", "Chennai")
//                .when()
//                .get("/searchHotels");
//
//        // Basic checks
//        Assert.assertEquals(res.getStatusCode(), 200, "Status code check failed");
//        Assert.assertTrue(res.getTime() < 2000, "Response took too long");
//        Assert.assertTrue(res.jsonPath().getList("hotels").size() > 0, "No hotels found");
//    }
//
//    // POST API Test
//    @Test
//    public void testCreateBooking() {
//        RestAssured.baseURI = "https://api.example.com";
//
//        String requestBody = "{ \"name\": \"Dheepa\", \"hotel\": \"Taj\", \"nights\": 2 }";
//
//        Response res = RestAssured.given()
//                .header("Content-Type", "application/json")
//                .body(requestBody)
//                .when()
//                .post("/bookHotel");
//
//        // Basic checks
//        Assert.assertEquals(res.getStatusCode(), 201, "Booking creation failed");
//        Assert.assertEquals(res.jsonPath().getString("bookingStatus"), "Confirmed");
//    }
	
	
	

	    @Test
	    public void testGetUsers() {
	        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

	        Response res = RestAssured
	                .given()
	                .when()
	                .get("/users");

	        System.out.println("Response: " + res.getBody().asPrettyString());
	        Assert.assertEquals(res.getStatusCode(), 200);
	    }
	}


