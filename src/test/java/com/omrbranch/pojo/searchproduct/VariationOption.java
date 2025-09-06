package com.omrbranch.pojo.searchproduct;

import java.util.ArrayList;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class VariationOption {
	 public int id;
	    public int product_id;
	    public int variation_id;
	    public String attribute_id;
	    public int attribute_value_id;
	    public String status;
	    public String created_at;
	    public String updated_at;
}
