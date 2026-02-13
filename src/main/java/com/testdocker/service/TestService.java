package com.testdocker.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.testdocker.dao.TestDAOInterface;
import com.testdocker.entity.Employee;

import jakarta.transaction.Transactional;


@Service
@Transactional
public class TestService implements TestServiceInterface {

	@Autowired
	private TestDAOInterface dao;
	
	@Override
	@Cacheable(value = "employees")
	public List<Employee> getAll() {
		// TODO Auto-generated method 
		System.out.println("Fetching form MySQL...");
		return dao.findAll();
	}

	@Override
	public String createProfile(Employee ee) {
		dao.save(ee);
		return "Employee saved";
	}

}
