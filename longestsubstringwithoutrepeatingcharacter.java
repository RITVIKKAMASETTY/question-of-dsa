class Solution {
    public int longestNonRepeatingSubstring(String s) {
        // your code goes here
        int map[] = new int[256];
        int l = 0, r = 0, max = Integer.MIN_VALUE;
        while (r < s.length()) {
            int a = s.charAt(r);
            map[a] += 1;
            while (!(map[a] <= 1)) {
                int b = s.charAt(l);
                map[b]--;
                l++;
            }
            max = Math.max(max, r - l + 1);
            r++;
        }
        return (max);
    }
}
// Longest Substring Without Repeating Characters

// Core
// Given a string, S. Find the length of the longest substring without repeating
// characters.

// Example 1:
// Input : S = "abcddabac"

// Output : 4

// Explanation : The answer is "abcd" , with a length of 4.

// Example 2:
// Input : S = "aaabbbccc"

// Output : 2

// Explanation : The answers are "ab" , "bc". Both have maximum length 2.
