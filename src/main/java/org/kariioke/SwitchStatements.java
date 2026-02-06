package org.kariioke;

import java.util.Scanner;

public class SwitchStatements {
    static void main() {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a fruit: ");
        String fruit = scanner.next();

        switch (fruit) {
            case "mango":
                System.out.println("The goat of fruits");
                break;
            case "apple":
                System.out.println("A red sweet fruit");
                break;
            case "banana":
                System.out.println("A yellow elongated fruit");
                break;
            case "orange":
                System.out.println("A round fruit");
                break;
            default:
                System.out.println("Not a fruit option");
        }
    }
}
