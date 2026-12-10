/*
5.	Write a program that receives an ASCII code (an integer between 0 and 128) and displays its character. 
For example, if the user enters 97, the program displays character ‘a’.
*/

import java.util.Scanner;

public class AsciiToChar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an ASCII code: ");
        int code = input.nextInt();

        char ch = (char) code;

        System.out.println("The character for ASCII code " + code + " is " + ch);

        input.close();
    }
}