package com.nt.service;

import java.util.List;

import com.nt.entity.Faculty;
import com.nt.entity.Student;

public interface ICollegeMgmtService {

	public String regDetailUsingFacultiesInfo(List<Faculty> list);
	public String regDetailUsingStudentInfo(List<Student> list);
	public List<Faculty> loadFacultiesAndThereStudent();
	public List<Student> loadStudentAndThereFaculties();
}
