package com.nt.runner;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.Faculty;
import com.nt.service.ICollegeMgmtService;

@Component
public class ManyToManyRunner implements CommandLineRunner {

	@Autowired
	private ICollegeMgmtService clgService;

	@Override
	public void run(String... args) throws Exception {
//		try {
//			// Student class object
//			Student s1 = new Student("Gokul", "Hyd", "Java");
//			Student s2 = new Student("Ram", "Pune", ".Net");
//			Student s3 = new Student("Chetan", "MP", "Cpp");
//
//			// Faculty class object
//			Faculty f1 = new Faculty("Ravi", "Hyd", "Java");
//			Faculty f2 = new Faculty("Kishor", "Pune", "Cpp");
//
//			// Assign Student to Faculty
//			f1.getStudents().add(s1);
//			f1.getStudents().add(s2);
//			f2.getStudents().add(s1);
//			f2.getStudents().add(s2);
//			f2.getStudents().add(s3);
//
//			// Assign Faculty to Student
//			s1.getFaculties().add(f1);
//			s1.getFaculties().add(f2);
//			s2.getFaculties().add(f1);
//			s2.getFaculties().add(f2);
//			s3.getFaculties().add(f2);
//
//			// Invoke service method
//			String msg = clgService.regDetailUsingFacultiesInfo(Arrays.asList(f1, f2));
//			System.out.println(msg);
//
//		} catch (Exception e) {
//				e.printStackTrace();
//		}

//		try {
//
//			// Student class object
//			Student s1 = new Student("Gokul1", "Hyd", "Java");
//			Student s2 = new Student("Ram1", "Pune", ".Net");
//			Student s3 = new Student("Chetan1", "MP", "Cpp");
//
//			// Faculty class object
//			Faculty f1 = new Faculty("Ravi1", "Hyd", "Java");
//			Faculty f2 = new Faculty("Kishor1", "Pune", "Cpp");
//			
//			//Assign Student to faculty
//			f1.getStudents().add(s1); f1.getStudents().add(s2);
//			f2.getStudents().add(s3); f2.getStudents().add(s1);
//			
//			//Assign faculty to Student
//			s1.getFaculties().add(f1); s1.getFaculties().add(f2);
//			s2.getFaculties().add(f1); 
//			s3.getFaculties().add(f2);
//			
//			//Invoke the Bussiness method
//			String msg = clgService.regDetailUsingStudentInfo(Arrays.asList(s1,s2,s3));
//			System.out.println(msg);
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		
		
//		try {
//			clgService.loadFacultiesAndThereStudent().forEach(f->{
//				System.out.println("Faculties: "+f);
//				Set<Student> students = f.getStudents();
//				students.forEach(s->{System.out.println(s);});
//			});
//			
//		}
//		catch(Exception e) {
//			e.printStackTrace();
//		}
		
		
		try {
			clgService.loadStudentAndThereFaculties().forEach(s->{
				System.out.println("Student :"+s);
				Set<Faculty> fs=s.getFaculties();
				fs.forEach(System.out::println);
			});
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
