package org.kariioke;

import java.util.Scanner;

public class NestedSwitchCases {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please select a category(food or drinks): ");

        String category = scanner.next();

        switch (category) {
            case "food" -> {
                System.out.print("Select a food: ");
                String foods = scanner.next();
                switch (foods) {
                    case "pizza" -> System.out.println("You ordered pizza from the foods category");
                    case "burger" -> System.out.println("You ordered burger from the foods category");
                    default -> System.out.println("Sorry we don't have that in our foods category");
                }
            }
            case "drink" -> {
                System.out.print("Select a drink: ");
                String drinks = scanner.next();
                switch (drinks) {
                    case "coffee" -> System.out.println("You ordered coffee from the drinks category");
                    case "tea" -> System.out.println("You ordered tea from the drinks category");
                    default -> System.out.println("Sorry we don't have that in our drinks category");
                }
            }
            default -> System.out.println("Please select one of the given categories");
        }
    }
}
