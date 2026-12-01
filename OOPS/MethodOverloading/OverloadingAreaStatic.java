//it is possible to overload main method also

class OverloadingArea{
	public static void area(int breadth, int height){
		System.out.println("Area of triangle:" + (1/(double)2*breadth*height));
	}
	public static void area(double length, double breadth){
		System.out.println("Area of rectangle:" + breadth*length);
	}
	public static void area(int a){
		System.out.println("Area of square:" + a*a);
	}
	public static void area(double radius){
		System.out.println("Area of circle:" + (22/(double)7*radius*radius));
	}
}

class OverloadingAreaStatic{
	public static void main(String... args){
		OverloadingArea.area(5,6);
	}
}