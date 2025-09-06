package com.omrbranch.pojo.favourite;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetUserFavourites_Output_Pojo {
    public int status;
    public String message;
    public ArrayList data;
    public int cart_count;
    public String currency;
}
