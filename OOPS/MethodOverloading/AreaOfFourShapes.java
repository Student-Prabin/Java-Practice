//WAP to calculate area of any 4 figures(triangle,rectangle,square,circle)


class OverloadingArea{
	public void area(int breadth, int height){
		System.out.println("Area of triangle:" + (1/(double)2*breadth*height));
	}
	public void area(double length, double breadth){
		System.out.println("Area of rectangle:" + breadth*length);
	}
	public void area(int a){
		System.out.println("Area of square:" + a*a);
	}
	public void area(double radius){
		System.out.println("Area of circle:" + (22/(double)7*radius*radius));
	}
}

class AreaOfFourShapes{
	public static void main(String... args){
		OverloadingArea o1 = new OverloadingArea();
		o1.area(5,6);
		o1.area(8.2);
		
	}
}