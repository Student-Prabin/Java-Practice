class OverloadingMain{
	String name,address;
	int age,id;
	OverloadingMain(){
		System.out.println("Constructor with NO parameter");
		
	}
	OverloadingMain(String name){
		System.out.println("Constructor with name parameter");
		this.name = name;
	}
	OverloadingMain(String name, String address){
		System.out.println("Constructor with name and address parameter");
		this.name = name;
		this.address = address;
	}
	OverloadingMain(String name, String address,int age){
		System.out.println("Constructor with name and address parameter");
		this.name = name;
		this.address = address;
		this.age = age;
	}
}

class OverloadingConstructor{
	public static void main(String... args){
		OverloadingMain c1 = new OverloadingMain();
		OverloadingMain c2 = new OverloadingMain("Prabin", "Kathmandu");
		
	}
}
