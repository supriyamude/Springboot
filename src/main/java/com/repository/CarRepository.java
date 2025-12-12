package com.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entity.Car;

public interface CarRepository extends JpaRepository<Car, Integer>{

}
