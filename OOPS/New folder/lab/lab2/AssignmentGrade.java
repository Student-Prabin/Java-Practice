/*
7.	Write a program that prompts the user to enter assignment marks and displays the grade of the keyed in marks. The grading table is as follows:
Marks	Grade	Description
0-40	F	Fail
41-49	F+	Marginal Fail
50-54	D	Pass
55-64	C	
65-69	B	Credit
70-74	B+	
75-79	A	Distinction
80-100	A+	

*/

import java.util.Scanner;

public class AssignmentGrade {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter assignment marks (0-100): ");
        double marks = input.nextDouble();

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks. Please enter a value between 0 and 100.");
            return;
        }

        String grade;
        String description = "";

        if (marks <= 40) {
            grade = "F";
            description = "Fail";
        } else if (marks <= 49) {
            grade = "F+";
            description = "Marginal Fail";
        } else if (marks <= 54) {
            grade = "D";
            description = "Pass";
        } else if (marks <= 64) {
            grade = "C";
        } else if (marks <= 69) {
            grade = "B";
            description = "Credit";
        } else if (marks <= 74) {
            grade = "B+";
        } else if (marks <= 79) {
            grade = "A";
            description = "Distinction";
        } else {
            grade = "A+";
        }

        if (description.isEmpty()) {
            System.out.println("Grade: " + grade);
        } else {
            System.out.println("Grade: " + grade + " (" + description + ")");
        }

        input.close();
    }
}