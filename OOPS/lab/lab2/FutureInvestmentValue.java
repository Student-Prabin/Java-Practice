/*
11.	Write a program that reads in investment amount, annual interest rate, and number of years, and displays the future investment value using the following formula.

futureInvestmentVal = investmentAmount x (1 + annualInterestRate/100) numberOfYears

*/

import java.util.Scanner;

public class FutureInvestmentValue {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter investment amount: ");
        double investmentAmount = input.nextDouble();

        System.out.print("Enter annual interest rate (in %): ");
        double annualInterestRate = input.nextDouble();

        System.out.print("Enter number of years: ");
        int numberOfYears = input.nextInt();

        double futureInvestmentVal = investmentAmount * Math.pow(1 + annualInterestRate / 100.0, numberOfYears);

        System.out.printf("Future investment value is %.2f%n", futureInvestmentVal);

        input.close();
    }
}