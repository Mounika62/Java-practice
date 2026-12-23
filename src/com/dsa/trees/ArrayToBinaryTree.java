package com.dsa.trees;


import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

/**
 * input :
 * 5
 * 1,2,3,-1,4
 *         1
 *        / \
 *       2  3
 *       \
 *        4
 *  output: 1 2 4 3
 */

public class ArrayToBinaryTree {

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

                // Print Pre-order traversal (Root -> Left -> Right) to verify the tree
                System.out.print("Pre-order verification: ");
                printPreOrder(root);
                System.out.println();
            }
        }
    }

    public TreeNode buildTree(int[] arr) {
        Queue<TreeNode> q = new ArrayDeque<>();
        TreeNode root = new TreeNode(arr[0]);
        q.offer(root);
        int i =1;
        while(!q.isEmpty() && i<arr.length) {
            TreeNode curr = q.poll();
            if (arr[i] != -1) {
                curr.left = new TreeNode(arr[i]);
                q.offer(curr.left);
            }
            i++;
            if(arr[i] != -1 && i < arr.length) {
                curr.right = new TreeNode(arr[i]);
                q.offer(curr.right);
            }
            i++;
        }

        return root;
    }

    private static void printPreOrder(TreeNode node) {
        if (node == null) return;
        System.out.print(node.value + " ");
        printPreOrder(node.left);
        printPreOrder(node.right);
    }

}
