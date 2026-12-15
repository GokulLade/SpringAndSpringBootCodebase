package com.nt.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.nt.service.SeasonFinderService;

@Controller
public class SeasonFinderController {

	@Autowired
	private SeasonFinderService seasonFinderService;
	
	@RequestMapping("/")
	public String getHomePage() {
		return "home";
	}
	
	@RequestMapping("/season")
//	@RequestMapping("/")
	public String getSeasonName(Map<String,Object> map) {
		
		String season = seasonFinderService.getSeason();
		
		map.put("seasonName", season);
		
		return "season";
		
	}
	
}
