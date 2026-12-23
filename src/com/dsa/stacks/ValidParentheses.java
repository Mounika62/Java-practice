package com.dsa.stacks;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

/**
 * • Input: A single line containing the bracket string s.
 * • Output: true if valid, false otherwise.
 *
 * Examples
 *
 * • Example 1:
 * 	• Input: ()[]{}
 * 	• Output: true
 * • Example 2:
 * 	• Input: (]
 * 	• Output: false
 * • Example 3:
 * 	• Input: ([{}])
 * 	• Output: true

 **/
public class ValidParentheses {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (sc.hasNextLine()) {
                String s = sc.nextLine();
                ValidParentheses solver = new ValidParentheses();
                System.out.println(solver.solve(s));
            }
        }
    }

    public boolean solve(String s) {
        Deque<Character> stack = new ArrayDeque<Character>();
        for(char c : s.toCharArray()) {
            if(c == '{') {
                stack.push('}');
            } else if(c == '(') {
                stack.push(')');
            } else if( c == '[') {
                stack.push(']');
            } else {
                if(stack.isEmpty() || stack.pop() != c) {
                    return false;
                }
            }

        }

        return stack.isEmpty();
    }

}
