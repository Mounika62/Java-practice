package com.dsa.arrays;

import java.util.Scanner;

/**
 * • Input:
 * 	• First line: An integer n (size of the array).
 * 	• Second line: n space-separated integers representing the elements of nums.
 * • Output: A single integer representing the maximum subarray sum.
 *
 * Example:
 * • Input:text
 * 9
 * -2 1 -3 4 -1 2 1 -5 4
 * • Output: 6
 * • Explanation: The subarray [4, -1, 2, 1] has the largest sum 6.
 */

public class MaxSubArray {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (sc.hasNextInt()) {
                int n = sc.nextInt();
                int[] nums = new int[n];
                for (int i = 0; i < n; i++) {
                    nums[i] = sc.nextInt();
                }

                MaxSubArray solver = new MaxSubArray();
                System.out.println(solver.solve(nums));
            }
        }
    }

    public int solve(int[] nums) {
        int currentSum =0, result =0;

        for(int i =0; i<nums.length; i++) {
            currentSum = Math.max(nums[i], currentSum+nums[i]);
            result = Math.max(result, currentSum);
        }
        return result;
    }
}
