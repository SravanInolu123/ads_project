package com.ADS.dto;
import com.ADS.entity.ProductStatus;

public class ProductDTO {
	private int id;
	private String name;
	private String status;
	private String employeeName;
	//getter for id
	public int getId() {
		return id;
	}
	//setter for id
	public void setId(int id) {
		this.id=id;
	}
	//getter for name
	public String getName() {
		return name;
	}
	//setter for name
	public void setName(String name) {
		this.name=name;
	}
	//getter for status
	public String getStatus() {
		return status;
	}
	//setter for status
	public void setStatus(String status) {
		this.status=status;
	}
	//getter for employeeName
	public String getEmployeeName() {
		return employeeName;
	}
	//setter for employeeName
	public void setEmployeeName(String employeeName) {
		this.employeeName=employeeName;
	}

}
