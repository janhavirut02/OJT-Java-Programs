package janhavi;

public class FullTimeEmp extends Emp{
	private double monthlySalary;
	private double bonus;
	
	FullTimeEmp(String name, int id,double monthlySalary,double bonus){
		super(name,id);
		this.monthlySalary = monthlySalary;
		this.bonus=bonus;
	}
	
	@Override
	public double calculateSalary() {
		return monthlySalary + bonus;
		
	}

}
