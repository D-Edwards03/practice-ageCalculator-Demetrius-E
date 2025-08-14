package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner;

        scanner = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        int maxAge = 100;
        int yrsLeft = maxAge - age;

        System.out.printIn("You have " + yrsLeft + "years unitl you are " + maxAge);
    }
}