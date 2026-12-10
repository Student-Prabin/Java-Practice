// Parent Class (Superclass)
class Animal {
    void eat() {
        System.out.println("This animal eats food.");
    }
}

// Child Class (Subclass)
class Dog extends Animal {
    void bark() {
        System.out.println("The dog barks.");
    }
}

// Main Class to run the code
public class SimpleInheritance {
    public static void main(String[] args) {
        Dog myDog = new Dog();
        
        // Calling method from Parent Class (inherited)
        myDog.eat(); 
        
        // Calling method from Child Class
        myDog.bark(); 
    }
}