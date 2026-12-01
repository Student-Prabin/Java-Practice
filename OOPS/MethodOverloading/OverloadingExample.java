//Overloading is making  multiple methods with the same name jwc automatically mathches the one with mathing parameter and calls the right method

class Overloading{
	public void show(){
		System.out.println("Show() with 0 parameter");
	}
	public void show(int a){
		System.out.println("Show() method with 1 int parameter");
	}
	public void show(int a,int b){
		System.out.println("Show() method with 2 int parameter");
	}
	public void show(int a,float b){
		System.out.println("Show() method with 1 int and 1 float parameter");
	}
}

class OverloadingExample{
	public static void main(String... args){
		Overloading o1 = new Overloading();
		o1.show();
		o1.show(10,12.5f);
		
	}
}