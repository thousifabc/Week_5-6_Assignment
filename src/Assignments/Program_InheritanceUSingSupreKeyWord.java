package Assignments;

class Vehicle
{
	String brand;
	int year;
	Vehicle(String brand, int year)
	{
		this.brand=brand;
		this.year=year;
	}
	void displayVehicleInfo()
	{
		System.out.println("Car Information");
	    System.out.println("-------------------");
		System.out.println("Brand: "+brand);
		System.out.println("Year: "+year);
		System.out.println("\n\n");
	}
}

class Car extends Vehicle
{
	String model;
	Car(String brand, int year, String model) 
	{
        super(brand, year);   // Calls Vehicle constructor
        this.model = model;
    }
	 @Override
	    void displayVehicleInfo() 
	 {
	        super.displayVehicleInfo();   // Calls parent class method
	        System.out.println("Car Information");
	        System.out.println("-------------------");
	        System.out.println("Model: " + model);
	 }
}

public class Program_InheritanceUSingSupreKeyWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car car = new Car("Toyota", 2023, "Fortuner");
        car.displayVehicleInfo();

	}

}
