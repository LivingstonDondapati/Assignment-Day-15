package com.codegnan.AssignmentDay15;

import java.util.*;

public class SetAllToMaxOfEnds {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// Input
		System.out.print("Enter number of test scores: ");
		int n = sc.nextInt();

		int[] marks = new int[n];
		System.out.println("Enter the test scores:");
		for (int i = 0; i < n; i++) {
			marks[i] = sc.nextInt();
		}

		// Find the maximum of first and last element
		int max = Math.max(marks[0], marks[n - 1]);

		// Set all elements to max
		for (int i = 0; i < n; i++) {
			marks[i] = max;
		}

		// Output
		System.out.print("Updated scores: [");
		for (int i = 0; i < n; i++) {
			System.out.print(marks[i]);
			if (i < n - 1)
				System.out.print(", ");
		}
		System.out.println("]");

		sc.close();
	}
}