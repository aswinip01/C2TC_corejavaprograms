package com.tnsif.day6assignment;

public class Student extends Person {
private int id;
private String course;

public Student(String name, int age, String city, int id, String course) {
	super(name, age, city);
	this.id = id;
	this.course = course;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getCourse() {
	return course;
}
public void setCourse(String course) {
	this.course = course;
}
@Override
public String toString() {
	return "Student [id=" + id + ", course=" + course + "]";
}

}
