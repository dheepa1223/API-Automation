package com.omrbranch.pojo.orderstatus;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderDetail {
	public int order_id;
    public String order_no;
    public String delivery_time;
    public DeliveryAddress delivery_address;
    public String current_date;
    public String scheduled;
    public String status;

}
