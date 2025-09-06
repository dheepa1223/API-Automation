package com.omrbranch.pojo.profile;

import com.omrbranch.pojo.orderstatus.Calendar;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProfilePicture_Output_Pojo {
	 public int status;
	    public String message;
	    public DataProfile data;
	    public int cart_count;
}
