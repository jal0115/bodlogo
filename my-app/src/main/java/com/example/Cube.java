package com.example;

import java.util.Scanner;

public class Cube {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Irmegiin utga: ");
        double edge = scanner.nextDouble();
        scanner.close();

        double volume = Math.pow(edge, 3);
        double surfaceArea = 6 * Math.pow(edge, 2);

        System.out.printf("%.1f%n", volume);
        System.out.printf("%.1f%n", surfaceArea);
    }
}

