package com.example.model;

import java.util.ArrayList;
import java.util.List;

public class Employee {
	private int id;
	private String firstName;
	private String lastName;
	private double salary;
	private Integer managerId; // can be null if no manager
	private List<Employee> reportees = new ArrayList<>();
	private Double reporteeAvgSalary = 0.0;
	private int levelsToTop = 0;



	// Constructor
	public Employee(int id, String firstName, String lastName, double salary, Integer managerId) {
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.salary = salary;
		this.managerId = managerId;
	}

	// Getters and setters (optional)
	public int getId() {
		return id;
	}

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public double getSalary() {
		return salary;
	}

	public Integer getManagerId() {
		return managerId;
	}

	public List<Employee> getReportees() {
		return reportees;
	}

	public void setReportees(List<Employee> reportees) {
		this.reportees = reportees;
	}
	
	public Double getReporteeAvgSalary() {
		return reporteeAvgSalary;
	}

	public void setReporteeAvgSalary(Double reporteeAvgSalary) {
		this.reporteeAvgSalary = reporteeAvgSalary;
	}
	
	public int getLevelsToTop() {
		return levelsToTop;
	}

	public void setLevelsToTop(int levelsToTop) {
		this.levelsToTop = levelsToTop;
	}
	
	@Override
	public String toString() {
		return String.format("%d, %s %s, $%.2f, Manager: %s,%s , $%.2f, %s", id, firstName, lastName, salary,
				managerId == null ? "None" : managerId.toString(), reportees.toString(), reporteeAvgSalary, levelsToTop );
	}

	
}
