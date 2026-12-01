
/*
 * ============================================================
 * Problem: Find the Index of the First Occurrence in a String
 * LeetCode: 28
 * Topic: Strings, String Matching
 * Difficulty: Easy
 * ============================================================
 *
 * Problem Statement:
 *
 * Given two strings needle and haystack, return the index
 * of the first occurrence of needle in haystack.
 *
 * If needle is not part of haystack, return -1.
 *
 * ------------------------------------------------------------
 * Examples:
 *
 * Example 1:
 * Input:
 * haystack = "sadbutsad"
 * needle = "sad"
 *
 * Output: 0
 *
 * Explanation:
 * "sad" occurs at index 0 and index 6.
 * The first occurrence is at index 0.
 *
 * Example 2:
 * Input:
 * haystack = "leetcode"
 * needle = "leeto"
 *
 * Output: -1
 *
 * Explanation:
 * "leeto" is not present in "leetcode".
 *
 * ------------------------------------------------------------
 * Approach 1: Brute Force using substring()
 * ------------------------------------------------------------
 *
 * 1. Traverse haystack using a for loop.
 *
 * 2. Run the loop only while enough characters remain
 *    to match the needle:
 *
 *       i <= haystack.length() - needle.length()
 *
 * 3. Check whether the current character matches the
 *    first character of needle.
 *
 * 4. If it matches, extract a substring of the same
 *    length as needle.
 *
 * 5. Compare the extracted substring with needle.
 *
 * 6. If both are equal, return the current index.
 *
 * 7. If no match is found, return -1.
 *
 * ------------------------------------------------------------
 * Dry Run: Approach 1
 * ------------------------------------------------------------
 *
 * Input:
 * haystack = "sadbutsad"
 * needle = "sad"
 *
 * Index:
 *          0 1 2 3 4 5 6 7 8
 * haystack s a d b u t s a d
 *
 * needle = "sad"
 *
 * Iteration 1:
 * i = 0
 *
 * haystack.charAt(0) = 's'
 * needle.charAt(0) = 's'
 *
 * Characters match.
 *
 * substring(0, 3) = "sad"
 *
 * "sad".equals("sad") = true
 *
 * Return 0.
 *
 * Final Output: 0
 *
 * ------------------------------------------------------------
 * Approach 2: Using indexOf()
 * ------------------------------------------------------------
 *
 * Java provides a built-in indexOf() method.
 *
 * Syntax:
 *
 *       haystack.indexOf(needle);
 *
 * It returns:
 * - The index of the first occurrence if found.
 * - -1 if the needle is not found.
 * - 0 if needle is an empty string.
 *
 * ------------------------------------------------------------
 * Complexity Analysis:
 *
 * Approach 1:
 *
 * Time Complexity: O(n * m)
 *
 * n = length of haystack
 * m = length of needle
 *
 * In the worst case, we check multiple substrings,
 * and each substring comparison can take O(m) time.
 *
 * Space Complexity: O(m) for the temporary substring
 * in typical Java implementations.
 *
 * Approach 2:
 *
 * Uses Java's built-in indexOf() method.
 *
 * Its internal implementation and complexity depend
 * on the Java version and implementation.
 *
 * ------------------------------------------------------------
 * Important Points to Remember:
 *
 * 1. substring(start, end) includes start but excludes end.
 *
 * 2. Therefore, use:
 *
 *       substring(i, i + needle.length())
 *
 * 3. Use equals() to compare Strings.
 *
 * 4. Do not use == to compare String contents.
 *
 * 5. The loop must stop before the remaining characters
 *    become shorter than needle.
 *
 * 6. Return immediately when the first match is found.
 *
 * 7. Return -1 if no match exists.
 *
 * Common Mistake:
 *
 * Incorrect:
 *       haystack.substring(i, needle.length())
 *
 * Correct:
 *       haystack.substring(i, i + needle.length())
 *
 * Because substring() requires an ending index,
 * not a length.
 *
 * ============================================================
 */

package Strings.Easy;
public class FirstOccurence {
    public static void main(String[] args) {
        System.out.println(strStr("sadbutsad", "sad"));
        System.out.println(strStr2("sadbutsad", "sad"));
    }

    // Approach 1: Brute Force
    public static int strStr(String haystack, String needle) {
        if (needle.isEmpty()) {
            return 0;
        }
        for (int i = 0; i <= haystack.length() - needle.length(); i++) {
            if (haystack.charAt(i) == needle.charAt(0)) {
                if (haystack.substring(i, i + needle.length()).equals(needle)) {
                    return i;
                }
            }
        }
        return -1;
    }

    // Approach 2: Using indexOf()
    public static int strStr2(String haystack, String needle) {
        return haystack.indexOf(needle);
    }
}

