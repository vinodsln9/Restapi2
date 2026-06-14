package com.api.request;

public class StudentRequest {
	private String name;
	private long Rollno;
	private String gender;
	private int marks;
	private String Grade;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public long getRollno() {
		return Rollno;
	}
	public void setRollno(long rollno) {
		Rollno = rollno;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	public String getGrade() {
		return Grade;
	}
	public void setGrade(String grade) {
		Grade = grade;
	}
	

}
