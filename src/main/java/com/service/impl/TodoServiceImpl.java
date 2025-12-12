package com.service.impl;

import java.lang.module.ResolutionException;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.status.StatusData;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;

import com.dto.TodoDTO;
import com.entity.Todo;
import com.entity.Todo.StatusVal;
import com.exception.TodoEmpty;
import com.mapper.TodoMapper;
import com.repository.TodoRepo;
import com.service.TodoService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class TodoServiceImpl implements TodoService{
	
	private TodoRepo todorepo;
	
	
	@Override
	public TodoDTO addToList(TodoDTO todo) {
		if(todo.getStatus()==null) {
			todo.setStatus(StatusVal.Pending);
		}
		Todo listOfTast=TodoMapper.dtoToMapper(todo);
		Todo list1=todorepo.save(listOfTast);
		return TodoMapper.mapperToDto(list1);
	}


	@Override
	public List<TodoDTO> getallTodo() {
		List<Todo> listof=todorepo.findAll();
		return listof.stream().map((t1)->TodoMapper.mapperToDto(t1)).toList();
	}


	@Override
	public TodoDTO getallTodoById(int id) {
//		List<Todo> getting=todorepo.findAll();
//		for(Todo e:getting) {
//			if(e.getId()==id) {
//				return TodoMapper.mapperToDto(e);
//			}
//		}
//		return null;
		Todo listOfTa=todorepo.findById(id).orElseThrow(() -> new TodoEmpty(
                "Todo not found with id " + id,
                404,
                "No record exists in DB"
            ));
		return TodoMapper.mapperToDto(listOfTa);
	}


	@Override
	public boolean deleteById(int id) {
		Todo deleteby=todorepo.findById(id).orElseThrow(()->new ResourceAccessException("Msg should not be empty"));
		if(deleteby.getId()==id) {
			todorepo.deleteById(id);
			return true;
		}
		return false;
	}


	@Override
	public TodoDTO updateDetails(int id, String title, String description, StatusVal status) {
		// TODO Auto-generated method stub
		Todo gettingId=todorepo.findById(id).orElseThrow(()->new ResolutionException());
		gettingId.setTitle(title);
		gettingId.setDescription(description);
		gettingId.setStatus(null);
		todorepo.save(gettingId);
		return TodoMapper.mapperToDto(gettingId);
	}


	@Override
	public List<TodoDTO> updatebyStatus(StatusVal s) {
		List<Todo> getByStatus=todorepo.findAll();
		List<Todo> newList=new ArrayList<Todo>();
		for(Todo t:getByStatus) {
			if(t.getStatus()!=null&&t.getStatus().equals(s));
			newList.add(t);
		}
		return newList.stream().map((m)->TodoMapper.mapperToDto(m)).toList();
	}

}
