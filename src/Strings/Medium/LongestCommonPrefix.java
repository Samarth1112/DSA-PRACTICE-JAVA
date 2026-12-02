
/*
 * ============================================================
 * LEETCODE 14 - LONGEST COMMON PREFIX
 * ============================================================
 *
 * Topic       : Strings
 * Difficulty  : Easy
 * Pattern     : String Matching
 *
 * PROBLEM STATEMENT:
 *
 * Given an array of strings, find the longest common prefix
 * string among all the strings.
 *
 * If there is no common prefix, return an empty string "".
 *
 * EXAMPLE 1:
 *
 * Input:
 * strs = {"flower", "flow", "flight"}
 *
 * Output:
 * "fl"
 *
 * Explanation:
 * All three strings start with "fl".
 * At index 2, characters are 'o', 'o', and 'i'.
 * Since they are different, the common prefix is "fl".
 *
 * EXAMPLE 2:
 *
 * Input:
 * strs = {"dog", "racecar", "car"}
 *
 * Output:
 * ""
 *
 * Explanation:
 * The strings do not share a common starting character.
 *
 * EXAMPLE 3:
 *
 * Input:
 * strs = {"car", "cat", "camera"}
 *
 * Output:
 * "ca"
 *
 *
 * ============================================================
 * APPROACH 1: VERTICAL SCANNING
 * ============================================================
 *
 * IDEA:
 *
 * Take the first string as the reference string.
 *
 * 1. Traverse each character of the first string using i.
 * 2. Store the current character in ch.
 * 3. Use another loop with j to check the same index in
 *    every other string.
 * 4. If a string is shorter than the current index OR
 *    the characters do not match, return the prefix
 *    before the current index.
 * 5. If every character matches, return the first string.
 *
 * DRY RUN:
 *
 * Input:
 * {"flower", "flow", "flight"}
 *
 * i = 0:
 * f == f == f
 * All match.
 *
 * i = 1:
 * l == l == l
 * All match.
 *
 * i = 2:
 * o == o != i
 * Mismatch found.
 *
 * Return:
 * strs[0].substring(0, 2) = "fl"
 *
 * TIME COMPLEXITY:
 * O(S), where S is the total number of characters
 * across all strings.
 *
 * SPACE COMPLEXITY:
 * O(1) auxiliary space.
 *
 *
 * ============================================================
 * APPROACH 2: SORTING
 * ============================================================
 *
 * IDEA:
 *
 * Sort the array alphabetically.
 *
 * After sorting, compare only:
 * 1. The first string.
 * 2. The last string.
 *
 * Their common prefix is the common prefix of the
 * entire sorted array.
 *
 * WHY?
 *
 * Sorting places the most different starting strings
 * at opposite ends of the array.
 *
 * STEPS:
 *
 * 1. Sort the array using Arrays.sort().
 * 2. Store the first string in str1.
 * 3. Store the last string in str2.
 * 4. Compare their characters from index 0.
 * 5. If characters match, increment i.
 * 6. If characters differ, return str1.substring(0, i).
 *
 * DRY RUN:
 *
 * Input:
 * {"flower", "flow", "flight"}
 *
 * After sorting:
 * {"flight", "flow", "flower"}
 *
 * str1 = "flight"
 * str2 = "flower"
 *
 * Index 0:
 * f == f
 *
 * Index 1:
 * l == l
 *
 * Index 2:
 * i != o
 *
 * Return:
 * str1.substring(0, 2) = "fl"
 *
 * TIME COMPLEXITY:
 * O(n log n * L + S)
 * where n is the number of strings, L is the
 * average string length, and S is the total
 * number of characters.
 *
 * SPACE COMPLEXITY:
 * Depends on the sorting implementation.
 * The sorting operation may use additional space.
 *
 * IMPORTANT:
 * Arrays.sort() modifies the original array.
 *
 *
 * ============================================================
 * APPROACH 3: HORIZONTAL SCANNING
 * ============================================================
 *
 * IDEA:
 *
 * Initially, consider the first string as the complete
 * common prefix.
 *
 * Check whether every other string starts with this prefix.
 *
 * If a string does not start with the prefix:
 * Remove the last character from the prefix.
 *
 * Continue until the string starts with the prefix
 * or the prefix becomes empty.
 *
 * STEPS:
 *
 * 1. Initialize prefix = strs[0].
 * 2. Traverse the remaining strings.
 * 3. Check using startsWith(prefix).
 * 4. If false, remove the last character.
 * 5. If prefix becomes empty, return "".
 * 6. Finally, return prefix.
 *
 * DRY RUN:
 *
 * Input:
 * {"flower", "flow", "flight"}
 *
 * Initial prefix = "flower"
 *
 * Check "flow":
 * "flow" does not start with "flower".
 *
 * Reduce:
 * "flowe" -> "flow"
 *
 * "flow" starts with "flow".
 *
 * Check "flight":
 * "flight" does not start with "flow".
 *
 * Reduce:
 * "flo" -> "fl"
 *
 * "flight" starts with "fl".
 *
 * Final prefix = "fl"
 *
 * TIME COMPLEXITY:
 * O(S), where S is the total number of characters
 * across all strings.
 *
 * SPACE COMPLEXITY:
 * O(L) for the prefix string, where L is the
 * length of the first string.
 *
 *
 * ============================================================
 * IMPORTANT POINTS
 * ============================================================
 *
 * 1. strs.length gives the number of strings.
 * 2. strs[0].length() gives the length of the first string.
 * 3. charAt(i) accesses a character at index i.
 * 4. substring(0, i) excludes index i.
 * 5. startsWith(prefix) checks whether a string begins
 *    with the given prefix.
 * 6. Always handle null and empty arrays.
 * 7. Check string lengths before accessing charAt(i).
 *
 * ============================================================
 */

