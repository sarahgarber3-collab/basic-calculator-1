package com.pluralsight;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        int firstNum = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter the second number: ");
        int secondNum = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Possible calculations:");
        System.out.println(("\t(A)dd"));
        System.out.println("\t(S)ubtract");
        System.out.println("\t(M)ultiply");
        System.out.println("\t(D)ivide");
        String operator = scanner.nextLine();

        int total = firstNum*secondNum;
        System.out.printf("%d * %d = %d", firstNum, secondNum, total);




    }
}
