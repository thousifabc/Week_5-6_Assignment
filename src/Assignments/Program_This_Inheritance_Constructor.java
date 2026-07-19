package Assignments;



class Person
{
	String name;
	int age;
	Person(String name,int age)
	{
		this.name=name;
		this.age=age;
	}
}

class Student extends Person
{
	 int marks;

        Student(String name, int age, int marks) 
        {
            super(name, age);   // Calls Person constructor
            this.marks = marks;
        }
        
        void display()
        {
        	System.out.println(age);
        	System.out.println(name);
        	System.out.println(marks);
        }
}




public class Program_This_Inheritance_Constructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student p1=new Student("Rajat", 20, 76);
		p1.display();

	}

}
