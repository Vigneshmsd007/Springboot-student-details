package com.example.demo.Entity;


import jakarta.persistence.Column;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.*;

@Entity
@Table(name="std_details")
public class Rpentity {

	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE)
	@Column(name="s_no")
	private int s_no;
	
	@Column(name="name")
	private String name;
	
	@Column(name="department")
	private String department;

	public int getS_no() {
		return s_no;
	}

	public void setS_no(int s_no) {
		this.s_no = s_no;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}
	
	
	
	
	

	
}
