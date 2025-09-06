package com.omrbranch.pojo.orderstatus;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderStatus_Output_Pojo {
	   public int status;
	    public String message;
	    public String currency;
	    public Order order;
	    public ArrayList<ProductStatus> products;
	    public boolean cancel_allowed;
	    public boolean return_allowed;

}
