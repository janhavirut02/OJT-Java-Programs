package janhavi;

public abstract class Emp {
		
		protected String name;
		protected int id;
		Emp (String name,int id){
			this.name = name;
			this.id= id;
		}
	    public abstract double calculateSalary();
	    
	    public void displayDetails() {
	    	System.out.println("emp id" + id);
	    	System.out.println("emp name : " + name);
	    	System.out.println("salary" + calculateSalary() );
	    	
	    }
	    
	}


