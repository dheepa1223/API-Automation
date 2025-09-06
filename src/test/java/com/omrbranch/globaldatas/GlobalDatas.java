package com.omrbranch.globaldatas;

import io.restassured.response.Response;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GlobalDatas {
 private static Response response;

public static String logtoken;
public static String address_idd;
public static  int stateId;
public static  int cityId;
int productId;
int categoryId;
int variationId;
String cartId;
int productitemNo;
String scheduleStatus;
String order_no;
int orderID;
int trackOrderStatus; 
int categoryListId;
int productCatId;
int varientCatId;
public static String getLogtoken() {
	return logtoken;
}
public static void setLogtoken(String logtoken) {
	GlobalDatas.logtoken = logtoken;
}
public static String getAddress_idd() {
	return address_idd;
}
public static void setAddress_idd(String address_idd) {
	GlobalDatas.address_idd = address_idd;
}
public static int getStateId() {
	return stateId;
}
public static void setStateId(int stateId) {
	GlobalDatas.stateId = stateId;
}
public static int getCityId() {
	return cityId;
}
public static void setCityId(int cityId) {
	GlobalDatas.cityId = cityId;
}
public static Response getResponse() {
	return response;
}
public static void setResponse(Response response) {
	GlobalDatas.response = response;
}



}
