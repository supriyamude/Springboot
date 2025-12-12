package com.service.impl;
import java.util.*;
public class EventService {
	
	
	public String getuserByPhoneNumber(int number,String name){
		EventDto event=new EvenDto;
		EventDto user=evenrepo.finduserById(number);
		if(user!=null) {
			System.out.println("User already exists");
		}
		else {
			try {
			event.setnumber(number);
			event.setname(name);
			evenrepo.save(event);
			System.out.println("added user");
			}
			catch(Exception e) {
				if(user!=null) {
					
				}
				System.out.println(e);
			}
		}
		
	}

}
