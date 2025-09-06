package com.omrbranch.pojo.createorder;

import java.util.ArrayList;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class AttributeOption {
	public int id;
    public int attribute_id;
    public String value;
    public String status;
    public String created_at;
    public String updated_at;
}
