package com.gl.formdatabinding.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.gl.formdatabinding.Model.Student;

@Controller
public class StudentController {

    @GetMapping("/")
    public String getHomePage(){
        return "index";
    }
    
    @GetMapping("/register")
    public String getForm(@ModelAttribute Student student) {
    	return "register_form";
    }
    
    @PostMapping("/register")
    public String getResult(Map<String, Object> map, @ModelAttribute Student student) {
    	
    	System.out.println(student);
    	
    	if(student.getStudMark() == null || student.getStudMark() < 75)
    		map.put("result", "Fail");
    	else 
    		map.put("result", "Pass");
    	
    	return "result";
    }

}
