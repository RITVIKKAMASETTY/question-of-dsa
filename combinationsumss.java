class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        //your code goes here
        int nums[]={1,2,3,4,5,6,7,8,9};
        List<List<Integer>> list=new ArrayList<>();
        List<Integer> current=new ArrayList<>();
        generate(list,current,nums,k,n,0);return(list);
    }
    public void generate(List<List<Integer>> list,List<Integer> current,int nums[],int k,int n,int i)
    {
        if(k==0 && n==0)
        {
            list.add(new ArrayList(current));
            return;
        }
        if(i==nums.length)
        {
            return;
        }
        current.add(nums[i]);
        generate(list,current,nums,k-1,n-nums[i],i+1);
        current.remove(current.size()-1);
        generate(list,current,nums,k,n,i+1);
    }}
// Determine all possible set of k numbers that can be added together to equal n while meeting the following requirements:

// There is only use of numerals 1 through 9.
// A single use is made of each number.
// Return list of every feasible combination that is allowed. The combinations can be returned in any order, but the list cannot have the same combination twice.

// Example 1:
// Input : k = 3 , n = 7

// Output : [ [1, 2, 4] ]

// Explanation :

// 1 + 2 + 4 = 7

// There are no other valid combinations.

// Example 2:
// Input : k = 3, n = 9

// Output : [[1, 2, 6],[1, 3, 5],[2, 3, 4]]

// Explanation :

// 1 + 2 + 6 = 9

// 1 + 3 + 5 = 9

// 2 + 3 + 4 = 9

// There are no other valid combinations.