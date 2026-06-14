package com.api.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.api.Entity.StudentEntity;
import com.api.repository.Studentrepository;
import com.api.request.StudentRequest;
import com.api.request.studentreq;

@Service
public class Studentservice {
	@Autowired
	Studentrepository repo;
	public String AddStudent(StudentRequest req) {
		StudentEntity s=new StudentEntity();
		s.setRollno(req.getRollno());
		s.setName(req.getName());
		s.setGender(req.getGender());
		s.setMarks(req.getMarks());
		s.setGrade(req.getGrade());
		repo.save(s);
		
		return "Student Added Succesfsully";
	}
	
	public String findstudent(studentreq req) {
		Optional<StudentEntity> s=repo.findByRollnoAndName(req.getRollno(), req.getName());
		return "student"+req.getName();
	}

}
