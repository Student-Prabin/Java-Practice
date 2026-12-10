//Object Parent Reference Child so it will show error

class A{
	public void show(){
		System.out.println("Show() method of clas A");
	}
		public void dance(){
		System.out.println("dance() method of clas A");
	}
}

class B extends A{ //B is A
	public void eat(){
		System.out.println("eat() method of clas B");
	}
}
class Inheritance1{ //Inheritance 1 has A
	public static void main(String[] args){
		A b1 = new A();
		b1.eat();
		b1.dance();
	}
}