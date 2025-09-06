package com.omrbranch.pojo.favourite;

import java.util.ArrayList;

import com.omrbranch.pojo.categorylist.Datum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ManageUserFavourite_Output_Pojo {
	 public int status;
	    public String message;
	    public ArrayList<DatumManage> data;
	    public int cart_count;
	    public String currency;
}
