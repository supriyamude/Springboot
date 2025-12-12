package com.exception;

public class MethodArgumentNotValidException extends RuntimeException{
	private String errorMsg;
	
	
	public MethodArgumentNotValidException(String msg) {
		super(msg);
		this.errorMsg=msg;
	}

}
