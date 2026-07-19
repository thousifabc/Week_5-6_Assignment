package Assignments;

class Employeee
{
	int empID;
	String empName;
	int empSal;
	static String companyName = "ABC Technologies";
	Employeee(int empID, String empName, int empSal)
	{
		this.empID=empID;
		this.empName=empName;
		this.empSal=empSal;
	}
	static void displayCompany()
	{
		System.out.println(companyName);
	}
	void displayEmployeee()
	{
		System.out.println("");
		System.out.println("Employee details");
		System.out.println("----------------");
		System.out.println(empID);
		System.out.println("");
		System.out.println(empName);
		System.out.println("");
		System.out.println(empSal);
	}
}

public class Program_EmployeeManagement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employeee e1=new Employeee(101,"Rajath",30000);
		Employeee e2=new Employeee(102, "Rehan", 250000);
		Employeee e3=new Employeee(103, "Henry", 2000000);
		Employeee.displayCompany();
		e1.displayEmployeee();
		e2.displayEmployeee();
		e3.displayEmployeee();

	}

}
