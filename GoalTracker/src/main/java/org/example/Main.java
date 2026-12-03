package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Inventory.load();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n1 = I got something");
            System.out.println("2 = Show what I need");
            System.out.println("3 = Show what I have");
            System.out.println("4 = Time per item");
            System.out.println("5 = Quit");
            System.out.print("Choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    System.out.print("Which item do you have? ");
                    String item = scanner.nextLine().trim();
                    System.out.print("How many? ");
                    int amount = Integer.parseInt(scanner.nextLine().trim());
                    Inventory.add(item, amount);
                }
                case "2" -> {
                    System.out.print("Detailed? (y/n) ");
                    boolean detailed = scanner.nextLine().trim().equalsIgnoreCase("y");
                    Recepies.printNeeds("Drill", detailed);
                }
                case "3" -> Inventory.print();
                case "4" -> Stats.printTimePerItem("Drill");
                case "5" -> {
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}