package com.nt.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class DataRenderingController {

	@RequestMapping("/home")
	public String getHomePage(Map<String, Object> map) {
		
		System.out.println(map.getClass());
		
		map.put("Name", "Gokul");
		map.put("Age", 23);
		
		return "welcome";
	}
	
}
