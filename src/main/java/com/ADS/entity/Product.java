package com.ADS.entity;
import jakarta.persistence.Entity;


import jakarta.persistence.EnumType;
import  jakarta .persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Min;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import com.ADS.entity.ProductStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity

public class Product {

	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@NotBlank
	private String name;
	@Min(1)
	private double price;
	@NotBlank
	private String category;
	@Min(1)
	private int quantity;
	@Enumerated(EnumType.STRING)
	private ProductStatus status=ProductStatus.ASSIGNED;
	@ManyToOne
	@JoinColumn(name="employee_id")
	@JsonIgnore
	private Employee employee;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id=id;
		
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name=name;
		
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price=price;
		
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category=category;
		
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity=quantity;
		
	}
	public ProductStatus getStatus() {
		return status;
	}
	public void setStatus(ProductStatus status) {
		this.status=status;
		
		
	}
	public Employee getEmployee() {
		return employee;
	}
	public void setEmployee(Employee employee) {
		this.employee = employee;
	}
	
	

}
