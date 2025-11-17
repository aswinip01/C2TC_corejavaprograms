package com.tnsif.functionalintefaceexample;

public class Executor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Aritmetic c1=new Aritmetic();
c1.calculateTesting(55,22);
calculate c2=new calculate() {
	public void calculateTesting(int a,int b) {
		System.out.println("Subraction:"+(a-b));
	}
	
};
c2.calculateTesting(10,20);
//lambda expression
calculate c3=(n,m)->{System.out.println("multiply:"+n*m)
	;};
	c3.calculateTesting(23, 5);
}
}