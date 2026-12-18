interface m1{
	void show(); //default mai agadi public abstract hunxa so yo vanya public abstract void show() vayo.
	String lunch();
}

class A implements m1{
	public void show(){
			System.out.println("Show...");
		}
	public String lunch(){
			System.out.println("Lunch...");
			return "men";
		}			
	
}



class interfaceExample2{
	public static void main(String... args){
		A a1 = new A();
		a1.show();
		a1.lunch();
		//a1.a=45; //public static final vayera u cannot change the interface variable; 
		
	}
}