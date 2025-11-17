package com.tnsif.constructorassignment;

public class CustomerDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Customer c1=new Customer();
      c1.setId(1);
      c1.setCity("Villupuram");
      c1.setName("Aswini");
      System.out.println(c1);
      Customer c2=new Customer();
      System.out.println(c2);
      Customer c3=new Customer(99,"Hema","Pondicherry");//parameterized constructor
      System.out.println(c3);
      
	}

}