package Strings.Medium;

import java.util.Arrays;

public class LongestCommonPrefix {

    public static void main(String[] args) {

        String[] strs = {"flower", "flow", "flight"};

        System.out.println("Approach 1: "
                + longestCommonPrefix(strs));

        System.out.println("Approach 2: "
                + longestCommonPrefix2(strs));

        System.out.println("Approach 3: "
                + longestCommonPrefix3(strs));
    }

    // APPROACH 1: VERTICAL SCANNING
    public static String longestCommonPrefix(String[] strs) {

        if (strs == null || strs.length == 0) {
            return "";
        }

        for (int i = 0; i < strs[0].length(); i++) {

            char ch = strs[0].charAt(i);

            for (int j = 1; j < strs.length; j++) {

                if (i >= strs[j].length()
                        || ch != strs[j].charAt(i)) {

                    return strs[0].substring(0, i);
                }
            }
        }

        return strs[0];
    }

    // APPROACH 2: SORTING
    public static String longestCommonPrefix2(String[] strs) {

        if (strs == null || strs.length == 0) {
            return "";
        }

        Arrays.sort(strs);

        String str1 = strs[0];
        String str2 = strs[strs.length - 1];

        int i = 0;

        while (i < str1.length() && i < str2.length()) {

            if (str1.charAt(i) == str2.charAt(i)) {
                i++;
            } else {
                return str1.substring(0, i);
            }
        }

        return str1.substring(0, i);
    }

    // APPROACH 3: HORIZONTAL SCANNING
    public static String longestCommonPrefix3(String[] strs) {

        if (strs == null || strs.length == 0) {
            return "";
        }

        String prefix = strs[0];

        for (int i = 1; i < strs.length; i++) {

            while (!strs[i].startsWith(prefix)) {

                prefix = prefix.substring(
                        0, prefix.length() - 1
                );

                if (prefix.isEmpty()) {
                    return "";
                }
            }
        }

        return prefix;
    }
}
