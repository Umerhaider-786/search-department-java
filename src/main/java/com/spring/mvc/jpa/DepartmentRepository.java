package com.spring.mvc.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

//Author: Umer Haider
//Week 5: Spring Boot JPA
//Date: 05-Oct-25

// Repository interface for Department entity.
public interface DepartmentRepository extends JpaRepository<Department, Integer>{
}
