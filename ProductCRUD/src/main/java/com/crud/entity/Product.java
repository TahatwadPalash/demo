package com.crud.entity;

import javax.persistence.Entity;
import javax.persistence.Id;


@Entity
public class Product {

	
	public Product() {
		System.out.println("default");
	}
	@Id
	Long ProductID;
	String ProductName;
	String ProductCat;

	public Product(Long prdouctID, String productName, String productCat) {
		super();
		ProductID = prdouctID;
		ProductName = productName;
		ProductCat = productCat;
	}

	public Long getPrdouctID() {
		return ProductID;
	}

	public void setPrdouctID(Long prdouctID) {
		ProductID = prdouctID;
	}

	public String getProductName() {
		return ProductName;
	}

	public void setProductName(String productName) {
		ProductName = productName;
	}

	public String getProductCat() {
		return ProductCat;
	}

	public void setProductCat(String productCat) {
		ProductCat = productCat;
	}

	/*
	 * @Override public String toString() { return "Product [PrdouctID=" + PrdouctID
	 * + ", ProductName=" + ProductName + ", ProductCat=" + ProductCat + "]"; }
	 */

}
