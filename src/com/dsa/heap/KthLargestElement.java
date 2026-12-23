package com.dsa.heap;

import java.util.*;

public class KthLargestElement {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (sc.hasNextInt()) {
                int n = sc.nextInt();
                int[] nums = new int[n];
                for (int i = 0; i < n; i++) {
                    nums[i] = sc.nextInt();
                }
                int k = sc.nextInt();

                KthLargestElement solver = new KthLargestElement();
                System.out.println(solver.solve(nums, k));
            }
        }
    }

    public int solve(int[] nums, int k) {
        if(nums.length ==0 || nums.length<k) {
            return 0; //throw exception to avoid confustion.
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int num: nums) {
            pq.offer(num);
            if(pq.size()>k) {
                pq.poll();
            }
        }
        return pq.peek();
    }
}
