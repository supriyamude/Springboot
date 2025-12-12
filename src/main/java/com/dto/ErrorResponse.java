package com.dto;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@Getter
public class ErrorResponse {
		private int status;
	    private String message;
	    private int errorCode;
	    private String details;
	    private long timestamp;
}
