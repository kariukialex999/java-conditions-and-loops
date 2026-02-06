package org.kariioke;

import java.util.Scanner;

public class ReverseNumber {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Your number: ");

        int num = scanner.nextInt();

        int reverseNum = 0;
        while (num > 0) {
            int lastNum = num % 10;
            num /= 10;

            reverseNum = reverseNum * 10 + lastNum;
        }
        System.out.println("The reverse number is: " + reverseNum);
    }
}
