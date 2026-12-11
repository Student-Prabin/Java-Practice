/*
 * Polymorphism = "poly" (many) + "morph" (forms) — two Greek words
 *
 * Polymorphism is divided into two types:
 *
 * 1) Compile-time polymorphism (Method Overloading)
 *    -> Same method name, different parameters
 *
 *    Example without polymorphism (distinct method names):
 *        show();
 *        showInt(int a);
 *        showIntFloat(int a, float b);
 *
 *    Example with polymorphism (commented out):
 *        // class Display {
 *        //     void show() {
 *        //         System.out.println("No arguments");
 *        //     }
 *        //     void show(int a) {
 *        //         System.out.println("Integer: " + a);
 *        //     }
 *        //     void show(int a, float b) {
 *        //         System.out.println("Integer: " + a + ", Float: " + b);
 *        //     }
 *        // }
 *
 * 2) Runtime polymorphism (Method Overriding)
	  -> It is used during inheritance
 *    -> Same method signature in a subclass redefining a superclass method
 *
 *    Example:
 *        // class Animal {
 *        //     void sound() { System.out.println("Animal sound"); }
 *        // }
 *        // class Dog extends Animal {
 *        //     @Override
 *        //     void sound() { System.out.println("Bark"); }
 *        // }
 *
 * Note: Without polymorphism, you can use separate names to mimic overloading,
 *       but you cannot achieve runtime overriding.
 */