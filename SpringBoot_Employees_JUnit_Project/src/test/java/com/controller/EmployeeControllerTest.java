package com.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;


@SpringBootTest				//Loads full Spring context
@AutoConfigureMockMvc		//Enables MockMvc (fake HTTP client)
public class EmployeeControllerTest 
{

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testGetEmployee() throws Exception 
    {

        mockMvc.perform(get("/employee").accept(MediaType.APPLICATION_JSON))//API call
        			   //GET /employee   Accept:          application/json
       
                

                // ---------- STATUS ----------
                .andExpect(status().isOk())

                // ---------- CONTENT TYPE ----------
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))

                // ---------- JSON FIELDS ----------
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").exists())
                .andExpect(jsonPath("$.age").exists())
                .andExpect(jsonPath("$.gender").exists())

                // ---------- VALUES ----------
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Sai"))
                .andExpect(jsonPath("$.age").value(23))
                .andExpect(jsonPath("$.gender").value("Male"))

                // ---------- TYPES ----------
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.name").isString())
                .andExpect(jsonPath("$.age").isNumber())
                .andExpect(jsonPath("$.gender").isString())

                // ---------- EXTRA ----------
                .andExpect(jsonPath("$.name").isNotEmpty())
                .andExpect(jsonPath("$.age").value(org.hamcrest.Matchers.greaterThan(18)))
                .andExpect(jsonPath("$.gender").value(org.hamcrest.Matchers.equalToIgnoringCase("male")));
                        
    }
}
