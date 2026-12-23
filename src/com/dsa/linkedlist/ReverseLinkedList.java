package com.dsa.linkedlist;

import java.util.Scanner;

/**
 * Reverse the linked list:
 * 1st prepard linkedlist from array.
 * reverse it using 3 pointers.
 * Example: 5
 * 1 2 5 6 7
 * output:
 * 1->2->5->6->7->null   -- converted to linkedlist.
 * 7->6->5->2->1->null   -- reversed linkedlist.
 */

public class ReverseLinkedList {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (sc.hasNextInt()) {
                int n = sc.nextInt();
                int[] arr = new int[n];
                for (int i = 0; i < n; i++) {
                    arr[i] = sc.nextInt();
                }

                ListNode head = buildList(arr);
                printList(head);
                ReverseLinkedList solver = new ReverseLinkedList();
                ListNode reversedHead = solver.solve(head);
                printList(reversedHead);
            }
        }
    }

    public ListNode solve(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while(curr != null) {
            ListNode nextTemp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextTemp;

        }
        return prev;
    }

    private static ListNode buildList(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for(int i=0; i<arr.length; i++) {
            tail.next = new ListNode(arr[i]);
            tail = tail.next;
        }
        return dummy.next;
    }

    private static void printList(ListNode reversedHead) {
        ListNode curr = reversedHead;
        while(curr != null) {
            System.out.printf( curr.val + "->");
            curr = curr.next;
        }
        System.out.printf( "null");
        System.out.println();
    }


}
