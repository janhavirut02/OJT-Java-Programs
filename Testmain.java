package janhavi;

public class Testmain {
		public static void main (String[]arg) {
			Emp e = new FullTimeEmp("janhavi",1,50000,5000);
			Emp e2 = new ContractEmp("heetisha",2,60000,5000);
			
			e.displayDetails();
			System.out.println();
			e2.displayDetails();
		}

}
