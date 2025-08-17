package com.java.oops.payroll_system;

public class Manager 
{
	private int managerId;
	private String managerName;
	private double basicSalary;
	private double HRAPer;
	private double DAPer;
	private double projectAllowance;
	
	
	public Manager(int managerId, String managerName, double basicSalary, double hRAper, double dAper,
			double projectAllowance) {
		super();
		this.managerId = managerId;
		this.managerName = managerName;
		this.basicSalary = basicSalary;
		HRAPer = hRAper;
		DAPer = dAper;
		this.projectAllowance = projectAllowance;
	}
	
	public double calculateGrossSalary() 
	{
		double grossSalary =basicSalary + HRAPer + DAPer + projectAllowance;
		return grossSalary;
	}

	@Override
	public String toString() {
		return "Manager [managerId=" + managerId + ", managerName=" + managerName + ", GrossSalary="
				+ calculateGrossSalary() + "]";
	}
	
	
}
