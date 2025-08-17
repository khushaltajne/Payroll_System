package com.java.oops.payroll_system;

public class Trainer
{
	private int trainerId;
	private String trainerName;
	private double basicSalary;
	private double HRAPer;
	private double DAPer;
	private int  batchCount;
	private double perkPerBatch;
	
	
	public Trainer(int trainerId, String trainerName, double basicSalary, double hRAper, double dAper, int batchCount,
			double perkPerBatch) {
		super();
		this.trainerId = trainerId;
		this.trainerName = trainerName;
		this.basicSalary = basicSalary;
		HRAPer = hRAper;
		DAPer = dAper;
		this.batchCount = batchCount;
		this.perkPerBatch = perkPerBatch;
	}
	
	public double calculateGrossSalary() 
	{
		double grossSalary = basicSalary +HRAPer +DAPer +(batchCount * perkPerBatch);
		return grossSalary;
	}

	@Override
	public String toString() {
		return "Trainer [trainerId=" + trainerId + ", trainerName=" + trainerName + ", GrossSalary="
				+ calculateGrossSalary() + "]";
	}
	
	
}
