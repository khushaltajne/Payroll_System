package com.java.oops.payroll_system;

public class Employee 
{
	private int employeeId;
	private String employeeName;
	private double basicSalary;
	private double HRAPer;
	private double DAPer;
	
	
	public Employee(int employeeId, String employeeName, double basicSalary, double hRAper, double dAper) {
		super();
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.basicSalary = basicSalary;
		HRAPer = hRAper;
		DAPer = dAper;
	}
	
	public double calculateGrossSalary() 
	{
		double grossSalary = basicSalary + HRAPer + DAPer;
		return grossSalary;
	}

	@Override
	public String toString() {
		return "Employee [employeeId=" + employeeId + ", employeeName=" + employeeName + ", basicSalary=" + basicSalary
				+ ", HRAPer=" + HRAPer + ", DAPer=" + DAPer + ", GrossSalary=" + calculateGrossSalary()
				+ "]";
	}

	
	
	
}
