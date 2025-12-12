package com.service.impl;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.service.Engine;

@Component("Petrol")
@Primary
public class PetrolEngine implements Engine {

	@Override
	public String StartEngine(String type) {
		return "started engine of type :"+type;
	}

	

}
