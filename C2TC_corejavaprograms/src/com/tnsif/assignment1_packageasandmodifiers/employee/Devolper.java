package com.tnsif.assignment1_packageasandmodifiers.employee;

public class Devolper extends Employee {
	private String programminglanguage;

	public Devolper(String name, int id, double salary, String programminglanguage) {
		super(name, id, salary);
		this.programminglanguage = programminglanguage;
	}

	public String getProgramminglanguage() {
		return programminglanguage;
	}

	public void setProgramminglanguage(String programminglanguage) {
		this.programminglanguage = programminglanguage;
	}

	@Override
	public String toString() {
		return "Devolper [programminglanguage=" + programminglanguage + "name:"+super.getName()+"id:"+super.getId()+"salary:"+super.getSalary()+"]";
	}

}
