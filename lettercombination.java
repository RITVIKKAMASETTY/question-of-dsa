import java.util.ArrayList;
import java.util.List;

public class Solution {
    public List<String> letterCombinations(String digits) {
        //your code goes here
        List<String> list=new ArrayList<>();
        String combo[]={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        generate(list,combo,"",digits,0);
        return(list);
    }
    public void generate(List<String> list,String combo[],String a,String digits,int i)
    {
        if(i==digits.length())
        {
            list.add(a);
            return;
        }
        int b=digits.charAt(i)-'0';
        String c=combo[b];
        for(int j=0;j<c.length();j++)
            {
                generate(list,combo,a+c.charAt(j),digits,i+1);
            }
    }
}
// Given a string consisting of digits from 2 to 9 (inclusive). Return all possible letter combinations that the number can represent.

// Mapping of digits to letters is given in first example.

// Example 1:
// Input : digits = "34"

// Output : [ "dg", "dh", "di", "eg", "eh", "ei", "fg", "fh", "fi" ]

// Explanation : The 3 is mapped with "def" and 4 is mapped with "ghi".

// So all possible combination by replacing the digits with characters are shown in output.



// Example 2:
// Input : digits = "3"

// Output : [ "d", "e", "f" ]

// Explanation : The 3 is mapped with "def".