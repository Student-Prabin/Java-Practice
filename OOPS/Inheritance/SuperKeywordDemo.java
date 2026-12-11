// Parent Class (Superclass)
class Vehicle {
    String type = "Generic Vehicle";

    // Parent class constructor
    Vehicle(String brand) {
        System.out.println("1. Vehicle constructor called for brand: " + brand);
    }

    // Parent class method
    void displayInfo() {
        System.out.println("This is a vehicle.");
    }
}

// Child Class (Subclass)
class Car extends Vehicle {
    // This variable 'shadows' (hides) the parent's 'type' variable
    String type = "Passenger Car";

    // Child class constructor
    Car(String brand) {
        // USE 1: Call the parent class constructor.
        // Note: super() MUST be the very first statement inside a child constructor.
        super(brand);
        System.out.println("2. Car constructor called.");
    }

    // Child class method overriding the parent's method
    @Override
    void displayInfo() {
        // USE 2: Call the parent class version of an overridden method.
        super.displayInfo(); 
        System.out.println("Specifically, this is a car.");
    }

    void showTypes() {
        // Refers to the child class variable ("Passenger Car")
        System.out.println("Child type: " + type); 

        // USE 3: Access the parent class variable that was hidden by the child's variable.
        System.out.println("Parent type: " + super.type); 
    }
}

// Main class to run the example
public class SuperKeywordDemo {
    public static void main(String[] args) {
        // Creating a Car object triggers both constructors
        Car myCar = new Car("Toyota");
        
        System.out.println("---");
        myCar.displayInfo();
        
        System.out.println("---");
        myCar.showTypes();
    }
}
