package com.tnsif.day5.inheritanceexample;

public class Student extends College {
	private int id;
	private String name;
	private String course;
	//PARAMETERIZED CONSTRUCTOR
	public Student(String collegeName, String location, int id, String name, String course) {
		super(collegeName, location);//CALLING BASE CLASS CONSTRUCTOR
		this.id = id;
		this.name = name;
		this.course = course;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCourse() {
		return course;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", course=" + course + "CollegeName:"+super.getCollegeName()+"Location:"+super.getlocation()+"]";
	}
	public void setCourse(String course) {
		this.course = course;
	}

}
