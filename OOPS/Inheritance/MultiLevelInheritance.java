// Grandparent Class
class Animal {
    void eat() {
        System.out.println("This animal eats food.");
    }
}

// Parent Class (inherits from Animal)
class Dog extends Animal {
    void bark() {
        System.out.println("The dog barks.");
    }
}

// Child Class (inherits from Dog)
class Puppy extends Dog {
    void weep() {
        System.out.println("The puppy weeps.");
    }
}

// Main Class to run the code
public class MultiLevelInheritance {
    public static void main(String[] args) {
        Puppy myPuppy = new Puppy();
        
        // Method from Grandparent Class (Animal)
        myPuppy.eat(); 
        
        // Method from Parent Class (Dog)
        myPuppy.bark(); 
        
        // Method from Child Class (Puppy)
        myPuppy.weep(); 
    }
}