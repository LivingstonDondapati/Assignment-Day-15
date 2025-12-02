package com.codegnan.AssignmentDay15;

import java.util.*;

public class RollNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// Input
		System.out.print("Enter number of roll numbers: ");
		int n = sc.nextInt();

		int[] rolls = new int[n];
		System.out.println("Enter the roll numbers:");
		for (int i = 0; i < n; i++) {
			rolls[i] = sc.nextInt();
		}

		// Create new array with first and last elements
		int[] result = { rolls[0], rolls[n - 1] };

		// Output
		System.out.print("First and last roll numbers: [");
		System.out.print(result[0] + ", " + result[1]);
		System.out.println("]");

		sc.close();
	}
}