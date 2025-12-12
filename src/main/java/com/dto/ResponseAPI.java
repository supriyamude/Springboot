package com.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class ResponseAPI {

	String message;
	int updatedCount;
	
	public ResponseAPI(String msg) {
		super();
		this.message=msg;
	}
	
}
