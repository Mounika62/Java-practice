package com.dsa.trees;

import java.util.*;

public class RightSideView {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (sc.hasNextInt()) {
                int n = sc.nextInt();
                int[] arr = new int[n];
                for (int i = 0; i < n; i++) {
                    arr[i] = sc.nextInt();
                }

                ArrayToBinaryTree converter = new ArrayToBinaryTree();
                TreeNode root = converter.buildTree(arr);

                RightSideView solver = new RightSideView();
                System.out.println(solver.solve(root));
            }
        }
    }

    public List<Integer> solve(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        while(!q.isEmpty()) {
            int level = q.size();
            for(int i=0; i<level; i++) {
                TreeNode curr = q.poll();
                if(i==level-1) {
                    result.add(curr.value);
                }
                if(curr.left!= null) {
                    q.offer(curr.left);
                }
                if(curr.right != null) {
                    q.offer(curr.right);
                }
            }
        }


        return result;
    }
}
