package com.service.impl;

import org.springframework.stereotype.Component;

import com.service.Engine;

@Component("Diesel")
public class DieselEngine implements Engine{

	@Override
	public String StartEngine(String type) {
		return "start engine of type : "+type;
	}

	
	

}
