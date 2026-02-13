package com.testdocker.service;

import java.util.List;

import com.testdocker.entity.Employee;

public interface TestServiceInterface {

	List<Employee> getAll();

	String createProfile(Employee ee);

}
