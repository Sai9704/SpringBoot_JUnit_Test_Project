package com.service;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.model.Employee;

@SpringBootTest
public class EmployeeServieTest 
{
	@Autowired
	private EmployeeSevice employeeSevice;
	
	@Test
	void testGetEmployeeDetails()
	{
		Employee emp = employeeSevice.getEmployee();
		
		assertNotNull(emp);
		
		assertEquals(1, emp.getId());
		assertEquals("Sai", emp.getName());
		assertEquals(23, emp.getAge());
		assertEquals("Male", emp.getName());
		
		// ---------- BASIC ASSERTIONS ----------
        assertNotNull(emp, "Employee object should not be null");
        
        // Suggestion: also check class type
        assertTrue(emp instanceof Employee, "Object should be of type Employee");
        
        // ---------- FIELD VALIDATION ----------
        assertEquals(1, emp.getId(), "Employee ID should be 1");
        assertEquals("Sai", emp.getName(), "Employee name should be Sai");
        assertEquals(23, emp.getAge(), "Employee age should be 23");
        assertEquals("Male", emp.getGender(), "Employee gender should be Male");
        
        // ---------- STRING ASSERTIONS ----------
        assertNotNull(emp.getName(), "Name should not be null");
        assertFalse(emp.getName().isEmpty(), "Name should not be empty");
        assertTrue(emp.getName().startsWith("S"), "Name should start with S");
        assertTrue(emp.getName().endsWith("i"),"Name should ends with i");
        
        // ---------- CASE-INSENSITIVE CHECK ----------
        assertTrue(emp.getGender().equalsIgnoreCase("male"),"Gender should be male (case-insensitive)");
        
       // ---------- MULTIPLE ASSERTIONS TOGETHER ----------
        assertAll("Employee Complete Validation",
                () -> assertEquals(1, emp.getId()),
                () -> assertEquals("Sai", emp.getName()),
                () -> assertEquals(23, emp.getAge()),
                () -> assertEquals("Male", emp.getGender())
        );           
	}
}
