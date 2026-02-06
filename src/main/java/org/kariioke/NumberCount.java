package org.kariioke;

import java.util.Scanner;

public class NumberCount {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Your number: ");
        int num = scanner.nextInt();
        System.out.print("Enter number to be counted: ");
        int countNum = scanner.nextInt();

        int count = 0;
        while (num > 0) {
            int lastNum = num % 10; //the modulus of a number with 10 is always the last number
            if (lastNum == countNum) {
                count++;
            }
            num = num / 10;
        }
        System.out.println(count);
    }
}
