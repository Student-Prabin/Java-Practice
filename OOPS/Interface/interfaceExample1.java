interface m1{
	int a = 10; //default mai agadi public static final hunxa so this is public static final int a = 10
	void show(); //default mai agadi public abstract hunxa so yo vanya public abstract void show() vayo.
}

class A implements m1{
	public void show(){ // void ko agadi default mai default datatype hunxa so hamile mannually public banaunu paro to match the above show()
		System.out.println("Show().......");
	}
}
class interfaceExample1{
	public static void main(String... args){
		A a1 = new A();
		a1.show();
		//a1.a=45; //public static final vayera u cannot change the interface variable; 
		System.out.println("a1.a = " + a1.a);
		System.out.println("m1.a = " + m1.a);
	}
}