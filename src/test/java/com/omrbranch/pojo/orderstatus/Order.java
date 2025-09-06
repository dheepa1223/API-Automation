package com.omrbranch.pojo.orderstatus;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {
	public String amount;
    public boolean wallet_show;
    public String wallet_amount;
    public String remaining_amount;
    public String order_no;
    public int id;

}
