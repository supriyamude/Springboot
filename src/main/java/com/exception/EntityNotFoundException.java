package com.exception;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
public class EntityNotFoundException extends RuntimeException{
	
	private String classname;
	private int lineNo;
	private String error;
	private LocalDate date;
	
	
	public EntityNotFoundException(String a,int b,String c,LocalDate ld) {
	super("Time stamp"+ld+"classname "+a+" at line NO "+b+"error is :");
	this.classname=a;
	this.lineNo=b;
	this.error=c;
	this.date=ld;
	}
	
}
