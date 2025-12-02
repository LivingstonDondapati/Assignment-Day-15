package com.codegnan.AssignmentDay15;

import java.util.Scanner;

public class RotateStudentIDs {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// Input: number of students
		System.out.print("Enter number of student IDs: ");
		int n = sc.nextInt();

		int[] ids = new int[n];
		System.out.println("Enter student IDs:");
		for (int i = 0; i < n; i++) {
			ids[i] = sc.nextInt();
		}

		// Perform left rotation
		int first = ids[0];
		for (int i = 0; i < n - 1; i++) {
			ids[i] = ids[i + 1];
		}
		ids[n - 1] = first;

		// Output the rotated array
		System.out.print("Rotated IDs: [");
		for (int i = 0; i < n; i++) {
			System.out.print(ids[i]);
			if (i < n - 1)
				System.out.print(", ");
		}
		System.out.println("]");

		sc.close();
	}
}