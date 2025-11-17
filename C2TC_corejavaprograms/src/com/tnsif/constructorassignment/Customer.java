package com.tnsif.constructorassignment;

public class Customer {
private int id;
private String name;
private String city;
public Customer()
{
	this.id=102;
	this.name="Dharshini";
	this.city="Delhi";
}
//parameterized constructor
public Customer(int id,String name,String city)
{
	this.id=id;
	this.name=name;
	this.city=city;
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
public String getCity() {
	return city;
}
@Override
public String toString() {
	return "Customer [id=" + id + ", name=" + name + ", city=" + city + "]";
}
public void setCity(String city) {
	this.city = city;
}

}
