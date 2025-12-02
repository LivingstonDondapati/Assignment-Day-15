package com.codegnan.AssignmentDay15;

import java.util.*;

public class MiddleValues {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input for first group
        System.out.println("Enter roll numbers for group A (3 values):");
        int[] a = new int[3];
        for (int i = 0; i < 3; i++) {
            a[i] = sc.nextInt();
        }

        // Input for second group
        System.out.println("Enter roll numbers for group B (3 values):");
        int[] b = new int[3];
        for (int i = 0; i < 3; i++) {
            b[i] = sc.nextInt();
        }

        // Get middle elements
        int[] result = { a[1], b[1] };

        // Output
        System.out.print("Middle roll numbers: [");
        System.out.print(result[0] + ", " + result[1]);
        System.out.println("]");

        sc.close();
    }
}