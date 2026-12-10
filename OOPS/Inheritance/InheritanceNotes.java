/*
 * ============================================================================
 * INHERITANCE IN JAVA
 * ============================================================================
 * Definition:
 *   The process of creating a new class based on an existing class.
 *   The `extends` keyword is used to achieve inheritance.
 *
 * Key Terminology:
 *   - Child Class / Subclass / Derived Class    : The newly created class.
 *   - Parent Class / Base Class / Superclass    : The existing class.
 *
 * Relationships:
 *   - IS-A Relationship  : The child class directly inherits properties and 
 *                          behaviors from the parent class.
 *   - HAS-A Relationship : The parent class (or any class) must instantiate an 
 *                          object of another class to access its properties.
 *
 * ----------------------------------------------------------------------------
 * TYPES OF INHERITANCE
 * ----------------------------------------------------------------------------
 * 1. Single Inheritance
 *      One parent class is inherited by one child class.
 *      (Parent -> Child)
 *
 * 2. Multilevel Inheritance
 *      A child class inherits from a parent class, and then acts as a parent 
 *      to another child class.
 *      (Grandparent -> Parent -> Child)
 *
 * 3. Hierarchical Inheritance
 *      One parent class is inherited by multiple child classes.
 *      (Parent -> Child A, Child B, ...)
 *
 * 4. Multiple Inheritance
 *      One child class inherits from multiple parent classes.
 *      * Note: Not supported in Java through classes (to avoid ambiguity/diamond 
 *        problem), but can be achieved using Interfaces.
 *
 * 5. Hybrid Inheritance
 *      A combination of two or more types of inheritance.
 * ============================================================================
 */