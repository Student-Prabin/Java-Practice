/*1.	Write a program that reads a Fahrenheit degree in double, 
then converts it to Celsius and displays the result on the console. 
The formula for the conversion is as follows:
celsius = (Fahrenheit – 32) * 5 / 9
*/
import java.util.Scanner;

public class CelciusConverter {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
			System.out.print("Enter a degree in Fahrenheit: ");
			double fahrenheit = input.nextDouble();

			double celsius = (fahrenheit - 32) * 5.0 / 9.0;

			System.out.println(fahrenheit + " Fahrenheit is " + celsius + " in Celsius");

			
	}
}

