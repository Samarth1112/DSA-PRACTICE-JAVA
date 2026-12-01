
/*
 * ============================================================
 * Problem: Longest Substring Without Repeating Characters
 * LeetCode: 3
 * Topic: Strings, Sliding Window, HashSet
 * Difficulty: Medium
 * ============================================================
 *
 * Problem Statement:
 *
 * Given a string s, find the length of the longest substring
 * without repeating characters.
 *
 * A substring is a contiguous sequence of characters.
 *
 * Examples:
 *
 * Example 1:
 * Input: s = "abcabcbb"
 * Output: 3
 * Explanation: "abc" is the longest substring without
 * repeating characters.
 *
 * Example 2:
 * Input: s = "bbbbb"
 * Output: 1
 * Explanation: "b" is the longest substring without
 * repeating characters.
 *
 * Example 3:
 * Input: s = "pwwkew"
 * Output: 3
 * Explanation: "wke" is the longest substring without
 * repeating characters.
 *
 * ------------------------------------------------------------
 * Approach: Sliding Window + HashSet
 * ------------------------------------------------------------
 *
 * 1. Use two pointers: left and right.
 *
 * 2. Use a HashSet to store characters in the current window.
 *
 * 3. Move the right pointer to expand the window.
 *
 * 4. Check whether the current character already exists
 *    in the HashSet.
 *
 * 5. If a duplicate exists:
 *    - Remove the character at the left pointer.
 *    - Increment left.
 *    - Continue until the duplicate is removed.
 *
 * 6. Add the current character to the HashSet.
 *
 * 7. Calculate the current window length:
 *
 *       length = right - left + 1;
 *
 * 8. Update the maximum length:
 *
 *       maxLen = Math.max(length, maxLen);
 *
 * 9. Increment right and continue.
 *
 * 10. Return maxLen.
 *
 * ------------------------------------------------------------
 * Dry Run:
 *
 * Input: s = "abcabcbb"
 *
 * Initially:
 * left = 0
 * right = 0
 * maxLen = 0
 * set = {}
 *
 * right = 0, character = 'a'
 * Set = {a}
 * Window = "a"
 * Length = 1
 * maxLen = 1
 *
 * right = 1, character = 'b'
 * Set = {a, b}
 * Window = "ab"
 * Length = 2
 * maxLen = 2
 *
 * right = 2, character = 'c'
 * Set = {a, b, c}
 * Window = "abc"
 * Length = 3
 * maxLen = 3
 *
 * right = 3, character = 'a'
 * 'a' already exists.
 * Remove 'a' from left = 0.
 * left = 1
 * Add 'a'.
 * Set = {b, c, a}
 * Window = "bca"
 * Length = 3
 * maxLen = 3
 *
 * right = 4, character = 'b'
 * 'b' already exists.
 * Remove 'b' from left = 1.
 * left = 2
 * Add 'b'.
 * Set = {c, a, b}
 * Window = "cab"
 * Length = 3
 * maxLen = 3
 *
 * right = 5, character = 'c'
 * 'c' already exists.
 * Remove 'c' from left = 2.
 * left = 3
 * Add 'c'.
 * Set = {a, b, c}
 * Window = "abc"
 * Length = 3
 * maxLen = 3
 *
 * right = 6, character = 'b'
 * 'b' already exists.
 *
 * Remove 'a' at index 3.
 * left = 4
 *
 * Remove 'b' at index 4.
 * left = 5
 *
 * Add 'b'.
 * Set = {c, b}
 * Window = "cb"
 * Length = 2
 * maxLen = 3
 *
 * right = 7, character = 'b'
 * 'b' already exists.
 *
 * Remove 'c' at index 5.
 * left = 6
 *
 * Remove 'b' at index 6.
 * left = 7
 *
 * Add 'b'.
 * Set = {b}
 * Window = "b"
 * Length = 1
 * maxLen = 3
 *
 * Final Output: 3
 *
 * ------------------------------------------------------------
 * Complexity Analysis:
 *
 * Time Complexity: O(n)
 *
 * Each character is added to and removed from the HashSet
 * at most once.
 *
 * Space Complexity: O(min(n, k))
 *
 * The HashSet stores characters in the current window.
 * Here, n is the string length and k is the character-set size.
 *
 * ------------------------------------------------------------
 * Important Points to Remember:
 *
 * 1. Sliding Window maintains a valid substring.
 *
 * 2. HashSet helps check duplicate characters efficiently.
 *
 * 3. Use while instead of if because multiple characters
 *    may need to be removed before the duplicate disappears.
 *
 * 4. left moves when a duplicate is found.
 *
 * 5. right moves after processing the current character.
 *
 * 6. Use right - left + 1 to calculate window length.
 *
 * 7. Use Math.max() to maintain the maximum length.
 *
 * Common Mistake:
 *
 * Do not write:
 * set.remove(ch);
 *
 * Instead write:
 * set.remove(s.charAt(left));
 *
 * Because we must remove the character at the left pointer,
 * not repeatedly remove the current duplicate character.
 *
 * ============================================================
 */
package Strings.Medium;
import java.util.HashSet;
public class LongestSubstring {

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("abcabcbb"));
    }

    public static int lengthOfLongestSubstring(String s) {
        int left = 0;
        int right = 0;
        int maxLen = 0;
        HashSet<Character> set = new HashSet<>();

        while (right < s.length()) {
            char ch = s.charAt(right);

            while (set.contains(ch)) {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(ch);

            int length = right - left + 1;

            maxLen = Math.max(length, maxLen);

            right++;
        }
        return maxLen;
    }
}
