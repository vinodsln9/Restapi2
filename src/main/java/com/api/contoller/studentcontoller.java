package com.api.contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.request.StudentRequest;
import com.api.request.studentreq;
import com.api.service.Studentservice;

import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/Student")
public class studentcontoller {
	@Autowired
	Studentservice serv;
	@PostMapping("/add")
	public String addStudent(@RequestBody StudentRequest request) {
		System.out.println(request.getName()+request.getRollno());
		
		return serv.AddStudent(request);
	}
	@GetMapping("/find")
	public String findStudent(studentreq req) {
		return serv.findstudent(req);
	}

}
