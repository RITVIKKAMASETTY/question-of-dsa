import java.util.ArrayList;
import java.util.List;

public class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        //your code goes here
        List<List<Integer>> list =new ArrayList<>();
        List<Integer> current =new ArrayList<>();
        generate(list,current,target,0,candidates);return(list);
    }

   public void generate(List<List<Integer>> list,List<Integer> current,int target,int i,int candidates[])
{
    if(target==0)
    {
        list.add(new ArrayList(current));
        return;
    }
    if(target<0||i==candidates.length)
    {
        return;
    }
    current.add(candidates[i]);
    generate(list,current,target-candidates[i],i,candidates);
    current.remove(current.size()-1);
    generate(list,current,target,i+1,candidates);
//}} Provided with a goal integer target and an array of unique integers nums, provide a list of all possible combinations of nums in which the selected numbers add up to the target. The combinations can be returned in any order.

// A number may be selected from nums an infinite number of times. There are two distinct combinations if the frequency of at least one of the selected numbers differs.

// The test cases are created so that, for the given input, there are fewer than 150 possible combinations that add up to the target.

// If there is no possible combination, then return an empty vector.

// Example 1:
// Input : nums = [2, 3, 5, 4] , target = 7

// Output : [ [2, 2, 3], [2, 5] , [3, 4] ]

// Explanation :

// 2 and 3 are candidates, and 2 + 2 + 3 = 7. Note that 2 can be used multiple times.

// 2 and 5 are candidates, and 2 + 5 = 7.

// 3 and 4 are candidates, and 3 + 4 = 7.

// There are total three combinations.

// Example 2:
// Input : nums = [2], target = 1

// Output : []

// Explanation : There is no way we can choose the candidates to sum up to target.