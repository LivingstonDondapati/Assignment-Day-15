package com.codegnan.AssignmentDay15;

import java.util.Scanner;

public class MissingRollScanner {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter the number of roll numbers: ");
		int n = sc.nextInt();

		int[] arr = new int[n];
		System.out.println("Enter the roll numbers:");
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}

		int missing = findMissingNumber(arr);
		System.out.println("Missing number: " + missing);

		sc.close();
	}

	public static int findMissingNumber(int[] arr) {

		int min = arr[0];
		int max = arr[0];
		int actualSum = 0;

		for (int num : arr) {
			if (num < min)
				min = num;
			if (num > max)
				max = num;
			actualSum += num;
		}

		int expectedSum = 0;
		for (int i = min; i <= max; i++) {
			expectedSum += i;
		}

		return expectedSum - actualSum;
	}
}
