package com.omrbranch.pojo.searchproduct;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetSearchResult_Input_Pojo {
	public String category_id;
    public String id;
    public String type;
}
