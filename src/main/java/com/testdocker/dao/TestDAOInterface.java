package com.testdocker.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.testdocker.entity.Employee;

public interface TestDAOInterface extends JpaRepository<Employee, String> {

}
