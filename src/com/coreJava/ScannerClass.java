package com.coreJava;

import java.util.Scanner;

public class ScannerClass {
    private static double result = 0;

    public static double readNumber(String prompt, double min, double max) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print(prompt);
            result = scanner.nextFloat();
            if (result >= min && result <= max)
                break;
            System.out.println("Enter a value between " + min + " and " + max);
        }
        return result;
    }

}
