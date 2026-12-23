package com.dsa.trees;

import java.util.*;

/**
 *  input :
 *  * 5
 *  * 1,2,3,-1,4
 *  *         1
 *  *        / \
 *  *       2  3
 *  *       \
 *  *        4
 *
 *  output: [[1] ,[2,3], [4]]
 */

public class LevelOrderTraversal {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (sc.hasNextInt()) {
                int n = sc.nextInt();
                int[] arr = new int[n];
                for (int i = 0; i < n; i++) {
                    arr[i] = sc.nextInt();
                }

                //converting array to tree structure.
                ArrayToBinaryTree converter = new ArrayToBinaryTree();
                TreeNode root = converter.buildTree(arr);

                LevelOrderTraversal solver = new LevelOrderTraversal();
                System.out.println(solver.solve(root));
            }
        }
    }

    public List<List<Integer>> solve (TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        while(!q.isEmpty()) {
            int level = q.size();
            List<Integer> currentLevel = new ArrayList<>(level);
            for(int i=0; i<level; i++) {
                TreeNode curr = q.poll();
                if(curr.left != null) {
                    q.offer(curr.left);
                }
                if(curr.right != null) {
                    q.offer(curr.right);
                }
                currentLevel.add(curr.value);
            }
            result.add(currentLevel);
        }
        return result;
    }
}
