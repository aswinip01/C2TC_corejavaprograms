package com.tnsif.entityassignment;

public class Product {
	private int productId;
	private String productname;
	private double productprice;
	public int getProductId() {
		return productId;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}
	public String getProductname() {
		return productname;
	}
	public void setProductname(String productname) {
		this.productname = productname;
	}
	public double getProductprice() {
		return productprice;
	}
	@Override
	public String toString() {
		return "Product [productId=" + productId + ", productname=" + productname + ", productprice=" + productprice
				+ "]";
	}
	public void setProductprice(double productprice) {
		this.productprice = productprice;
	}
	

}
