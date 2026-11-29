class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        //your code goes here
        Arrays.sort(nums);
        List<List<Integer>> list=new ArrayList<>();
        List<Integer> current=new ArrayList<>();
        generate(list,current,nums,0);
        return(list);
    }
    public void generate(List<List<Integer>> list,List<Integer> current,int nums[],int i)
    {
        if(i==nums.length)
        {
            list.add(new ArrayList<>(current));
            return;
        }
        current.add(nums[i]);
        generate(list,current,nums,i+1);
        current.remove(current.size()-1);
        int j=i+1;
        while(j<nums.length && nums[i]==nums[j])
        {
            j++;
        }
        generate(list,current,nums,j);
    }
}
// Given an integer array nums, which can have duplicate entries, provide the power set.

// Duplicate subsets cannot exist in the solution set. Return the answer in any sequence.

// Example 1:
// Input : nums = [1, 2, 2]

// Output : [ [ ] , [1] , [1, 2] , [1, 2, 2] , [2] , [2, 2] ]

// Example 2:
// Input : nums = [1, 2]

// Output : [ [ ], [1] , [2] , [1, 2] ]

