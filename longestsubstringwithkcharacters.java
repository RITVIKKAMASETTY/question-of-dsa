class Solution {
    public int kDistinctChar(String s, int k) {
        //your code goes here
        int l=0,r=0,max=0;
        HashMap<Character,Integer> map=new HashMap<>();
        while(r<s.length())
        {
            char current1=s.charAt(r);
            map.put(current1,map.getOrDefault(current1,0)+1);
            if(map.size()>k)
            {
                while(map.size()>k)
                {
                    char current2=s.charAt(l);
                    map.put(current2,map.get(current2)-1);
                    if(map.get(current2)==0)
                    {map.remove(current2);}l++;
                }
            }
            if(map.size()<=k)
            {
                max=Math.max(max,r-l+1);
            }
r++;
        }return(max);
    }
}
// Longest Substring With At Most K Distinct Characters

// Pro
// Given a string s and an integer k.Find the length of the longest substring with at most k distinct characters.

// Example 1:
// Input : s = "aababbcaacc" , k = 2

// Output : 6

// Explanation : The longest substring with at most two distinct characters is "aababb".

// The length of the string 6.

// Example 2:
// Input : s = "abcddefg" , k = 3

// Output : 4

// Explanation : The longest substring with at most three distinct characters is "bcdd".

// The length of the string 4.