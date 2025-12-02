package com.codegnan.AssignmentDay15;

import java.util.Scanner;
import java.util.TreeSet;

public class SecondHighestScore {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter the number of scores: ");
		int n = sc.nextInt();

		int[] scores = new int[n];
		System.out.println("Enter the scores:");
		for (int i = 0; i < n; i++) {
			scores[i] = sc.nextInt();
		}

		TreeSet<Integer> set = new TreeSet<>();
		for (int score : scores) {
			set.add(score);
		}

		if (set.size() < 2) {
			System.out.println("Not enough distinct scores to find the second highest.");
		} else {

			set.remove(set.last());
			System.out.println("Second highest score: " + set.last());
		}

		sc.close();
	}
}