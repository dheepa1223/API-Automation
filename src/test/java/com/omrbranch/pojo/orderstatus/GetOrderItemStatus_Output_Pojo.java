package com.omrbranch.pojo.orderstatus;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetOrderItemStatus_Output_Pojo {
	   public int status;
	    public String message;
	    public String currency;
	    public ProductsItemstatus products;
	    public ArrayList<Schedule> schedules;
	    public OrderStatus order;
}
