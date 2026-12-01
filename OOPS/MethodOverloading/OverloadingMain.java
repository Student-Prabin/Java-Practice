class OverloadingMain{
	public static void main(){
		System.out.println("Main with 0 parameter");
	}
	public static void main(String args){
		System.out.println("Main with 1 string parameter");
	}
	public static void main(int a,String b){
		System.out.println("Main with 2 (int and string) parameter");
	}
	public static void main(String args[]){								//this will run first because the original  main method is this ie String args[] or String... args (Both are same)
		System.out.println("Main with one String.. parameter");
		OverloadingMain.main();
		OverloadingMain.main("Bishal");
		
	}
}