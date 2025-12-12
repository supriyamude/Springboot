package com.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
public class TodoEmpty extends RuntimeException{
	private final int errorCode;
	private final String errorMsg;
	
	public TodoEmpty(String err,int error,String msg) {
		super(err);
		this.errorCode=error;
		this.errorMsg=msg;
	}
//	public TodoEmpty(String msg){
//		super(msg);
//	}
	

}
