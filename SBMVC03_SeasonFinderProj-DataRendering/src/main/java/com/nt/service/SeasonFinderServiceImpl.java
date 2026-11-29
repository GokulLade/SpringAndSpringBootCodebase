package com.nt.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

@Service
public class SeasonFinderServiceImpl implements SeasonFinderService {

	@Override
	public String getSeason() {
		
		LocalDate date= LocalDate.now();
		int currentMonth = date.getMonthValue();
		
		if(currentMonth>=3 && currentMonth<=6)
			return "Summer";
		if(currentMonth>=6 && currentMonth<=9)
			return "Monsoon";
		
		return "Winter";
	}

}
