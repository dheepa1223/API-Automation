package com.omrbranch.pojo.orderstatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetAllOrderDatum {
	 public int id;
	    public String order_no;
	    public String amount;
	    public boolean wallet_show;
	    public String wallet_amount;
	    public String remaining_amount;
	    public String duration;
}
