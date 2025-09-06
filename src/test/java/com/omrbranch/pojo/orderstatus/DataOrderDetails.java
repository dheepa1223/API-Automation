package com.omrbranch.pojo.orderstatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DataOrderDetails {
	public int id;
    public String order_no;
    public String duration;
}
