/*2.	Write a program that reads in the radius and length of a cylinder 
and computes volume using the following formulas:
area = radius * radius * PI
volume = area * length
*/

import java.util.Scanner;

public class CylinderVolume {
    public static void main(String[] args) {
		double pi = 3.14;
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the radius of a cylinder: ");
		double radius = input.nextDouble();
		
        System.out.print("Enter the length of a cylinder: ");
        double length = input.nextDouble();

        double area = radius * radius * pi;
        double volume = area * length;

        System.out.println("The area is " + area);
        System.out.println("The volume is " + volume);

    }
}