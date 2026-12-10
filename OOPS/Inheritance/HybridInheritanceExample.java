// Parent class (Single Inheritance base)
class Animal {
    void eat() {
        System.out.println("This animal eats food.");
    }
}

// Interface 1
interface Pet {
    void play();
}

// Interface 2
interface Guard {
    void bark();
}

// Child class combining class inheritance + multiple interfaces (Hybrid Inheritance)
class Dog extends Animal implements Pet, Guard {
    @Override
    public void play() {
        System.out.println("The dog plays fetch.");
    }

    @Override
    public void bark() {
        System.out.println("The dog barks at strangers.");
    }
}

public class HybridInheritanceExample {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat();  // From Animal class
        d.play(); // From Pet interface
        d.bark(); // From Guard interface
    }
}