package org.kariioke;

import java.util.Scanner;

public class Largest {
    static void main() {
        //Q: find the largest of the 3 numbers
        //there are so many ways that you can solve a problem

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Your three numbers: ");

        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();
        int num3 = scanner.nextInt();

//        if (num1 > num2 && num1 > num3) {
//            System.out.println(num1 + " is the largest number");
//        } else if (num2 > num1 && num2 > num3) {
//            System.out.println(num2 + " is the largest number");
//        } else {
//            System.out.println(num3 + " is the largest number");
//        }
//
//        int max = num1;
//        if (num2 > max) {
//            max = num2;
//        }
//        if (num3 > max) {
//            max = num3;
//        }
//
//        System.out.println(max);

        //we can also use the math library to check the max number

        int max = Math.max(num3, Math.max(num1, num2));
        System.out.println(max);
    }
}
