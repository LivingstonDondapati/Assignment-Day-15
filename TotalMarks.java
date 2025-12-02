package com.codegnan.AssignmentDay15;

import java.util.*;

public class TotalMarks {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// Input
		System.out.print("Enter number of students: ");
		int n = sc.nextInt();

		int[] marks = new int[n];
		System.out.println("Enter the marks of students:");
		for (int i = 0; i < n; i++) {
			marks[i] = sc.nextInt();
		}

		// Calculate total
		int total = 0;
		for (int i = 0; i < n; i++) {
			total += marks[i];
		}

		// Output
		System.out.println("Total marks: " + total);

		sc.close();
	}
}