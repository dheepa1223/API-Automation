package com.omrbranch.pojo.orderstatus;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeliveryAddress {
	public String apartment;
    public Object lat;
    public Object lng;
    public String address;
    public String zipcode;
    public String city;
    public String state;
    public String country;

}
