package com.mapper;

import com.dto.TodoDTO;
import com.entity.Todo;


public class TodoMapper {
	
	public static TodoDTO mapperToDto(Todo todo) {
		return new TodoDTO(
				todo.getId(),
				todo.getTitle(),
				todo.getDescription(),
				todo.getCreatedDate(),
				todo.getStatus(),
				todo.getEmail());
	}
	
	public static Todo dtoToMapper(TodoDTO todo) {
		return new Todo(
				todo.getId(),
				todo.getTitle(),
				todo.getDescription(),
				todo.getCreatedDate(),
				todo.getStatus(),
				todo.getEmail());
	}

}
