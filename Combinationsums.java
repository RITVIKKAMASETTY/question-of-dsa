import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        //your code goes here
  List<List<Integer>> list =new ArrayList<>();
        List<Integer> current =new ArrayList<>();
        Arrays.sort(candidates);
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
    generate(list,current,target-candidates[i],i+1,candidates);
    current.remove(current.size()-1);
    for(int j=i+1;j<candidates.length;j++)
    {
        if(candidates[i]!=candidates[j])
        {
 generate(list,current,target,j,candidates);
 break;
        }
    }
   
}
}
// Given collection of candidate numbers (candidates) and a integer target.Find all unique combinations in candidates where the sum is equal to the target.There can only be one usage of each number in the candidates combination and return the answer in sorted order.

// e.g : The combination [1, 1, 2] and [1, 2, 1] are not unique.

// Example 1:
// Input : candidates = [2, 1, 2, 7, 6, 1, 5] , target = 8

// Output : [ [1, 1, 6] , [1, 2, 5] , [1, 7] , [2, 6] ]

// Explanation : The combinations sum up to target are

// 1 + 1 + 6 => 8.

// 1 + 2 + 5 => 8.

// 1 + 7 => 8.

// 2 + 6 => 8.

// Example 2:
// Input : candidates = [2, 5, 2, 1, 2] , target = 5

// Output : [ [1, 2, 2] , [5] ]

// Explanation : The combinations sum up to target are

// 1 + 2 + 2 => 5.

// 5 => 5.