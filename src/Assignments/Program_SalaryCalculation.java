package Assignments;

class Employee
{
	int id;
	String name;
	double basicSalary;
	double totalSalary;
	Employee(int id, String name, double basicSalary)
	{
		this.id=id;
		this.name=name;
		this.basicSalary=basicSalary;
	}
	void calculateSalary() 
	{
		double HRA=basicSalary/100*20;
		double bonus=basicSalary/100*10;
		this.totalSalary = basicSalary + HRA + bonus;
		
	}
	void display()
	{
		System.out.println(id);
		System.out.println(name);
		System.out.println(basicSalary);
		System.out.println(totalSalary);
	}
}

public class Program_SalaryCalculation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e1=new Employee(101, "Rajath", 30000);
				e1.calculateSalary();
				e1.display();
				
		

	}

}
