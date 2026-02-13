package com.testdocker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.testdocker.entity.Employee;
import com.testdocker.service.TestServiceInterface;

@RestController
@RequestMapping("api/v1/testdocker")
public class TestController {
	
	@Autowired
	private TestServiceInterface service;

	@GetMapping
	public List<Employee> getAll() {
		return service.getAll();
	}
	
	@PostMapping
	public String createProfile(@RequestBody Employee ee) {
		return service.createProfile(ee);
	}
}
