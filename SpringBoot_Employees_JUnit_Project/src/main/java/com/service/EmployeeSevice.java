package com.service;

import org.springframework.stereotype.Service;

import com.model.Employee;

@Service
public class EmployeeSevice 
{
	public Employee getEmployee()
	{
		return new Employee(1, "Sai", 23, "Male");
	}
}
