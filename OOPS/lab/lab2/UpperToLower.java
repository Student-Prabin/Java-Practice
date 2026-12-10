/*
4.Write a program that converts an uppercase letter to a lowercase letter. 
*/
import java.util.Scanner;

public class UpperToLower {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an uppercase letter: ");
        char ch = input.next().charAt(0);

        char lower = Character.toLowerCase(ch);

        System.out.println("Lowercase letter: " + lower);

        input.close();
    }
}