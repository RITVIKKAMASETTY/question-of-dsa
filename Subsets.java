import java.util.ArrayList;
import java.util.List;

public class Solution {
    public List<Integer> subsetSums(int[] nums) {
        // your code goes here
        List<Integer> list = new ArrayList<>();
        generate(nums, 0, list, 0);
        return (list);
    }

    public void generate(int nums[], int i, List<Integer> list, int sum) {
        if (i == nums.length) {
            list.add(sum);
            return;
        }
        generate(nums, i + 1, list, sum + nums[i]);
        generate(nums, i + 1, list, sum);
    }
}
// Given an array nums of n integers. Return array of sum of all subsets of the
// array nums.

// Output can be returned in any order.

// Example 1:
// Input : nums = [2, 3]

// Output : [0, 2, 3, 5]

// Explanation :

// When no elements is taken then Sum = 0.

// When only 2 is taken then Sum = 2.

// When only 3 is taken then Sum = 3.

// When element 2 and 3 are taken then sum = 2+3 = 5.

// Example 2:
// Input : nums = [5, 2, 1]

// Output : [0, 1, 2, 3, 5, 6, 7, 8]

// Explanation :

// When no elements is taken then Sum = 0.

// When only 5 is taken then Sum = 5.

// When only 2 is taken then Sum = 2.

// When only 1 is taken then Sum = 1.

// When element 2 and 1 are taken then sum = 2+1 = 3.