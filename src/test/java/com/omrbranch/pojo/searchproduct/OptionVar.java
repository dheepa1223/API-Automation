package com.omrbranch.pojo.searchproduct;

import java.util.ArrayList;

import com.omrbranch.pojo.cartitems.AttributeOption;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OptionVar {
	public int id;
    public int product_id;
    public int variation_id;
    public String attribute_id;
    public int attribute_value_id;
    public String status;
    public String created_at;
    public String updated_at;
    public AttributeOption attribute_option;
}
