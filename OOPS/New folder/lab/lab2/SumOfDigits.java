/*3.	Write a program that reads an integer between 0 and 1000 
and adds all the digits in the integer. For example, if an integer is 943, the sum of all its digit is 16.
*/

import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number between 0 and 1000: ");
        int number = input.nextInt();

        int sum = 0;

        while (number > 0) {
			int a = number % 10;
            sum =sum+ a ; // add the last digit
            number /= 10;       // remove the last digit
        }

        System.out.println("The sum of the digits is " + sum);

        input.close();
    }
}