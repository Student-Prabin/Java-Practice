abstract class A{
	//show doesnt have body hence incomplete so we use abstract method
	public abstract void show();
	public abstract void sleep();
}


class AnonymousClass{
	public static void main(String[] args){
		A a1 = new A(){
			public void show(){
				System.out.println("Show");
			}
			public void sleep(){
				System.out.println("Sleep");
			}
		};
				a1.show();
				a1.sleep();
		
		
	}

}
