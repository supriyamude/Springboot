package com.service;

import java.util.List;

import org.apache.logging.log4j.status.StatusData;

import com.dto.TodoDTO;
import com.entity.Todo.StatusVal;

public interface TodoService {
	
	public TodoDTO addToList(TodoDTO todo);
	public List<TodoDTO> getallTodo();
	public TodoDTO getallTodoById(int id);
	public boolean deleteById(int id);
	public TodoDTO updateDetails(int id,String title,String description,StatusVal status);
	public List<TodoDTO> updatebyStatus(StatusVal s);

}
