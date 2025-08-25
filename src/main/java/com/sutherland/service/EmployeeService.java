package com.sutherland.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sutherland.beans.Employee;

@Service
public class EmployeeService {
	static List<Employee> emplist;
	static {
		emplist= Arrays.asList(new Employee(100,"ananth",5000),
		new Employee(101,"sandeep",10000),
		new Employee(99,"sumit",7000));
	}
	public List<Employee> getEmployeeList(){
		return emplist;
	}

}
