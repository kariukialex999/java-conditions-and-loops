package org.kariioke;

import java.util.Scanner;

public class Calculator {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your operand: ");
        char op = scanner.next().trim().charAt(0);
        int ans = 0;
        if (op == '+' || op == '-' || op == '*' || op == '/' || op == '%') {
            System.out.print("Enter the first number: ");
            int firstNum = scanner.nextInt();
            System.out.print("Enter the second number: ");
            int secondNum = scanner.nextInt();

            if (op == '+') {
                ans = firstNum + secondNum;
            }
            if (op == '*') {
                ans = firstNum * secondNum;
            }
            if (op == '/') {
                ans = firstNum / secondNum;
            }
            if (op == '-') {
                ans = firstNum - secondNum;
            }
            if (op == '%') {
                ans = firstNum % secondNum;
            }
        } else {
            System.out.println("Invalid operator or operands!!");
        }

        System.out.print("The answer is: " + ans);
    }
}
