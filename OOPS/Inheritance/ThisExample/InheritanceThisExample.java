// Parent Class (Superclass)
class Vehicle {
    String brand;

    // Parent constructor
    Vehicle(String brand) {
        this.brand = brand;
    }

    void display() {
        System.out.println("Brand: " + brand);
    }
}

// Child Class (Subclass) inheriting from Vehicle
class Car extends Vehicle {
    String model;
    int year;

    // Constructor 1: Takes all 3 details
    Car(String brand, String model, int year) {
        // 1. Call the parent class constructor using 'super'
        // Note: 'super()' or 'this()' MUST be the very first line in a constructor
        super(brand);

        // 2. Use 'this' to differentiate the class variables from the parameters
        this.model = model;
        this.year = year;
    }

    // Constructor 2: Overloaded constructor with a default year
    Car(String brand, String model) {
        // 3. Constructor Chaining: Use 'this()' to call Constructor 1 in the SAME class
        // This avoids repeating the super(brand) and assignment code
        this(brand, model, 2024);
    }

    void showFullDetails() {
        // 4. Use 'this' to call a method belonging to the current object
        // Even though 'display()' is inherited from Vehicle, 'this' can call it
        this.display();
        
        System.out.println("Model: " + this.model);
        System.out.println("Year: " + this.year);
    }
}

// Main class to run the code
public class InheritanceThisExample {
    public static void main(String[] args) {
        // Calls Constructor 2, which uses 'this()' to trigger Constructor 1
        Car myCar = new Car("Toyota", "Corolla");
        
        myCar.showFullDetails();
    }
}
