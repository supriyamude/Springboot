package com.controller;

import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.status.StatusData;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dto.TodoDTO;
import com.entity.Todo;
import com.entity.Todo.StatusVal;
import com.exception.TodoEmpty;
import com.repository.TodoRepo;
import com.service.impl.TodoServiceImpl;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("TODO/")
public class TodoController {

	private TodoServiceImpl todoService;

	@PostMapping("/add")
	public ResponseEntity<TodoDTO> addToList(@RequestBody TodoDTO todo) {
		TodoDTO listOfTask = todoService.addToList(todo);

		return new ResponseEntity<>(listOfTask, HttpStatusCode.valueOf(200));
	}

	@GetMapping
	public ResponseEntity<List<TodoDTO>> getallTodo() {
		List<TodoDTO> getallList = todoService.getallTodo();
		return new ResponseEntity<>(getallList, HttpStatusCode.valueOf(200));
	}

	@GetMapping("/getbyId/{id}")
	public ResponseEntity<TodoDTO> getTodoById(@PathVariable("id") int id) {

		TodoDTO gettodo = todoService.getallTodoById(id);
		if (gettodo == null) {
			throw new TodoEmpty("exception occured", 404, "no data in db");
		}
		return new ResponseEntity<>(gettodo, HttpStatusCode.valueOf(200));
	}

	@DeleteMapping("/todo/{id}")
	public ResponseEntity<String> deleteBy(@PathVariable("id") int id) {
		if (todoService.deleteById(id)) {
			return new ResponseEntity<>("No content", HttpStatus.NO_CONTENT);
		}
		return new ResponseEntity<>("", HttpStatus.NOT_FOUND);
	}

	@PutMapping("/updateTodo/{id}")
	public void updateTodoById(@PathVariable int id, @RequestParam("title") String title,
			@RequestParam("description") String description, @RequestParam("status") StatusVal status) {
		todoService.updateDetails(id, title, description, status);
	}
	
	@GetMapping("/getByStatus/")
	public ResponseEntity<List<TodoDTO>> getdTOByStatus(@RequestParam(required = true) StatusVal status) {
		List<TodoDTO> t=new ArrayList<>();
		try {
		    if (status == null) {
		        throw new TodoEmpty("Status cannot be null", 400, "Validation failed");
		    }
		    t = todoService.updatebyStatus(status);
		}
		catch (TodoEmpty e) {
		    System.out.println("Custom exception occurred: " + e.getMessage());
		}
		return new ResponseEntity<>(t,HttpStatusCode.valueOf(200));
	}	
	
}
