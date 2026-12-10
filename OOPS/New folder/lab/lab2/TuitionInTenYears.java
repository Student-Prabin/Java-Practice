/*
9.	Suppose that the tuition of a university is RM10000 this year and this tuition fee increases 5% every year. 
Write a program that uses a loop to compute the tuition in ten years.
*/
public class TuitionInTenYears {
    public static void main(String[] args) {
		double principal = 10000.0;
		double time = 10.0; 
		double rate = 5.0; 

		double simpleInterest = (principal * time * rate) / 100.0;
		double totalAmount = principal + simpleInterest;
			
		System.out.printf("Tuition in ten years: RM%.2f%n", totalAmount);
    }
}
