package com.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entity.Todo;

public interface TodoRepo extends JpaRepository<Todo,Integer>{

}
