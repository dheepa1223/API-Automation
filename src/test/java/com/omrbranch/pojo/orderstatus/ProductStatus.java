package com.omrbranch.pojo.orderstatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductStatus {
	public int id;
    public String image;
    public String medium_image;
    public String name;
    public String price;
    public String special_price;

}
