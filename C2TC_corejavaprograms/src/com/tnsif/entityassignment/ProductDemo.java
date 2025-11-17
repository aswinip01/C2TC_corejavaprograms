package com.tnsif.entityassignment;

public class ProductDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Product p1=new Product();
        p1.setProductId(101);
        p1.setProductname("Laptop");
        p1.setProductprice(25000.0);
        System.out.println(p1);
        
        Product p2=new Product();
        p2.setProductId(101);
        p2.setProductname("Smartphones");
        p2.setProductprice(25000.0);
        System.out.println(p2);
        
        Product p3=new Product();
        p3.setProductId(101);
        p3.setProductname("Earpods");
        p3.setProductprice(2000.0);
        System.out.println(p3);
        
        
	}

}
