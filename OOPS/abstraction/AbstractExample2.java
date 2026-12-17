abstract class A{
	String name;
	int age;
	A(String name, int age){
			this.name=name;
			this.age=age;
	}
	public void display(){
		System.out.println("Name: " + this.name);
		System.out.println("Age: " + this.age);
	}
	//show doesnt have body hence incomplete so we use abstract method
	public abstract void show();
	public abstract void sleep();
}

abstract class B extends A{
	B(String name, int age){
			super(name,age);
			
	}
	public void show(){
		System.out.println("Show method of class A");
	}
}

class C extends B{
	C(String name, int age){
		super(name,age);
	}
	public void sleep(){
		System.out.println("Sleep method of class A");
	}
}

class AbstractExample2{
	public static void main(String[] args){
		C a1 = new C("LBEF",28);
		a1.display();
		a1.show();
		a1.sleep();
	}

}
