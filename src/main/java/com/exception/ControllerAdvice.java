package com.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;

import com.dto.ErrorResponse;

@RestControllerAdvice
public class ControllerAdvice {

	@ExceptionHandler(TodoEmpty.class)
	public ResponseEntity<ErrorResponse> handleError(TodoEmpty ex){
		ErrorResponse exp=new ErrorResponse(
				HttpStatus.NO_CONTENT.value(),
				ex.getErrorMsg(),
				ex.getErrorCode(),
				ex.getMessage(),
				System.currentTimeMillis());
		return new ResponseEntity<>(exp,HttpStatus.valueOf(404));
	}
	 
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<Map<String,String>> handleexp(ResourceNotFoundException e){
		Map<String,String> errorIs=new HashMap<>();
		errorIs.put("error ", e.getMessage());
		return new ResponseEntity<>(errorIs,HttpStatus.valueOf(200));
	}
	
//	@ExceptionHandler(TodoEmpty.class)
//	public ResponseEntity<ErrorResponse> invalidFiled(TodoEmpty t){
//		ErrorResponse er=new ErrorResponse(
//				t.getMessage(),
//				HttpStatus.NO_CONTENT.value(),
//				t.getMessage(),
//				System.currentTimeMillis(),
//				t.getErrorCode()
//				);
//		return new ResponseEntity<>(er,HttpStatus.valueOf(200));
//	}
}
