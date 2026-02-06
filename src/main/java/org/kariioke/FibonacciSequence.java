package org.kariioke;

import java.util.Scanner;

public class FibonacciSequence {
    static void main() {
        //the next number is the sum of the previous two numbers

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the value of n: ");
        int n = scanner.nextInt();

        long result = getNthFibonacci(n);
        System.out.println("The " + n + "th Fibonacci number is: " + result);

        scanner.close();
    }

    public static long getNthFibonacci(int n) {
        // Handle the base cases
        if (n <= 0) return 0;
        if (n == 1) return 1;

        long prev = 0; // F(0)
        long current = 1; // F(1)

        // Iterate from 2 up to n
        for (int i = 2; i <= n; i++) {
            long next = prev + current;
            prev = current;
            current = next;
        }

        return current;
    }
}
