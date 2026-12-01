
/*
 * ============================================================
 * Problem: First Unique Character in a String
 * LeetCode: 387
 * Topic: Strings, Frequency Array
 * Difficulty: Easy
 * ============================================================
 *
 * Problem Statement:
 *
 * Given a string s, find the first non-repeating character
 * and return its index.
 *
 * If it does not exist, return -1.
 *
 * ------------------------------------------------------------
 * Examples:
 *
 * Example 1:
 * Input: s = "leetcode"
 * Output: 0
 *
 * Explanation:
 * 'l' appears only once and is the first unique character.
 *
 * Example 2:
 * Input: s = "loveleetcode"
 * Output: 2
 *
 * Explanation:
 * 'v' is the first character that appears only once.
 *
 * Example 3:
 * Input: s = "aabb"
 * Output: -1
 *
 * Explanation:
 * Every character appears more than once.
 *
 * ------------------------------------------------------------
 * Approach 1: Brute Force using Nested Loops
 * ------------------------------------------------------------
 *
 * 1. Traverse the string using the outer loop.
 *
 * 2. Assume the current character is unique:
 *
 *       boolean unique = true;
 *
 * 3. Use an inner loop to compare the current character
 *    with every other character in the string.
 *
 * 4. Ignore the same index using:
 *
 *       i != j
 *
 * 5. If the same character is found at another index:
 *    - Set unique = false.
 *    - Break the inner loop.
 *
 * 6. If unique is still true, return the current index.
 *
 * 7. If no unique character is found, return -1.
 *
 * ------------------------------------------------------------
 * Dry Run: Approach 1
 * ------------------------------------------------------------
 *
 * Input: s = "leetcode"
 *
 * Index:
 *          0 1 2 3 4 5 6 7
 * String:  l e e t c o d e
 *
 * Iteration 1:
 * i = 0
 * ch = 'l'
 *
 * Compare 'l' with every other character.
 * No duplicate found.
 *
 * unique = true
 *
 * Return 0.
 *
 * Final Output: 0
 *
 * ------------------------------------------------------------
 * Approach 2: Frequency Array (Optimized)
 * ------------------------------------------------------------
 *
 * 1. Create an integer array of size 26:
 *
 *       int[] count = new int[26];
 *
 * 2. Traverse the string and count the frequency
 *    of every character.
 *
 *       count[c - 'a']++;
 *
 * 3. Traverse the string again from left to right.
 *
 * 4. Check whether the current character has frequency 1:
 *
 *       if (count[ch - 'a'] == 1)
 *
 * 5. If frequency is 1, return its index.
 *
 * 6. If no unique character is found, return -1.
 *
 * ------------------------------------------------------------
 * Understanding: Why c - 'a'?
 * ------------------------------------------------------------
 *
 * Characters have numeric ASCII values.
 *
 * 'a' - 'a' = 0
 * 'b' - 'a' = 1
 * 'c' - 'a' = 2
 * ...
 * 'z' - 'a' = 25
 *
 * Therefore, we can store the frequency of all lowercase
 * English letters inside an array of size 26.
 *
 * ------------------------------------------------------------
 * Dry Run: Approach 2
 * ------------------------------------------------------------
 *
 * Input: s = "leetcode"
 *
 * String:
 *          l e e t c o d e
 *
 * First Traversal: Count frequencies
 *
 * l = 1
 * e = 3
 * t = 1
 * c = 1
 * o = 1
 * d = 1
 *
 * Second Traversal:
 *
 * i = 0, character = 'l'
 *
 * count['l' - 'a'] = 1
 *
 * Frequency is 1.
 * Return index 0.
 *
 * Final Output: 0
 *
 * ------------------------------------------------------------
 * Complexity Analysis:
 * ------------------------------------------------------------
 *
 * Approach 1: Brute Force
 *
 * Time Complexity: O(n^2)
 *
 * Each character may be compared with every other
 * character using nested loops.
 *
 * Space Complexity: O(1)
 *
 * Only a boolean variable is used.
 *
 * Approach 2: Frequency Array
 *
 * Time Complexity: O(n)
 *
 * First traversal counts character frequencies.
 * Second traversal finds the first unique character.
 *
 * Space Complexity: O(1)
 *
 * A fixed-size array of 26 elements is used.
 *
 * ------------------------------------------------------------
 * Important Points to Remember:
 *
 * 1. A unique character appears exactly once.
 *
 * 2. First unique character means the character with
 *    the smallest index among all unique characters.
 *
 * 3. In brute force, compare the current character
 *    with every other index.
 *
 * 4. In the frequency approach, count first and
 *    search for frequency 1 afterward.
 *
 * 5. count[c - 'a'] maps lowercase letters to indexes
 *    from 0 to 25.
 *
 * 6. Return -1 if no unique character exists.
 *
 * Common Mistakes:
 *
 * 1. Forgetting i != j in the brute-force approach.
 *
 * 2. Returning the index when a duplicate is found.
 *
 * 3. Checking only characters after the current index.
 *
 * 4. Returning the first character with frequency
 *    greater than 1 instead of frequency equal to 1.
 *
 * Important:
 *
 * The frequency array of size 26 assumes that the
 * input contains only lowercase English letters.
 *
 * ============================================================
 */

package Strings.Medium;

public class FirstUniqueChar {

    public static void main(String[] args) {
        System.out.println(firstUniqChar("leetcode"));
        System.out.println(firstUniqChar2("leetcode"));
    }

    // Approach 1: Brute Force using Nested Loops
    public static int firstUniqChar(String s) {
        for (int i = 0; i < s.length(); i++) {
            boolean unique = true;
            for (int j = 0; j < s.length(); j++) {
                if (i != j && s.charAt(i) == s.charAt(j)) {
                    unique = false;
                    break;
                }
            }
            if (unique) {
                return i;
            }
        }
        return -1;
    }

    // Approach 2: Frequency Array
    public static int firstUniqChar2(String s) {
        int[] count = new int[26];
        // First traversal: Count character frequencies
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        // Second traversal: Find first unique character
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (count[ch - 'a'] == 1) {
                return i;
            }
        }
        return -1;
    }
}
