package com.omrbranch.pojo.productcategorylist;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductListC_Output_Pojo {
	public int status;
    public String message;
    public String currency;
    public ArrayList<DatumCategory> data;
    public String banner;
    public int cart_count;
}
