package com.dsa.strings;

import java.util.*;

/**
 * Problem: Find longest Unique substring length from input.
 * • Input: A single line containing the string s.
 * • Output: A single integer representing the maximum length.
 *
 * Example:
 * 	• Input: abcabcbb
 * 	• Output: 3
 * 	• Explanation: The longest substring without repeating characters is "abc", which has a length of 3.
 */

public class LongestUniqueSubstring {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            if(sc.hasNextLine()) {
                String s =  sc.nextLine();
                LongestUniqueSubstring classInstance = new LongestUniqueSubstring();
                System.out.println(classInstance.solve(s));

            }
        }
    }

    public int solve(String inputString) {
        int left=0, maxLength=0;
        Map<Character, Integer> charIndexMap = new HashMap<>();
        for(int right=0; right <inputString.length(); right++) {
            Character c = inputString.charAt(right);
            if(charIndexMap.containsKey(c)) {
                left=Math.max(left, charIndexMap.get(c)+1);

            }
            charIndexMap.put(c, right);
            maxLength = Math.max(maxLength, right-left+1);
        }
        return maxLength;
    }
}
