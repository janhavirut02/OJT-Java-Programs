package janhavi;

public class ContractEmp extends Emp{
	private double hourlyRate;
	private int hoursWorked;

	ContractEmp(String name, int id,double hourlyRate, int hoursWorked) {
		super(name, id);
		// TODO Auto-generated constructor stub
		this.hourlyRate = hourlyRate;
		this.hoursWorked = hoursWorked;
	}
	
	@Override
	public double calculateSalary() {
		return hourlyRate * hoursWorked;
	}
	
	
	}

