package com.service.impl;

import org.springframework.stereotype.Component;

import com.service.Engine;

@Component("Electric")
public class ElectricEngine implements Engine{

	@Override
	public String StartEngine(String type) {
		return "started engine of type : "+type;
	}

}
