/*
8.	Write a program that sum up all the values in double typed of an array. The array capacity is 100. 
You are required to use for-each construct (enhanced for).
*/

import java.util.Scanner;

public class SumDoubleArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] values = new double[100];

        System.out.print("How many numbers do you want to enter (up to 100)? ");
        int count = input.nextInt();

        if (count < 0 || count > 100) {
            System.out.println("Invalid count. Please enter a number between 0 and 100.");
            input.close();
            return;
        }

        System.out.println("Enter " + count + " double values:");
        for (int i = 0; i < count; i++) {
            values[i] = input.nextDouble();
        }

        double sum = 0.0;
        for (double val : values) {
            sum += val;
        }

        System.out.println("Sum of all values in the array: " + sum);

        input.close();
    }
}