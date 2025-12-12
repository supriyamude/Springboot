package com.dto;

import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.status.StatusData;

import com.entity.Todo.StatusVal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TodoDTO {
	private int id;
	private String title;
	private String description;
	private Date createdDate;
	private StatusVal status;
	private String email;

}
