class Solution {
    public int longestOnes(int[] nums, int k) {
        // your code goes here
        int n = 0, left = 0, right = 0, max = Integer.MIN_VALUE;
        while (right < nums.length) {
            if (nums[right] == 0) {
                n = n + 1;
            }
            if (n > k) {
                if (nums[left] == 0) {
                    n = n - 1;
                }
                left++;
            }
            if (n <= k) {
                max = Math.max(max, right - left + 1);
            }
            right++;
        }
        return (max);
    }
}
// Given a binary array nums and an integer k, flip at most k 0's.

// Return the maximum number of consecutive 1's after performing the flipping
// operation.

// Example 1:
// Input : nums = [1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0] , k = 3

// Output : 10

// Explanation : The maximum number of consecutive 1's are obtained only if we
// flip the 0's present at position 3, 4, 5 (0 base indexing).

// The array after flipping becomes [1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0].

// The number of consecutive 1's is 10.

// Example 2:
// Input : nums = [0, 0, 1, 1, 1, 0, 1, 1, 1, 0, 0, 0, 0, 1, 1, 1, 1] , k = 3

// Output : 9

// Explanation : The underlines 1's are obtained by flipping 0's in the new
// array.

// [1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1].

// The number of consecutive 1's is 9.