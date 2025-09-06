package com.omrbranch.pojo.orderstatus;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TrackOrder_Output_Pojo {
	public int status;
    public String message;
    public ArrayList<OrderStatusUp> order_status;
    public OrderDetail order;

}
