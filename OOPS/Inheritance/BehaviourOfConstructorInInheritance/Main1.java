/*
Behaviour of Inheritance in Java
*/

class Parent {
    String name;
    int age;

    // No-arg constructor
    //public Parent() {
     //   System.out.println("Constructor of Parent");
    //}

    // Parameterized constructor
    public Parent(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Parameterized Constructor of Parent");
    }

    public void display() {
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
    }
}

class Child extends Parent {
    double fees;

    /* No-arg constructor (implicitly calls super() first)
    public Child() {
		//super(); this runs automatically
        System.out.println("Constructor of Child");
    }*/

    // Parameterized constructor
    public Child(String name,int age,double fees){ //adding the parameters of parent class too to prevent error
        super(name,age);
		this.fees = fees;
        System.out.println("Parameterized Constructor of Child");
    }

    public void display1() {
        super.display();
        System.out.println("Fees: " + this.fees);
    }
}

class Main1{
	public static void main(String[] args){
		//Child c1 = new Child();//in inheritance constructor of parent runs first then its child constructor if u call child object
		//Child c2 = new Child(500.0);	//error because in the background the parent parameterized constructor is also running cause of hidden super()
		Child c1 = new Child("Hari",25,500.0);
		c1.display();
		c1.display1();
	}
}
