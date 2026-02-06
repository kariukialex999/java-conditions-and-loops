package org.kariioke;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        /*
        syntax of an if statement:
        if (boolean expression T of F) {
            //body
        } else {
            // do this
        }
         */


        // if salary is more than 10k then add a 2000 bonus, otherwise add 1000
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter your salary: ");
        int salary = scanner.nextInt();
        if (salary > 10000) {
            salary += 2000;
        } else {
            salary += 1000;
        }

        System.out.println("Your salary is: " + salary);
    }
}
