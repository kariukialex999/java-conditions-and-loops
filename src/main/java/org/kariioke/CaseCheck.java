package org.kariioke;

import java.util.Scanner;

public class CaseCheck {
    static void main() {

        //program to check if a char is uppercase or lowercase
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a char: ");

        char ch = scanner.next().charAt(0);

        if (ch >= 'a' && ch <= 'z') {
            System.out.println("Character is lowercase.");
        } else {
            System.out.println("Character is uppercase.");
        }
    }
}
