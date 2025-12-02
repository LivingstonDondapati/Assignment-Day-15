package com.codegnan.AssignmentDay15;

import java.util.*;

public class ExtendedArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// Input
		System.out.print("Enter number of elements: ");
		int n = sc.nextInt();

		int[] original = new int[n];
		System.out.println("Enter the array elements:");
		for (int i = 0; i < n; i++) {
			original[i] = sc.nextInt();
		}

		// Create new array (double size)
		int[] extended = new int[n * 2];

		// Copy last value to the end
		extended[extended.length - 1] = original[n - 1];

		// Output
		System.out.print("Extended array: [");
		for (int i = 0; i < extended.length; i++) {
			System.out.print(extended[i]);
			if (i < extended.length - 1)
				System.out.print(", ");
		}
		System.out.println("]");

		sc.close();
	}
}