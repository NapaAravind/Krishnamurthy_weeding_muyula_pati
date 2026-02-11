package com.napa.marriage.entities;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Person {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String villageName;
    private Double amount;
    private String paymentStatus;
    
    
    
	public Person() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Person(Long id, String name, String villageName, Double amount, String paymentStatus) {
		super();
		this.id = id;
		this.name = name;
		this.villageName = villageName;
		this.amount = amount;
		this.paymentStatus = paymentStatus;
	}
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getVillageName() {
		return villageName;
	}
	public void setVillageName(String villageName) {
		this.villageName = villageName;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public String getPaymentStatus() {
		return paymentStatus;
	}
	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}


	@Override
	public int hashCode() {
		return Objects.hash(amount, id, name, paymentStatus, villageName);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Person other = (Person) obj;
		return Objects.equals(amount, other.amount) && Objects.equals(id, other.id) && Objects.equals(name, other.name)
				&& Objects.equals(paymentStatus, other.paymentStatus) && Objects.equals(villageName, other.villageName);
	}


	@Override
	public String toString() {
		return "Person [id=" + id + ", name=" + name + ", villageName=" + villageName + ", amount=" + amount
				+ ", paymentStatus=" + paymentStatus + "]";
	}
	
	
    
    

}
