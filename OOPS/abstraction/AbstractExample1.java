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
}

class B extends A{
	B(String name, int age){
			super(name,age);
			
	}
	public void show(){
		System.out.println("Show method of class A");
	}
}

class AbstractExample1{
	public static void main(String[] args){
		B a1 = new B("LBEF",28);
		a1.display();
		a1.show();
	}

}
