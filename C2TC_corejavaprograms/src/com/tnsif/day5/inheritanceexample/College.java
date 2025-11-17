package com.tnsif.day5.inheritanceexample;

public class College {
	private String CollegeName;
	private String Location;
	public College(String collegeName, String location) {
		CollegeName = collegeName;
		Location = location;
	}
	@Override
	public String toString() {
		return "College [CollegeName=" + CollegeName + ", location=" + Location + "]";
	}
	public String getCollegeName() {
		return CollegeName;
	}
	public void setCollegeName(String collegeName) {
		CollegeName=collegeName;
	}
	public String getlocation() {
		return Location;
	}
	public void setlocation(String location) {
		Location=location;
	}

}
